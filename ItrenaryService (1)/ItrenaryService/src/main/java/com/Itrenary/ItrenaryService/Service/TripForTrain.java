package com.Itrenary.ItrenaryService.Service;

import com.Itrenary.ItrenaryService.Entities.Preferences;
import com.Itrenary.ItrenaryService.Repository.PreferenceRepository;
import com.Itrenary.ItrenaryService.dto.Hotel;
import com.Itrenary.ItrenaryService.dto.Train;
import com.Itrenary.ItrenaryService.dto.UserPreferences;
import org.apache.kafka.common.protocol.types.Field;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;

import java.util.concurrent.TimeUnit;

public class TripForTrain {
    @Autowired
    private AiClient aiClient;

    @Autowired
    private PreferenceRepository preferenceRepository;

    @Autowired
    private RedisTemplate<String, String> redis;
    private static final int MAX_RETRIES = 2;

    public String planTrainTrip(Train train) {
        return generateTrip(train.getDestination(), 3, train.getUserId());
    }

    public String planHotelTrip(Hotel hotel) {
        return generateTrip(hotel.getDestination(), hotel.getDays(), hotel.getUserId());
    }

    public String generateTrip(String destination, int days, Long userId) {
        Preferences preferences = preferenceRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Preferences not found"));

        String key = "Itrenary:" + destination + ":" + days + ":" + preferences.getBudget() + ":" + preferences.getTravelStyle() + ":" + preferences.getFoodPreference();
        String cached = redis.opsForValue().get(key);

        if (cached != null) {
            return cached;
        } else {
            String prompt = "Generate a " + days + " day trip plan for " + destination +
                    " for a person with budget " + preferences.getBudget() +
                    ", interests " + preferences.getInterests() +
                    ", food preference " + preferences.getFoodPreference() +
                    ", travel style " + preferences.getTravelStyle() +
                    ". Max 3 activities per day.";

            String response = null;
            for (int i = 0; i < MAX_RETRIES; i++) {
                try {
                    response = aiClient.getResponseFromAi(prompt);
                    break;
                } catch (Exception e) {
                    System.out.println("⚠️ AI call failed. Retry " + (i + 1));
                }
            }
            if (response == null) {
                throw new RuntimeException("Ai failed to generate itrenaries");
            }
            redis.opsForValue().set(key, response, 6, TimeUnit.HOURS);

            return response;

        }

    }

    public String rerouteTrip(String destination, int days, Long userId, long day, String alert) {
        Preferences preferences = preferenceRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Preferences not found"));

        String key = "Itrenary:" + destination + ":" + days + ":" + preferences.getBudget() + ":" + preferences.getTravelStyle() + ":" + preferences.getFoodPreference();
        String cached = redis.opsForValue().get(key);

        if (cached != null) {
            return cached;
        } else {
            String prompt = "Generate a " + days + " day trip plan for " + destination +
                    " for a person with budget " + preferences.getBudget() +
                    ", interests " + preferences.getInterests() +
                    ", food preference " + preferences.getFoodPreference() +
                    ", travel style " + preferences.getTravelStyle() +
                    ". Max 3 activities per day." + " there will be" + alert + "on day " + day;

            String response = null;
            for (int i = 0; i < MAX_RETRIES; i++) {
                try {
                    response = aiClient.getResponseFromAi(prompt);
                    break;
                } catch (Exception e) {
                    System.out.println("⚠️ AI call failed. Retry " + (i + 1));
                }
            }
            if (response == null) {
                throw new RuntimeException("Ai failed to generate itrenaries");
            }
            redis.opsForValue().set(key, response, 6, TimeUnit.HOURS);

            return response;

        }

    }
}
