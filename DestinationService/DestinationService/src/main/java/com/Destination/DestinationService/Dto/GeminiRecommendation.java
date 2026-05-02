package com.Destination.DestinationService.Dto;

import lombok.Data;

import java.util.List;

@Data
public class GeminiRecommendation {
    private String recommendations;
    List<String> topdestinations;

    public GeminiRecommendation(String recommendations) {
        this.recommendations = recommendations;
    }


}
