package com.incidentbuddy.incident_management.services.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.incidentbuddy.incident_management.exceptions.ResourceNotFoundException;
import com.incidentbuddy.incident_management.models.Subtasks;
import com.incidentbuddy.incident_management.models.Team;
import com.incidentbuddy.incident_management.models.User;
import com.incidentbuddy.incident_management.models.enums.Department;
import com.incidentbuddy.incident_management.payloads.SubtasksDto;
import com.incidentbuddy.incident_management.payloads.TeamDto;
import com.incidentbuddy.incident_management.repositories.SubtasksRepo;
import com.incidentbuddy.incident_management.repositories.TeamRepo;
import com.incidentbuddy.incident_management.repositories.UserRepo;
import com.incidentbuddy.incident_management.services.TeamService;

@Service
public class TeamServiceImpl implements TeamService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private TeamRepo teamRepo;

    @Override
    public void createTeam(TeamDto teamDto) {
        Team team = modelMapper.map(teamDto, Team.class);
        teamRepo.save(team);
    }

    @Override
    public TeamDto getTeamById(Integer teamId) {
        Team team = teamRepo.findById(teamId)
                .orElseThrow(() -> new ResourceNotFoundException("Team", "team id", teamId.toString()));
        return modelMapper.map(team, TeamDto.class);
    }

    @Override
    public TeamDto updateTeam(TeamDto teamDto, Integer teamId) {
        Team team = teamRepo.findById(teamId)
                .orElseThrow(() -> new ResourceNotFoundException("Team", "team id", teamId.toString()));
        modelMapper.map(teamDto, team); // update fields
        Team updatedTeam = teamRepo.save(team);
        return modelMapper.map(updatedTeam, TeamDto.class);
    }

    @Override
    public void deleteTeam(Integer teamId) {
        Team team = teamRepo.findById(teamId)
                .orElseThrow(() -> new ResourceNotFoundException("Team", "team id", teamId.toString()));
        teamRepo.delete(team);
    }

    @Override
    public void addTeamMember(Integer teamId, String userEmail) {
        Team team = teamRepo.findById(teamId)
                .orElseThrow(() -> new ResourceNotFoundException("Team", "team id", teamId.toString()));
        User user = userRepo.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User", "email", userEmail));
        team.getTeamMembers().add(user);
        teamRepo.save(team);
    }

    @Override
    public void removeTeamMember(Integer teamId, String userEmail) {
        Team team = teamRepo.findById(teamId)
                .orElseThrow(() -> new ResourceNotFoundException("Team", "team id", teamId.toString()));
        User user = userRepo.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User", "email", userEmail));
        team.getTeamMembers().remove(user);
        teamRepo.save(team);
    }

    @Override
    public void addTeamLead(Integer teamId, String userEmail) {
        Team team = teamRepo.findById(teamId)
                .orElseThrow(() -> new ResourceNotFoundException("Team", "team id", teamId.toString()));
        User user = userRepo.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User", "email", userEmail));
        team.getLeads().add(user);
        teamRepo.save(team);
    }

    @Override
    public void removeTeamLead(Integer teamId, String userEmail) {
        Team team = teamRepo.findById(teamId)
                .orElseThrow(() -> new ResourceNotFoundException("Team", "team id", teamId.toString()));
        User user = userRepo.findByEmail(userEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User", "email", userEmail));
        team.getLeads().remove(user);
        teamRepo.save(team);
    }

    @Override
    public List<TeamDto> getAllTeams() {
        List<Team> teams = teamRepo.findAll();
        return teams.stream()
                .map(team -> modelMapper.map(team, TeamDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<TeamDto> getTeamByDepartment(Department department) {
        List<Team> teams = teamRepo.findByDepartment(department)
                .orElseThrow(() -> new ResourceNotFoundException("Team", "department", department.name()));
        return teams.stream()
                .map(team -> modelMapper.map(team, TeamDto.class))
                .collect(Collectors.toList());
    }

    @Autowired
private SubtasksRepo subtasksRepo;

public List<SubtasksDto> getAllSubtasksForTeam(Integer teamId) {
    Team team = teamRepo.findById(teamId)
            .orElseThrow(() -> new ResourceNotFoundException("Team", "team id", teamId.toString()));
    List<Subtasks> subtasks = subtasksRepo.findByTask_Team(team);
    return subtasks.stream()
            .map(subtask -> modelMapper.map(subtask, SubtasksDto.class))
            .collect(Collectors.toList());
}

public List<SubtasksDto> getCompletedSubtasksForTeam(Integer teamId) {
    Team team = teamRepo.findById(teamId)
            .orElseThrow(() -> new ResourceNotFoundException("Team", "team id", teamId.toString()));
    List<Subtasks> subtasks = subtasksRepo.findByTask_TeamAndDone(team, true);
    return subtasks.stream()
            .map(subtask -> modelMapper.map(subtask, SubtasksDto.class))
            .collect(Collectors.toList());
}

public Integer countCompletedSubtasksForTeam(Integer teamId) {
    Team team = teamRepo.findById(teamId)
            .orElseThrow(() -> new ResourceNotFoundException("Team", "team id", teamId.toString()));
    List<Subtasks> completed = subtasksRepo.findByTask_TeamAndDone(team, true);
    return completed.size();
}

}