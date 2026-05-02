package com.Hotel.HotelService.Entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "reviews",
        uniqueConstraints = @UniqueConstraint(columnNames = {"booking_id"}))
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Review {

    @Id
    @GeneratedValue
    private UUID id;

    @OneToOne
    @JoinColumn(name="bookingId")
    private Booking booking;

    @ManyToOne
    @JoinColumn(name="hotelId")
    private Hotel hotel;

    private UUID userId;
    private Integer rating;

    @Column(length = 2000)
    private String comment;

    private Instant createdAt;
}
