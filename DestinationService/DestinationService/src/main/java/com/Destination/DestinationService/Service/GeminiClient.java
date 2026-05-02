package com.Destination.DestinationService.Service;



import com.Destination.DestinationService.Dto.GeminiRecommendation;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@Slf4j
public class GeminiClient {

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Value("${gemini.api.key:mock-key}")
    private String apiKey;

    @Value("${gemini.api.url:https://generativelanguage.googleapis.com/v1beta/models/gemini-pro:generateContent}")
    private String apiUrl;

    public GeminiRecommendation generateRecommendations(String prompt) {
        try {
            if ("mock-key".equals(apiKey)) {
                return mockResponse(prompt);
            }
            String jsonRequest = buildGeminiRequest(prompt);
            String response = restTemplate.postForObject(
                    apiUrl + "?key=" + apiKey,
                    jsonRequest,
                    String.class
            );
            return parseGeminiResponse(response);
        } catch (Exception e) {
            log.error("Gemini API failed: {}", e.getMessage());
            return fallbackRecommendation();
        }
    }

    public GeminiRecommendation mockResponse(String prompt) {
        return new GeminiRecommendation("""
            🎯 Personalized Recommendations:
            1. Paris, France - Romantic city breaks (9.2/10)
            2. Goa, India - Beach paradise (8.7/10)  
            3. Manali, India - Adventure mountains (8.9/10)
            4. Kerala, India - Backwaters & culture (9.0/10)
            5. Rajasthan, India - Heritage palaces (8.8/10)
            """);
    }

    private GeminiRecommendation fallbackRecommendation() {
        return new GeminiRecommendation("""
            Popular destinations:
            1. Paris - Romantic getaways
            2. Goa - Beach relaxation  
            3. Shimla - Mountain adventure
            4. Kerala - Backwaters
            5. Rajasthan - Heritage
            """);
    }

    private String buildGeminiRequest(String prompt) {
        return """
            {
              "contents": [{
                "parts": [{
                  "text": "%s"
                }]
              }],
              "generationConfig": {
                "temperature": 0.7,
                "topK": 40,
                "topP": 0.95,
                "maxOutputTokens": 1024
              }
            }
            """.formatted(prompt);
    }

    private GeminiRecommendation parseGeminiResponse(String response) {
        return new GeminiRecommendation("Parsed Gemini response: " + response);
    }
}

