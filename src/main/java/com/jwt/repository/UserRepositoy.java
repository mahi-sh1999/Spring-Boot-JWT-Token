package com.jwt.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jwt.entity.User;

@Repository
public interface UserRepositoy  extends JpaRepository<User, Long>{
	
	
	Optional<User>findByUsername(String name);
	
	

}
