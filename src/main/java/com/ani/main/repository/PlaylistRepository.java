package com.ani.main.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ani.main.entity.Playlist;
import com.ani.main.entity.Register;

@Repository
public interface PlaylistRepository extends JpaRepository<Playlist, Long>
{
	List <Playlist>findByUser(Register user);
}
