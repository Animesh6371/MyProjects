package com.ani.main.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ani.main.entity.Register;



@Repository
public interface UserRepository extends JpaRepository<Register, Integer>
{
	Optional<Register> findByEmail(String email);
}
