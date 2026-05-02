package com.Hotel.HotelService.Service;

import com.Hotel.HotelService.Entities.Booking;
import com.Hotel.HotelService.Entities.Hotel;
import com.Hotel.HotelService.Entities.Room_inventory;
import com.Hotel.HotelService.Enum.BookingStatus;
import com.Hotel.HotelService.Repository.HotelBookingRepository;
import com.Hotel.HotelService.Repository.RoomInventoryRepository;
import com.Hotel.HotelService.Repository.RoomLockRepository;
import com.Hotel.HotelService.dto.ConfirmBookingRequest;
import com.Hotel.HotelService.dto.ConfirmBookingResponse;
import com.Hotel.HotelService.dto.HotelBookingRequest;
import com.Hotel.HotelService.dto.Hotelevent;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class HotelConfirmBooking {

    @Autowired
    private HotelBookingRepository hotelBookingRepository;

    @Autowired
    private RoomLockRepository roomLockRepository;

    @Autowired
    private RedissonClient redissonClient;

    @Autowired
    private RoomInventoryRepository roomInventoryRepository;

    @Autowired
    private PaymentService paymentService;

    private KafkaTemplate<String , Hotelevent> kafkaTemplate;

    @CircuitBreaker(name = "PaymentService" , fallbackMethod = "co///nfirmBookingFallback")
    @Retry(name = "PaymentService")
     public ConfirmBookingResponse confirmBooking(UUID userid , ConfirmBookingRequest req){
         Booking booking = hotelBookingRepository.findById(req.getBookingId())
                 .orElseThrow(()->new RuntimeException("No booking found"));
         if(booking.getStatus()!= BookingStatus.PENDING){
             throw new RuntimeException("Booking is not in Hold");
         }

         if(Instant.now().isAfter(booking.getLockExpire())){
             booking.setStatus(BookingStatus.CANCELLED);
             hotelBookingRepository.save(booking);
             releaseRooms(booking.getSeatNumbers() , booking.getHotelId() , booking.getRoomType());

         }

         String paymentId;
         try{
             paymentId = paymentService.processPayment(req.getPaymentMethod() , req.getPaymentToken());
         } catch (Exception e) {
             throw new RuntimeException(e);
         }

         ConfirmBookingResponse response = new ConfirmBookingResponse();
         response.setBookingId(booking.getId());
         response.setStatus(BookingStatus.CONFIRMED);
     
         return response;


     }
    public ConfirmBookingResponse confirmBookingFallback(UUID userId, ConfirmBookingRequest request, Exception e) {
        throw new RuntimeException("Payment service not available");
    }
    public void releaseRooms(List<String> rooms , UUID hotelId ,UUID roomTypeId){
        rooms.forEach(room->{
                    String lockey = "room:lock:"+ hotelId + ":"+ room;
                    RLock lock= redissonClient.getLock(lockey);
                    if(lock.isLocked()){
                        lock.unlock();
                    }


                    roomLockRepository.deleteByHotelIdAndRoomNo(hotelId , room);

                }

        );
        Room_inventory inventory = roomInventoryRepository.findByHotelIdAndRoomTypeId(hotelId , roomTypeId);
        inventory.setAvailableRooms(inventory.getAvailableRooms()-rooms.size());
        roomInventoryRepository.save(inventory);
    }
}
