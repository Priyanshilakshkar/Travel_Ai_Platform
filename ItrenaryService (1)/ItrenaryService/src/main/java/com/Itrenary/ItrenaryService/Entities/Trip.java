package com.Itrenary.ItrenaryService.Entities;

import com.Itrenary.ItrenaryService.dto.Day;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Entity
@Getter
@Setter
public class Trip {
    @Id
    private Long tripId;

    private String city;

    private LocalDate starting_date;

    // ❗ TEMP FIX (ignore mapping for now)
    @Transient
    private List<Day> days;

}
