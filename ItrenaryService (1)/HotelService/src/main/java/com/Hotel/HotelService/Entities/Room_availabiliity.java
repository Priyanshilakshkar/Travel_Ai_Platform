package com.Hotel.HotelService.Entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Room_availabiliity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @ManyToOne
    @JoinColumn(name="room_id")
    private Room_inventory room;

    private boolean Availability;
    private LocalDate date;
    private Integer price;
    private Instant lastUpdated;
}
