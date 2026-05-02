package com.Hotel.HotelService.Repository;

import com.Hotel.HotelService.Entities.RoomLock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface RoomLockRepository extends JpaRepository<RoomLock , UUID> {
    void deleteByHotelIdAndRoomNo(UUID hotelUd , String roomNo);
    RoomLock findByHotelId(UUID hotelId);
    void deleteByHotelId(UUID hotelid);
}
