package com.Hotel.HotelService.dto;

import com.Hotel.HotelService.Entities.Room_inventory;
import com.Hotel.HotelService.Enum.BookingStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class HotelBookingResponse {
    private UUID bookingId;
    private String bookingRef;
    private List<Room_inventory> roomNumbers;
    private BigDecimal totalFare;
    private Instant lockExpiresAt;
    private Integer remainingSeconds;
    private BookingStatus status;

}
