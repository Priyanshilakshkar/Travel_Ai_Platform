package com.Itrenary.ItrenaryService.Repository;

import com.Itrenary.ItrenaryService.Entities.Trip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface TripRepository extends JpaRepository<Trip, Long> {

    @Query("SELECT t FROM Trip t WHERE t.city = :destination AND :date BETWEEN t.starting_date AND t.starting_date + 3")
    List<Trip> findByDestinationAndDate(String Destination , LocalDate date);

}
