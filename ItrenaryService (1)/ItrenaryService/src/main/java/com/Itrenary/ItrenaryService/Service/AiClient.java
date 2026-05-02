package com.Itrenary.ItrenaryService.Service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class AiClient {

    private final ChatClient chatClient;

    public AiClient(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String getResponseFromAi(String prompt) {

        if (prompt == null || prompt.trim().isEmpty()) {
            throw new IllegalArgumentException("Prompt cannot be empty");
        }

        try {


            String response = chatClient
                    .prompt()
                    .user(prompt)   // better structured prompt
                    .call()
                    .content();



            return response;

        } catch (Exception e) {

            throw new RuntimeException("Failed to get AI response", e);
        }
    }
}
