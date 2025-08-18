package com.incidentbuddy.incident_management.repositories;

import com.incidentbuddy.incident_management.models.FollowUp;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FollowUpRepo extends JpaRepository<FollowUp, Integer> {
    Optional<FollowUp> findById(Integer id);
    List<FollowUp> findAll();
}