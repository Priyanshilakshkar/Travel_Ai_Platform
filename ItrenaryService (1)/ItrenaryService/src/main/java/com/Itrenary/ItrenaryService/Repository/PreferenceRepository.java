package com.Itrenary.ItrenaryService.Repository;

import com.Itrenary.ItrenaryService.Entities.Preferences;
import com.Itrenary.ItrenaryService.dto.UserPreferences;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PreferenceRepository extends JpaRepository<Preferences, Long> {
    Optional<Preferences> findByUserId(Long userId);
}
