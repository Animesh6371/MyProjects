package com.ani.main.controllers;

import com.ani.main.services.AIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/ai")
public class AIController {

    @Autowired
    private AIService aiService;

    @PostMapping("/detect-mood")
    public ResponseEntity<Map<String, String>> getMoodBasedQuery(@RequestBody Map<String, String> payload) {
        String text = payload.get("text");
        if (text == null || text.isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        // 1. Get the mood from the AI service
        String mood = aiService.detectMood(text);
        
        // 2. Convert the mood into a search query for music
        String searchQuery = moodToQuery(mood);
        
        // 3. Send the search query back to the frontend
        return ResponseEntity.ok(Map.of("query", searchQuery));
    }

    private String moodToQuery(String mood) {
        String baseQuery = switch (mood.toLowerCase()) {
            case "joy", "excitement", "optimism" -> "happy upbeat pop";
            case "sadness", "grief", "disappointment" -> "sad emotional acoustic";
            case "anger", "annoyance" -> "angry rock";
            case "love", "desire", "admiration" -> "romantic love";
            default -> "lofi hip hop relaxing";
        };
        // You can add context here, like "Chinese songs"
        return baseQuery + " songs";
    }
}

