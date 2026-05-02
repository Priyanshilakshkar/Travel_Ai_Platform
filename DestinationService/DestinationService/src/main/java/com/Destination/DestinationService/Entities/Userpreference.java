package com.Destination.DestinationService.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
public class Userpreference {
    @Id
    private Long userId;
    private String budget;
    private List<String> interests;
    private String travelStyle;
    private List<String> foodPreference;


}
