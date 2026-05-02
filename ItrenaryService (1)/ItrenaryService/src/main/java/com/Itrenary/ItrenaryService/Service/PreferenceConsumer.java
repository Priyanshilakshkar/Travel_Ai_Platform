package com.Itrenary.ItrenaryService.Service;

import com.Itrenary.ItrenaryService.Entities.Preferences;
import com.Itrenary.ItrenaryService.dto.UserPreferences;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;

public class PreferenceConsumer {

    @Autowired
    private PreferenceService preferenceService;

    @KafkaListener(
            topics = "user_prefrences",
            groupId = "itrenary_group"
    )
    public Preferences userPreferenceConsume(UserPreferences preferences){
        return preferenceService.userPreferencesDb(preferences);
    }
}
