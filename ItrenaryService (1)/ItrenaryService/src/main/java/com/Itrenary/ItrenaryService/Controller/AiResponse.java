package com.Itrenary.ItrenaryService.Controller;

import com.Itrenary.ItrenaryService.Service.AiClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/itrenary")
public class AiResponse {

    private AiClient aiClient;

    public AiResponse(AiClient aiClient){
        this.aiClient = aiClient;
    }


    @GetMapping("/ai")
    public ResponseEntity<String> getitrenaries(){
        int days = 4;
        String destination = "Goa";

        String prompt = "Generate itineraries for the destination "
                + destination
                + " for the trip of "
                + days
                + " days. Include maximum 3 activities per day.";

        return ResponseEntity.ok(aiClient.getResponseFromAi(prompt));

    }
 }
