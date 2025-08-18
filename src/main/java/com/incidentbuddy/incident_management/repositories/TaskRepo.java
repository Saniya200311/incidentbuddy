package com.incidentbuddy.incident_management.repositories;

import com.incidentbuddy.incident_management.models.Task;
import com.incidentbuddy.incident_management.models.User;
import com.incidentbuddy.incident_management.models.enums.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Date;
import java.util.List;

public interface TaskRepo extends JpaRepository<Task, Integer> {

    // Methods required by your service
    List<Task> findByIncidentId(Integer incidentId);

    List<Task> findByAssignedTo(User user);

    List<Task> findByDescriptionContaining(String keyword);

    // Corrected return type from Optional<List<Task>> to List<Task>
    List<Task> findByStatus(TaskStatus status);

    @Query("SELECT t FROM Task t WHERE t.createdAt BETWEEN :startDate AND :endDate")
    List<Task> findTasksByDateRange(@Param("startDate") Date startDate, @Param("endDate") Date endDate);
}