package com.Hotel.HotelService.Repository;

import com.Hotel.HotelService.Entities.Hotel;
import com.Hotel.HotelService.Entities.Room_inventory;
import com.Hotel.HotelService.Entities.Room_type;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface RoomInventoryRepository extends JpaRepository<Room_inventory , UUID> {
    Room_inventory findByHotelIdAndRoomTypeId(UUID hotelId , UUID roomType);
}
