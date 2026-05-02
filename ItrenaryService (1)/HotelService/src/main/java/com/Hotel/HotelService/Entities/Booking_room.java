package com.Hotel.HotelService.Entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Booking_room {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @ManyToOne
    @JoinColumn(name="bookingId")
    private Booking booking;

    @ManyToOne
    @JoinColumn(name = "roomId")
    private  Room_inventory room;
    private BigDecimal pricePerNight;
}
