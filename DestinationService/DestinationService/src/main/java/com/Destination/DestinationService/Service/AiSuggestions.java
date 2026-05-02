package com.Destination.DestinationService.Service;

import com.Destination.DestinationService.Dto.GeminiRecommendation;
import com.Destination.DestinationService.Dto.TasteDnaDto;
import com.Destination.DestinationService.Entities.Userpreference;
import com.Destination.DestinationService.Repository.PreferenceRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AiSuggestions {
    @Autowired
    private GeminiClient geminiClient;

    private PreferenceRepository preferenceRepository;

    @CircuitBreaker(name = "gemini" , fallbackMethod = "fallbackrecommendations")
    @Cacheable(value = "ai-suggestions" , key = "#userId + '_' + #tasteDna.hashCode()")
    public GeminiRecommendation getAisuggestions(Long userId ){
        Userpreference userpreference = preferenceRepository.findById(userId)
                .orElseThrow(()-> new RuntimeException("No user found"));
        String prompt = buildPrompt(userId , userpreference);
        return geminiClient.generateRecommendations(prompt);
    }


    public GeminiRecommendation fallbackrecommendations(UUID useId , Userpreference tastedna , Exception e){
        return new GeminiRecommendation("Fallback recommendations based on popular destinations");
    }


    public String buildPrompt(Long userId , Userpreference tasteDnaDto){
        return String.format("""
            Recommend 5 travel destinations for user %s with Taste DNA:
            Budget Preference: %s
            Interests: %s
            Food Preference: %s
            Travel Style: %s
            
            Format: Destination Name - Why it matches (score/10)
            """, userId, tasteDnaDto.getBudget(), tasteDnaDto.getInterests(),
                tasteDnaDto.getFoodPreference() , tasteDnaDto.getTravelStyle());

    }

}
