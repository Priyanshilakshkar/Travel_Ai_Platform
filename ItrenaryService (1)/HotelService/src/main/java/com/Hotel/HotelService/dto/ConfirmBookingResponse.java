package com.Hotel.HotelService.dto;

import com.Hotel.HotelService.Enum.BookingStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ConfirmBookingResponse {
    private UUID bookingId;
    private String bookingRef;
    private BookingStatus status;

}
