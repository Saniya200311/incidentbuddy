package com.incidentbuddy.incident_management.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.incidentbuddy.incident_management.models.Incident;
import com.incidentbuddy.incident_management.models.Task;
import com.incidentbuddy.incident_management.models.enums.TaskStatus;

@Repository
public interface TaskRepo extends JpaRepository<Task, Integer> {
    // Task findById(Integer id);

    Optional<List<Incident>> findByIncident(Incident incident);

    Optional<List<Task>> findByTaskStatus(TaskStatus status);
}