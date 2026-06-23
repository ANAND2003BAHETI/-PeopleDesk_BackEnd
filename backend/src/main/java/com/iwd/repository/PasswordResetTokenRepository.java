package com.iwd.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.iwd.model.PasswordResetToken;

public interface PasswordResetTokenRepository extends JpaRepository<PasswordResetToken, Integer> {
	PasswordResetToken findByToken(String token);
}
