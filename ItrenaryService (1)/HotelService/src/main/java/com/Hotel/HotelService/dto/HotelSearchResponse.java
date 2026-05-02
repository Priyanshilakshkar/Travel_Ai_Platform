package com.Hotel.HotelService.dto;

import com.Hotel.HotelService.Entities.Hotel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class HotelSearchResponse {
    private String name;
    @JdbcTypeCode(SqlTypes.JSON)
    private List<String> Amenities;
    private String description;
    private BigDecimal totalPrice;
    private double relevanceScore;
    private String location;
    private float star_rating;
    private String contactEmail;
    private String phoneNo;
}
