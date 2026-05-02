package com.Hotel.HotelService.dto;

import com.fasterxml.jackson.databind.util.JSONPObject;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.Type;
import org.hibernate.type.SqlTypes;

import java.util.List;
import java.util.UUID;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class HotelSearchRequest {
    private String query;
    private UUID hotelId;
    private Float rating;
    private String name;
    private String city;
    private String country;
    private Integer minPrice;
    private Integer maxPrice;

    private List<String> ammenities;
    private Double userLat;
    private Double userLon;

    // price_asc | rating_desc | distance
    private String sortBy = "price_asc";

    private int page = 0;
    private int size = 10;

}
