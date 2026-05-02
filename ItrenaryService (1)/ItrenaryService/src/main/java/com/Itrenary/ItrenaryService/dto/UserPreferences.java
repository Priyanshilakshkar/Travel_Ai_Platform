package com.Itrenary.ItrenaryService.dto;

import lombok.Data;

import java.util.List;

@Data
public class UserPreferences {
    private Long userId;
    private String budget;
    private List<String> interests;
    private String travelStyle;
    private List<String> foodPreference;
}
