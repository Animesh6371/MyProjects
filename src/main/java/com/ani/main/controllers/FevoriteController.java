package com.ani.main.controllers;

import com.ani.main.entity.Myfevorites;
import com.ani.main.entity.Register;
import com.ani.main.repository.FevoriteRepo;
import com.ani.main.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/favorites")
public class FevoriteController {

    private final FevoriteRepo favoriteRepo;
    private final UserRepository userRepo;

    public FevoriteController(FevoriteRepo favoriteRepo, UserRepository userRepo) {
        this.favoriteRepo = favoriteRepo;
        this.userRepo = userRepo;
    }

    // New, simplified endpoint to add/remove a favorite
    @PostMapping("/toggle")
    public ResponseEntity<?> toggleFavorite(@RequestBody FavoriteRequest request, Authentication authentication) {
        if (authentication == null) {
            return ResponseEntity.status(401).body("User not authenticated");
        }
        
        // Get user from the security context
        String email = authentication.getName();
        Register user = userRepo.findByEmail(email).orElse(null);;

        if (user == null) {
            return ResponseEntity.status(404).body("User not found");
        }

        // Check if this song is already a favorite for this user
        Optional<Myfevorites> existingFavorite = favoriteRepo.findByRegisterAndYoutubeId(user, request.getYoutubeId());

        if (existingFavorite.isPresent()) {
            // If it exists, delete it
            favoriteRepo.delete(existingFavorite.get());
            return ResponseEntity.ok("Removed from favorites");
        } else {
            // If it doesn't exist, create and save it
            Myfevorites newFavorite = new Myfevorites();
            newFavorite.setYoutubeId(request.getYoutubeId());
            newFavorite.setTitle(request.getTitle());
            newFavorite.setCover(request.getThumbnail()); // Use 'thumbnail' from JS
            newFavorite.setRegister(user);
            favoriteRepo.save(newFavorite);
            return ResponseEntity.ok("Added to favorites");
        }
    }

    // Endpoint to get the IDs of all favorited songs for the logged-in user
    @GetMapping("/ids")
    public ResponseEntity<List<String>> getFavoriteIds(Authentication authentication) {
        if (authentication == null) {
            return ResponseEntity.status(401).body(null);
        }
        String email = authentication.getName();
        Register user = userRepo.findByEmail(email).orElse(null);
        if (user == null) {
            return ResponseEntity.status(404).body(null);
        }

        List<Myfevorites> favorites = favoriteRepo.findByRegister(user);
        List<String> favoriteIds = favorites.stream()
                                            .map(Myfevorites::getYoutubeId)
                                            .collect(Collectors.toList());
        return ResponseEntity.ok(favoriteIds);
    }
}

// Create a new simple class for the request body
class FavoriteRequest {
    private String youtubeId;
    private String title;
    private String thumbnail;

    // Getters and Setters
    public String getYoutubeId() { return youtubeId; }
    public void setYoutubeId(String youtubeId) { this.youtubeId = youtubeId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getThumbnail() { return thumbnail; }
    public void setThumbnail(String thumbnail) { this.thumbnail = thumbnail; }
}