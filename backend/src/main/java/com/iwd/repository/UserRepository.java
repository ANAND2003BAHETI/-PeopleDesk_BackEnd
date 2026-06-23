package com.iwd.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.iwd.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
	
	public User findByEmail(String email);

}
