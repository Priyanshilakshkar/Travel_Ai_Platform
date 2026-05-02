package com.Itrenary.ItrenaryService.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Data
@Getter
@Setter
public class Weather {
    private String alert;
    private LocalDate date;
    private String city;
    private Long userId;
}
