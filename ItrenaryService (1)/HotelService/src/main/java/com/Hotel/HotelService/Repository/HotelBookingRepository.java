package com.Hotel.HotelService.Repository;

import com.Hotel.HotelService.Entities.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface HotelBookingRepository extends JpaRepository<Booking , UUID> {
    Booking findByHotelId(UUID hotelId);
    Booking findByHotelIdAndRoomType(UUID hotelId , UUID roomType);
}
