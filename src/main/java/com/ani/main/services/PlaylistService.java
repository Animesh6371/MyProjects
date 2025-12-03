package com.ani.main.services;

import org.springframework.stereotype.Service;

import com.ani.main.Dto.SongDto;
import com.ani.main.entity.Playlist;
import com.ani.main.entity.Song;
import com.ani.main.repository.PlaylistRepository;
import com.ani.main.repository.SongRepository;

import jakarta.transaction.Transactional;

@Service
public class PlaylistService 
{
	private final PlaylistRepository playlistRepository;
	private final SongRepository songRepository;
	
	
	public PlaylistService(PlaylistRepository playlistRepository, SongRepository songRepository) {
		super();
		this.playlistRepository = playlistRepository;
		this.songRepository = songRepository;
	}


	@Transactional
	public void addSongToPlaylist(long playListId ,SongDto songDto)
	{
		Playlist playlist = playlistRepository.findById(playListId)
				.orElseThrow(()-> new RuntimeException("Playlist not found with id : "+ playListId));
		
		Song song = songRepository.findByVideoId(songDto.getVideoId())
				.orElseGet(()->{
						
								Song newSong = new Song();
								newSong.setVideoId(songDto.getVideoId());
								newSong.setTitle(songDto.getTitle());
								newSong.setThumbnailUrl(songDto.getThumbnailUrl());
								return songRepository.save(newSong);
							  });
		playlist.getSongs().add(song);
	}
}
