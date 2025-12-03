package com.ani.main.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "fevorites")
public class Myfevorites 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@Column(name = "youtube_id")
	private String youtubeId;
	
	@Column(length = 500)
	private String title;
	
	@Column(length = 500)
	private String cover;
	
	@ManyToOne
	@JoinColumn(name = "user_id")
	private Register register;

	public Myfevorites() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Myfevorites(long id, String youtubeId, String title, String cover, Register register) {
		super();
		this.id = id;
		this.youtubeId = youtubeId;
		this.title = title;
		this.cover = cover;
		this.register = register;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getYoutubeId() {
		return youtubeId;
	}

	public void setYoutubeId(String youtubeId) {
		this.youtubeId = youtubeId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getCover() {
		return cover;
	}

	public void setCover(String cover) {
		this.cover = cover;
	}

	public Register getRegister() {
		return register;
	}

	public void setRegister(Register register) {
		this.register = register;
	}
	
}
