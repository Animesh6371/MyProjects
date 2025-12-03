package com.ani.main.entity;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Song {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@Column(unique = true, nullable = false)
	private String videoId;

	private String title;
	private String thumbnailUrl;

	@ManyToMany(mappedBy = "songs")
	private Set<Playlist> playList = new HashSet<>();

	public Song() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Song(long id, String videoId, String title, String thumbnailUrl, Set<Playlist> playList) {
		super();
		this.id = id;
		this.videoId = videoId;
		this.title = title;
		this.thumbnailUrl = thumbnailUrl;
		this.playList = playList;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getVideoId() {
		return videoId;
	}

	public void setVideoId(String videoId) {
		this.videoId = videoId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getThumbnailUrl() {
		return thumbnailUrl;
	}

	public void setThumbnailUrl(String thumbnailUrl) {
		this.thumbnailUrl = thumbnailUrl;
	}

	public Set<Playlist> getPlayList() {
		return playList;
	}

	public void setPlayList(Set<Playlist> playList) {
		this.playList = playList;
	}
}
