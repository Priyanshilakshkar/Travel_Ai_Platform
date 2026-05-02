package com.Hotel.HotelService.Entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.Instant;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class Hotel {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;
    private String name;
    private String City;
    private String address;
    private String State;
    private String location;
    private LocalTime checkIn;
    private LocalTime checkOut;
    private String description;
    private String latitude;
    private String longitude;
    private float star_rating;
    private String contactEmail;
    private String phoneNo;
    private String status = "ACTIVE";

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")

    private List<String> amenities;
    private Instant created_at;
    private Instant updated_at;

    @OneToMany(mappedBy = "hotel")
    private List<Room_type> roomTypes ;
    @OneToMany(mappedBy = "hotel")
    private List<Room_inventory> rooms ;



}
