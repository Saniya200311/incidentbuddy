package com.incidentbuddy.incident_management.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.incidentbuddy.incident_management.models.Subtasks;
import com.incidentbuddy.incident_management.models.Team;

@Repository
public interface SubtasksRepo extends JpaRepository<Subtasks, Integer> {

    Optional<List<Subtasks>> findByDone(Boolean done);

    List<Subtasks> findByTask_Team(Team team);

    List<Subtasks> findByTask_TeamAndDone(Team team, Boolean done);
}
