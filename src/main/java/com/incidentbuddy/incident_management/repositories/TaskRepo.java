package com.incidentbuddy.incident_management.repositories;

import com.incidentbuddy.incident_management.models.Incident;
import com.incidentbuddy.incident_management.models.Task;
import com.incidentbuddy.incident_management.models.enums.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface TaskRepo extends JpaRepository<Task, Integer> {
    // Task findById(Integer id);

    Optional<List<Incident>> findByIncident(Incident incident);

    Optional<List<Task>> findByStatus(TaskStatus status);
}