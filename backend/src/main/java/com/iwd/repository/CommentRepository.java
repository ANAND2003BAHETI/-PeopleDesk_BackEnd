package com.iwd.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.iwd.model.Comment;

public interface CommentRepository extends JpaRepository<Comment, Long> {

	List<Comment> findByIssueId(Long issueId);
}

