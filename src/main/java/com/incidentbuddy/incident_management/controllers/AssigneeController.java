package com.incidentbuddy.incident_management.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.incidentbuddy.incident_management.models.enums.TaskStatus;
import com.incidentbuddy.incident_management.payloads.IncidentDto;
import com.incidentbuddy.incident_management.payloads.TaskDto;
import com.incidentbuddy.incident_management.services.AssigneeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/assignee")
public class AssigneeController {
    @Autowired
    private AssigneeService assigneeService;

    @GetMapping("/tasks")
    public ResponseEntity<List<TaskDto>> getAssignedTasks(@RequestParam Integer id) {
        try {
            return new ResponseEntity<>(assigneeService.getAllAssignedTasks(id), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(List.of(new TaskDto()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/task/{id}")
    public ResponseEntity<TaskDto> getTask(@PathVariable Integer id) {
        try {
            return ResponseEntity.ok(assigneeService.getTaskById(id));
        } catch (Exception e) {
            return new ResponseEntity<>(new TaskDto(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/follow-up/{taskId}")
    public ResponseEntity<String> addFollowUp(@RequestBody String followUp, @PathVariable Integer taskId) {
        try {
            assigneeService.addTaskFollowUp(taskId, followUp);
            return new ResponseEntity<>("Added follow up", HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("follow up adding failed:\n" + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/status/{id}")
    public ResponseEntity<String> UpdateStatus(@PathVariable Integer id, @RequestBody TaskStatus status) {
        try {
            assigneeService.updateTaskStatus(id, status);
            return ResponseEntity.ok().body("Updated task status");
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("status update failed:\n" + e.getMessage());
        }
    }

    @GetMapping("/incident/{taskId}")
    public ResponseEntity<IncidentDto> getIncidEntity(@PathVariable Integer taskId) {
        try {
            return ResponseEntity.ok(assigneeService.getIncidentByTaskId(taskId));
        } catch (Exception e) {
            return new ResponseEntity<>(new IncidentDto(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
