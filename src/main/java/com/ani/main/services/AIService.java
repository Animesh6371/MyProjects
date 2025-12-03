package com.ani.main.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.LinkedHashMap;

@Service
public class AIService {

    @Value("${huggingface.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    @SuppressWarnings("unchecked")
    public String detectMood(String text) {
        // 1. Check if the API key was loaded correctly
        if (apiKey == null || apiKey.isBlank() || apiKey.equals("${HF_API_KEY}")) {
            System.err.println("!!! CRITICAL ERROR: Hugging Face API key is not configured. Please set the HF_API_KEY environment variable.");
            return "neutral"; // Fail early if key is missing
        }

        String apiUrl = "https://api-inference.huggingface.co/models/SamLowe/roberta-base-go_emotions";

        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json"); 
        headers.set("Authorization", "Bearer " + apiKey);

        String requestJson = "{\"inputs\":\"" + text.replace("\"", "\\\"") + "\"}";
        HttpEntity<String> entity = new HttpEntity<>(requestJson, headers);

        try {
            // Make the call to the AI model
            Object[][] response = restTemplate.postForObject(apiUrl, entity, Object[][].class);
            if (response != null && response.length > 0 && response[0].length > 0) {
                LinkedHashMap<String, Object> topEmotion = (LinkedHashMap<String, Object>) response[0][0];
                String detectedLabel = (String) topEmotion.get("label");
                
                System.out.println(">>> AI Detected Mood: " + detectedLabel);
                return detectedLabel;
            }
        } catch (Exception e) {
            System.err.println("!!! Error calling Hugging Face API: " + e.getMessage());
        }
        
        System.out.println(">>> AI failed, falling back to 'neutral'");
        return "neutral";
    }
}

