package com.iwd.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.iwd.model.Chat;
import com.iwd.model.Project;

public interface ChatRepository extends JpaRepository<Chat, Long> {
    

	Chat findByProject(Project projectById);
	
//	List<Chat> findByProjectNameContainingIgnoreCase(String projectName);
}

