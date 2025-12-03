package com.ani.main.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ani.main.entity.Song;


@Repository
public interface SongRepository extends JpaRepository<Song, Long>
{
	Optional<Song> findByVideoId(String videoId);
}
