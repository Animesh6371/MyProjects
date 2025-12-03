package com.ani.main.controllers;

import com.ani.main.services.YouTubeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/music")
public class MusicSearchController {

    @Autowired
    private YouTubeService youTubeService;

    @GetMapping("/search")
    public ResponseEntity<List<Map<String, String>>> searchMusic(@RequestParam String query) {
        // 1. Get the list of up to 25 songs from the YouTubeService
        List<Map<String, String>> results = youTubeService.searchVideos(query);
        
        // 2. Shuffle the list to randomize the order
        Collections.shuffle(results);
        
        // 3. Return a smaller, random sublist of up to 12 songs to the frontend
        return ResponseEntity.ok(results.subList(0, Math.min(results.size(), 12)));
    }
}

