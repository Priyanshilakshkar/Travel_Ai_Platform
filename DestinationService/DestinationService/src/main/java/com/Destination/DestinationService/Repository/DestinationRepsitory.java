package com.Destination.DestinationService.Repository;

import com.Destination.DestinationService.Entities.Destination;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DestinationRepsitory extends JpaRepository<Destination , Long> {
}
