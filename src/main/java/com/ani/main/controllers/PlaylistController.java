package com.ani.main.controllers;

import java.security.Principal;
import java.util.List;
import java.util.Random;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Controller;

import com.ani.main.Dto.SongDto;
import com.ani.main.entity.Playlist;
import com.ani.main.entity.Register;
import com.ani.main.repository.PlaylistRepository;
import com.ani.main.repository.UserRepository;
import com.ani.main.services.PlaylistService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;


@Controller
public class PlaylistController
{
	private final PlaylistRepository playlistRepository;
	private final UserRepository userRepository;
	private final PlaylistService playlistService;
	
	private static final List<String> COVER_IMAGE = List.of("/playlist/playlist1.jpg","/playlist/playlist2.jpg","/playlist/playlist3.jpg",
			"/playlist/playlist4.jpg","/playlist/playlist5.jpg","/playlist/playlist6.jpg","/playlist/playlist7.jpg","/playlist/playlist8.jpg",
			"/playlist/playlist9.jpg");
	
	
		public PlaylistController(PlaylistRepository playlistRepository, UserRepository userRepository,
			PlaylistService playlistService) {
		super();
		this.playlistRepository = playlistRepository;
		this.userRepository = userRepository;
		this.playlistService = playlistService;
	}
		
		 @PostMapping("/api/playlists/create")
		 @ResponseBody
		 public ResponseEntity<Playlist> createPlaylist(@RequestParam String name, Principal principal)
		 {
			Register user = userRepository.findByEmail(principal.getName())
					        .orElseThrow(()-> new UsernameNotFoundException("User not Found"));
			
			Playlist playlist = new Playlist();
			playlist.setName(name);
			playlist.setUser(user);
			playlist.setDescription("Your custom Collection");
			
			String randomCover = COVER_IMAGE.get(new Random().nextInt(COVER_IMAGE.size()));
	        playlist.setCoverImage(randomCover);
	        
	        Playlist savedPlaylist = playlistRepository.save(playlist);
	        return ResponseEntity.status(HttpStatus.CREATED).body(savedPlaylist);
		 }
		 
		 @GetMapping("/api/playlists/my-playlists")
		    @ResponseBody
		    public ResponseEntity<List<Playlist>> getUserPlaylists(Principal principal) {
		        Register user = userRepository.findByEmail(principal.getName())
		            .orElseThrow(() -> new UsernameNotFoundException("User not found"));
		        return ResponseEntity.ok(playlistRepository.findByUser(user));
		    }

		    @PostMapping("/api/playlists/{playlistId}/add-song")
		    @ResponseBody
		    public ResponseEntity<String> addSongToPlaylist(@PathVariable Long playlistId, @RequestBody SongDto songDto) {
		        try {
		            playlistService.addSongToPlaylist(playlistId, songDto);
		            return ResponseEntity.ok("Song added to playlist successfully.");
		        } catch (RuntimeException e) {
		            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
		        }
		    }
		
}
