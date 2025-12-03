package com.ani.main.entity;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "Playlists")
public class Playlist 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	private String name;
	private String description;
	private String coverImage;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id")
	private Register user;
	
	@ManyToMany(fetch = FetchType.LAZY)
	@JoinTable(name = "playlist_songs",
				joinColumns = @JoinColumn(name = "playlist_id"),
				inverseJoinColumns = @JoinColumn(name = "song_id")
			)
	private Set<Song> songs = new HashSet<>();

	public Playlist() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Playlist(long id, String name, String description, String coverImage, Register user, Set<Song> songs) {
		super();
		this.id = id;
		this.name = name;
		this.description = description;
		this.coverImage = coverImage;
		this.user = user;
		this.songs = songs;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getCoverImage() {
		return coverImage;
	}

	public void setCoverImage(String coverImage) {
		this.coverImage = coverImage;
	}

	public Register getUser() {
		return user;
	}

	public void setUser(Register user) {
		this.user = user;
	}

	public Set<Song> getSongs() {
		return songs;
	}

	public void setSongs(Set<Song> songs) {
		this.songs = songs;
	}
}
