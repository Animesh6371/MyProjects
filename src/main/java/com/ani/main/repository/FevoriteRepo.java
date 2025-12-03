package com.ani.main.repository;

import com.ani.main.entity.Myfevorites;
import com.ani.main.entity.Register; // Import Register
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional; // Import Optional

@Repository
public interface FevoriteRepo extends JpaRepository<Myfevorites,Long> {
	// In FevoriteRepo.java
	List<Myfevorites> findByRegisterId(Long registerId);

    // Add these two new methods:
    Optional<Myfevorites> findByRegisterAndYoutubeId(Register register, String youtubeId);
    List<Myfevorites> findByRegister(Register register);
}