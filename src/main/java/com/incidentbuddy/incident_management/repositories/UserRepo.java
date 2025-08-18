package com.incidentbuddy.incident_management.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.incidentbuddy.incident_management.models.User;
import java.util.List;

@Repository
public interface UserRepo extends JpaRepository<User, Integer> {
    Optional<User> findByEmail(String email);

    List<User> findAllByTeamId(Integer teamId);

    Optional<User> findById(Integer id);
    Optional<User> findByUsername(String username);



    


}
