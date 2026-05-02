package com.Destination.DestinationService.Dto;

import lombok.Data;

import java.util.List;

@Data
public class TasteDnaDto {
    private String adventureLevel; // LOW, MEDIUM, HIGH
    private String budgetPreference; // BUDGET, MID, LUXURY
    private List<String> preferredTags; // beach, mountains, culture
    private Integer groupSize;
}
