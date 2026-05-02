package com.Destination.DestinationService.Dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class DestinationSearchResponse {
    private String name;
    private String city;
    private String country;
    private String description;
    private List<String> tags;
    private Double minBudgetPerDay;
    private Double maxBudgetPerDay;
    private Float score;
}
