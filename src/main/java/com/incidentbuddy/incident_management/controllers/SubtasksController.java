package com.incidentbuddy.incident_management.controllers;

import com.incidentbuddy.incident_management.payloads.SubtasksDto;
import com.incidentbuddy.incident_management.services.SubtasksService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/subtasks")
public class SubtasksController {

    @Autowired
    private SubtasksService subtasksService;

    @PostMapping("/task/{taskId}")
    public ResponseEntity<SubtasksDto> createSubtask(@PathVariable Integer taskId, @RequestBody SubtasksDto dto) {
        SubtasksDto created = subtasksService.createSubtask(taskId, dto);
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SubtasksDto> updateSubtask(@PathVariable Integer id, @RequestBody SubtasksDto dto) {
        SubtasksDto updated = subtasksService.updateSubtask(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSubtask(@PathVariable Integer id) {
        subtasksService.deleteSubtask(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<SubtasksDto> getSubtaskById(@PathVariable Integer id) {
        SubtasksDto dto = subtasksService.getSubtaskById(id);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/done/{done}")
    public ResponseEntity<List<SubtasksDto>> getSubtasksByDoneStatus(@PathVariable Boolean done) {
        List<SubtasksDto> subtasks = subtasksService.getSubtasksByDoneStatus(done);
        return ResponseEntity.ok(subtasks);
    }
}
