package com.incidentbuddy.incident_management.repositories;

import com.incidentbuddy.incident_management.models.Incident;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface IncidentRepo extends JpaRepository<Incident, Integer> {
    Optional<Incident> findById(Integer id);
    List<Incident> findAll();
}