package com.Hotel.HotelService.Entities;

import com.Hotel.HotelService.Enum.BookingStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    private UUID user_id;
    private UUID hotelId;
    private UUID roomType;
    private LocalDate checkIn_Date;
    private LocalDate checkOut_Date;
    private BookingStatus status;
    private List<String> seatNumbers;
    private BigDecimal total_price;
    private Instant LockExpire;
    private Instant created_at;
    private Instant updated_at;

}
