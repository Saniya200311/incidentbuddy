
package com.incidentbuddy.incident_management.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.incidentbuddy.incident_management.models.Team;
import com.incidentbuddy.incident_management.models.enums.Department;

@Repository
public interface TeamRepo extends JpaRepository<Team, Integer> {

    Optional<Team> finaByTeamCode(String code);

    Optional<List<Team>> findByDepartment(Department department);

    // List<Team> findAll();

}