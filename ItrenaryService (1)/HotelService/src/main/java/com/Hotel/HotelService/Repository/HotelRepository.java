package com.Hotel.HotelService.Repository;

import com.Hotel.HotelService.Entities.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;
@Repository
public interface HotelRepository extends JpaRepository<Hotel, UUID> {
}
