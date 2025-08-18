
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
    public ResponseEntity<?> createTeam(@RequestBody TeamDto teamDto) {
        try {
            teamService.createTeam(teamDto);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/{teamId}")
    public ResponseEntity<?> getTeamById(@PathVariable Integer teamId) {
        try {
            TeamDto teamDto = teamService.getTeamById(teamId);
            return ResponseEntity.ok(teamDto);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{teamId}")
    public ResponseEntity<?> updateTeam(@RequestBody TeamDto teamDto, @PathVariable Integer teamId) {
        try {
            TeamDto updatedTeam = teamService.updateTeam(teamDto, teamId);
            return ResponseEntity.ok(updatedTeam);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{teamId}")
    public ResponseEntity<?> deleteTeam(@PathVariable Integer teamId) {
        try {
            teamService.deleteTeam(teamId);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/{teamId}/members")
    public ResponseEntity<?> addTeamMember(@PathVariable Integer teamId, @RequestParam String userEmail) {
        try {
            teamService.addTeamMember(teamId, userEmail);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{teamId}/members")
    public ResponseEntity<?> removeTeamMember(@PathVariable Integer teamId, @RequestParam String userEmail) {
        try {
            teamService.removeTeamMember(teamId, userEmail);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/{teamId}/leads")
    public ResponseEntity<?> addTeamLead(@PathVariable Integer teamId, @RequestParam String userEmail) {
        try {
            teamService.addTeamLead(teamId, userEmail);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{teamId}/leads")
    public ResponseEntity<?> removeTeamLead(@PathVariable Integer teamId, @RequestParam String userEmail) {
        try {
            teamService.removeTeamLead(teamId, userEmail);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<?> getAllTeams() {
        try {
            List<TeamDto> teams = teamService.getAllTeams();
            return ResponseEntity.ok(teams);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/department/{department}")
    public ResponseEntity<?> getTeamByDepartment(@PathVariable Department department) {
        try {
            List<TeamDto> teams = teamService.getTeamByDepartment(department);
            return ResponseEntity.ok(teams);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
