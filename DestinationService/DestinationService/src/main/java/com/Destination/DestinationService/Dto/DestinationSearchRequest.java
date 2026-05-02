package com.Destination.DestinationService.Dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;

@Getter
@Setter
public class DestinationSearchRequest {
    @Size(max = 100)
    private String name;
    private String city;
    private String country;
    private List<String> tags;

    @Min(0)
    private Double minBudegetPerday;
    private Double maxBudgetPerDay;

    private Integer page =0;
    private Integer size = 20;
}
