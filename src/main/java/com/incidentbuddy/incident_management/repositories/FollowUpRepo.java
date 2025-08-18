package com.incidentbuddy.incident_management.repositories;

import com.incidentbuddy.incident_management.models.FollowUp;
import com.incidentbuddy.incident_management.models.Task;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FollowUpRepo extends JpaRepository<FollowUp, Integer> {

    Optional<List<FollowUp>> findByTask(Task task);

    Optional<List<FollowUp>> findByTaskId(Integer taskId);
}
