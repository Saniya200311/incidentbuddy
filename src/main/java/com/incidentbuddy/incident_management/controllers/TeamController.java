

package com.incidentbuddy.incident_management.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.incidentbuddy.incident_management.models.enums.Department;
import com.incidentbuddy.incident_management.payloads.TeamDto;
import com.incidentbuddy.incident_management.services.TeamService;

@RestController
@RequestMapping("/api/teams")
public class TeamController {

    @Autowired
    private TeamService teamService;

    @PostMapping
    public ResponseEntity<Void> createTeam(@RequestBody TeamDto teamDto) {
        teamService.createTeam(teamDto);
        return ResponseEntity.ok().build();
        }
    

    @GetMapping("/{teamId}")
    public ResponseEntity<TeamDto> getTeamById(@PathVariable Integer teamId) {
        TeamDto teamDto = teamService.getTeamById(teamId);
        return ResponseEntity.ok(teamDto);
    }

    @PutMapping("/{teamId}")
    public ResponseEntity<TeamDto> updateTeam(@RequestBody TeamDto teamDto, @PathVariable Integer teamId) {
        TeamDto updatedTeam = teamService.updateTeam(teamDto, teamId);
        return ResponseEntity.ok(updatedTeam);
    }

    @DeleteMapping("/{teamId}")
    public ResponseEntity<Void> deleteTeam(@PathVariable Integer teamId) {
        teamService.deleteTeam(teamId);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{teamId}/members")
    public ResponseEntity<Void> addTeamMember(@PathVariable Integer teamId, @RequestParam String userEmail) {
        teamService.addTeamMember(teamId, userEmail);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{teamId}/members")
    public ResponseEntity<Void> removeTeamMember(@PathVariable Integer teamId, @RequestParam String userEmail) {
        teamService.removeTeamMember(teamId, userEmail);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{teamId}/leads")
    public ResponseEntity<Void> addTeamLead(@PathVariable Integer teamId, @RequestParam String userEmail) {
        teamService.addTeamLead(teamId, userEmail);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{teamId}/leads")
    public ResponseEntity<Void> removeTeamLead(@PathVariable Integer teamId, @RequestParam String userEmail) {
        teamService.removeTeamLead(teamId, userEmail);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<List<TeamDto>> getAllTeams() {
        List<TeamDto> teams = teamService.getAllTeams();
        return ResponseEntity.ok(teams);
    }

    @GetMapping("/department/{department}")
    public ResponseEntity<List<TeamDto>> getTeamByDepartment(@PathVariable Department department) {
        List<TeamDto> teams = teamService.getTeamByDepartment(department);
        return ResponseEntity.ok(teams);
    }
}