package com.incidentbuddy.incident_management.repositories;

import com.incidentbuddy.incident_management.models.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CommentRepo extends JpaRepository<Comment, Integer> {
    Optional<Comment> findById(Integer id);
    List<Comment> findAll();
}