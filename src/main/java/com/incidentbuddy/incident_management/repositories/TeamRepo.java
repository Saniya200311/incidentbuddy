package com.incidentbuddy.incident_management.repositories;

import com.incidentbuddy.incident_management.models.Team;
import com.incidentbuddy.incident_management.models.enums.Department;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TeamRepo extends JpaRepository<Team, Integer> {

    Optional<Team> findByTeamCode(String code);

    Optional<List<Team>> findByDepartment(Department department);

    // List<Team> findAll();

}