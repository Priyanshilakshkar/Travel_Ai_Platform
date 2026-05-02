package com.Destination.DestinationService.Service;

import com.Destination.DestinationService.Entities.Userpreference;
import com.Destination.DestinationService.Repository.PreferenceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;

public class PreferenceService {

    @Autowired
    private PreferenceRepository preferenceRepository;

    @Autowired
    private RedisTemplate< String , Object> redisTemplate;

    public void preferencedb(Userpreference userpreference){
        Userpreference  preferences1 = new Userpreference();
        preferences1.setUserId(userpreference.getUserId());
        preferences1.setBudget(userpreference.getBudget());
        preferences1.setInterests(userpreference.getInterests());
        preferences1.setTravelStyle(userpreference.getTravelStyle());
        preferences1.setFoodPreference(userpreference.getFoodPreference());

        String key = "user:preference"+ userpreference.getUserId();
        redisTemplate.opsForValue().set(key, userpreference);

        preferenceRepository.save(preferences1);
    }
}
