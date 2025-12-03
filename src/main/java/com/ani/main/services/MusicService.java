package com.ani.main.services;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Service
public class MusicService {

    private final RestTemplate restTemplate = new RestTemplate();

    // 🔹 Your YouTube API Key here
    private static final String YOUTUBE_API_KEY = "AIzaSyCEEPbRMAets1if_0RU-xQnnPkoQgQg018";

    public String searchSongYouTube(String query) {
        try {
            // Encode query safely for URL
            String encodedQuery = URLEncoder.encode(query, StandardCharsets.UTF_8);

            String url = "https://www.googleapis.com/youtube/v3/search" +
                    "?part=snippet" +
                    "&maxResults=12" +
                    "&q=" + encodedQuery +
                    "&type=video" +
                    "&key=" + YOUTUBE_API_KEY;

            ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
            return response.getBody();
        } catch (Exception e) {
            e.printStackTrace();
            return "{\"error\":\"Failed to call YouTube API\"}";
        }
    }
}
