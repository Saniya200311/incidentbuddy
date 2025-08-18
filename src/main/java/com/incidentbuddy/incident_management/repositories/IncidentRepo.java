package com.incidentbuddy.incident_management.repositories;

import com.incidentbuddy.incident_management.models.Incident;
import com.incidentbuddy.incident_management.models.enums.IncidentStatus;
import com.incidentbuddy.incident_management.models.enums.Priority;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface IncidentRepo extends JpaRepository<Incident, Integer> {

    Optional<List<Incident>> findByPriority(Priority priority);

    Optional<List<Incident>> findByStatus(IncidentStatus status);
}