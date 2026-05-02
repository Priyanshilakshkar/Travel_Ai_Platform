package com.Destination.DestinationService.Dto;

import lombok.Data;

import java.util.List;

@Data
public class Destinationdto {
    private String name;
    private String city;
    private String country;
    private String description;
    private List<String> tags;
    private Double minBudgetPerDay;
    private Double maxBudgetPerDay;
}
