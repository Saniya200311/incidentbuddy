package com.incidentbuddy.incident_management.repositories;

import com.incidentbuddy.incident_management.models.Team;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TeamRepo extends JpaRepository<Team, Integer> {
    Optional<Team> findById(Integer id);
    List<Team> findAll();
}