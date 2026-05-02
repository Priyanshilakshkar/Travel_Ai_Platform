package com.Destination.DestinationService.Repository;

import com.Destination.DestinationService.Entities.Userpreference;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.prefs.Preferences;

public interface PreferenceRepository extends JpaRepository<Userpreference , Long> {
}
