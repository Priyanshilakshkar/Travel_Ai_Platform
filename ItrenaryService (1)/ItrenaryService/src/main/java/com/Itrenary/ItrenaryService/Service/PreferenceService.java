package com.Itrenary.ItrenaryService.Service;

import com.Itrenary.ItrenaryService.Entities.Preferences;
import com.Itrenary.ItrenaryService.Repository.PreferenceRepository;
import com.Itrenary.ItrenaryService.dto.UserPreferences;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;

public class PreferenceService {
    @Autowired
    private PreferenceRepository preferenceRepository;

    @Autowired
    private RedisTemplate<String , Object> redisTemplate;

    public Preferences userPreferencesDb(UserPreferences preferences){
        Preferences preferences1 = new Preferences();
        preferences1.setUserId(preferences.getUserId());
        preferences1.setBudget(preferences.getBudget());
        preferences1.setInterests(preferences.getInterests());
        preferences1.setTravelStyle(preferences.getTravelStyle());
        preferences1.setFoodPreference(preferences.getFoodPreference());

        String key = "user:preference"+ preferences.getUserId();
        redisTemplate.opsForValue().set(key, preferences);

        return preferenceRepository.save(preferences1);
    }
}
