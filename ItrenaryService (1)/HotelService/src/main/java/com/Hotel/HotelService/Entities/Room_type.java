package com.Hotel.HotelService.Entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Room_type {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;
    private String name;
    @ManyToOne
    @JoinColumn(name="hotelId")
    private Hotel hotel;
    private String description;
    private Integer max_guests;
    private String bed_type;
    private Integer base_price;
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private String amenities;
    private Instant created_at;
    @OneToMany(mappedBy = "roomType")
    private List<Room_inventory> rooms ;
}

