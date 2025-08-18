package com.incidentbuddy.incident_management.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.incidentbuddy.incident_management.models.Incident;
import com.incidentbuddy.incident_management.models.enums.IncidentStatus;
import com.incidentbuddy.incident_management.models.enums.Priority;

@Repository
public interface IncidentRepo extends JpaRepository<Incident, Integer> {

    Optional<List<Incident>> findByPriority(Priority priority);

    Optional<List<Incident>> findByIncidentStatus(IncidentStatus status);
}