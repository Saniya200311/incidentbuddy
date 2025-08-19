package com.incidentbuddy.incident_management.repositories;

import java.util.List;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.incidentbuddy.incident_management.models.Subtasks;

@Repository
public interface SubtasksRepo extends JpaRepository<Subtasks, Integer> {
    Optional<List<Subtasks>> findByDone(Boolean done);

}
