package com.incidentbuddy.incident_management.repositories;

import com.incidentbuddy.incident_management.models.Comment;
import com.incidentbuddy.incident_management.models.Incident;
import com.incidentbuddy.incident_management.models.User;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CommentRepo extends JpaRepository<Comment, Integer> {

    Optional<List<Comment>> findByIncident(Incident incident);

    Optional<List<Comment>> findByCommentor(User commentor);

    Optional<List<Comment>> findByIncidentId(Integer incidentId);

    Optional<List<Comment>> findByCommentorId(Integer commentorId);
}
