package com.Hotel.HotelService.dto;

import com.Hotel.HotelService.Entities.Room_type;
import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
public class HotelBookingRequest {
    private UUID hotelId;
    private UUID userId;
    private Integer rooms;
    private LocalDate check_in;
    private LocalDate check_out;
    private Room_type roomType;
    private Integer childrens;
    private Integer adults;
    private String coupenCode;
    private String priceQuoteId;
}
