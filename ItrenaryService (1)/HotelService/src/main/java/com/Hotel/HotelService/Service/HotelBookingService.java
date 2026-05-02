package com.Hotel.HotelService.Service;

import com.Hotel.HotelService.Entities.Booking;
import com.Hotel.HotelService.Entities.Hotel;
import com.Hotel.HotelService.Entities.RoomLock;
import com.Hotel.HotelService.Entities.Room_inventory;
import com.Hotel.HotelService.Enum.BookingStatus;
import com.Hotel.HotelService.Repository.HotelBookingRepository;
import com.Hotel.HotelService.Repository.HotelRepository;
import com.Hotel.HotelService.Repository.RoomInventoryRepository;
import com.Hotel.HotelService.Repository.RoomLockRepository;
import com.Hotel.HotelService.dto.HotelBookingRequest;
import com.Hotel.HotelService.dto.HotelBookingResponse;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;

import java.time.Instant;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class HotelBookingService {

    @Autowired
    private RedissonClient redissonClient;

    @Autowired
    private HotelRepository hotelRepository;

    @Autowired
    private RoomInventoryRepository roomInventoryRepository;

    @Autowired
    private RoomLockRepository roomLockRepository;

    @Autowired
    private HotelBookingRepository hotelBookingRepository;

    private Integer lockDuration;
    public HotelBookingResponse HoldRoom(HotelBookingRequest request , UUID userId) {
        Hotel hotel = hotelRepository.findById(request.getHotelId())
                .orElseThrow(() -> new RuntimeException("No hotel found"));

        Room_inventory inventories = roomInventoryRepository.findByHotelAndRoomType(hotelId, request.getRoomType().getId());

        if (request.getRooms() > inventories.getAvailableRooms()) {
            throw new RuntimeException("Not enough rooms available");
        }
        List<String> allocated_room = new ArrayList<>();
        String BookingRef = BookingReference();
        List<String> roomNumbers =  generateSeatNumbers(request.getRooms());
        for(int i=0 ;i<request.getRooms();i++){
            String roomNo = roomNumbers.get(i);
            String lockey = "room:lock:"+ hotel.getId() + ":"+ roomNo;

            RLock lock = redissonClient.getLock(lockey);
            try{
                if(lock.tryLock(1 , lockDuration*60L , TimeUnit.SECONDS)){
                    RoomLock roomLock = new RoomLock();
                    roomLock.setLock_start(Instant.now());
                    roomLock.setLock_end(Instant.now().plus(lockDuration  , ChronoUnit.MINUTES));
                    roomLock.setRoom(inventories);
                    roomLock.setRoomNo(roomNo);
                    roomLock.setStatus(BookingStatus.PENDING);
                    roomLockRepository.save(roomLock);
                    allocated_room.add(roomNo);
                }

            }catch (Exception e){
                Thread.currentThread().interrupt();
                throw new RuntimeException("Unable to lock seats due to interruption");
            }

        }
        if(allocated_room.size()< request.getRooms()){
            throw new RuntimeException("Not enough seats");
            releaseRooms( allocated_room, hotel.getId());
        }

        Booking booking = new Booking();
        booking.setHotelId(hotel.getId());
        booking.setStatus(BookingStatus.PENDING);
        booking.setCheckIn_Date(request.getCheck_in());
        booking.setCheckOut_Date(request.getCheck_out());
        booking.setUser_id(userId);
        booking.setCreated_at(Instant.now());
        booking.setLockExpire(Instant.now().plus(lockDuration , ChronoUnit.MINUTES));
        hotelBookingRepository.save(booking);

        scheduleAutocancellation(booking.getHotelId(),lockDuration);

        inventories.setAvailableRooms(inventories.getAvailableRooms()-request.getRooms());
        roomInventoryRepository.save(inventories);

        HotelBookingResponse hotelBookingResponse = new HotelBookingResponse();
        hotelBookingResponse.setBookingId(booking.getId());
        hotelBookingResponse.setBookingRef(BookingRef);
        hotelBookingResponse.setStatus(BookingStatus.PENDING);
        hotelBookingResponse.setLockExpiresAt(Instant.now().plus(lockDuration , ChronoUnit.MINUTES));
        return hotelBookingResponse;

    }
    public void releaseRooms(List<String> rooms ,UUID hotelId ){
        rooms.forEach(room->{
            String lockey = "room:lock:"+ hotelId + ":"+ room;
            RLock lock= redissonClient.getLock(lockey);
            if(lock.isLocked()){
                lock.unlock();
            }

            roomLockRepository.deleteByHotelIdAndRoomNo(hotelId , room);

        }

        );
    }
    public String BookingReference()  {
        AtomicLong counter = new AtomicLong(1);

        String datePrefix = DateTimeFormatter.ofPattern("yyyyMMdd").format(LocalDate.now());
        return "HTL" + datePrefix + String.format("%03d", counter.getAndIncrement());

    }
    public static List<String> generateSeatNumbers(int totalSeats) {
        return IntStream.rangeClosed(1, totalSeats)
                .mapToObj(i -> String.format("A%02d", i))
                .collect(Collectors.toList());
    }

}
