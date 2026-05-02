package com.Hotel.HotelService.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.core.geo.GeoPoint;

import java.util.List;
import java.util.UUID;

@Document(indexName = "hotel_index")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class HoltelDocument {
    private UUID hotelId;
    private List<String> amenities;
    private String name;
    private String city;
    private GeoPoint location;
    private Float rating;
    private Boolean status;
    private Integer minAveragePrice;
    private Integer maxAveragePrice;
}
