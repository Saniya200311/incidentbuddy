package com.incidentbuddy.incident_management.controllers;

import com.incidentbuddy.incident_management.payloads.TaskDto;
import com.incidentbuddy.incident_management.services.TaskService;
import com.incidentbuddy.incident_management.models.enums.TaskStatus;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @PostMapping("/{incidentId}")
    public void createTask(@PathVariable Integer incidentId, @RequestBody TaskDto taskDto) {
        taskService.createTask(incidentId, taskDto);
    }

  @PutMapping("/{taskId}")
public void updateTask(@PathVariable Integer taskId, @RequestBody TaskDto taskDto) {
    taskService.updateTask(taskId, taskDto);
}

    @DeleteMapping("/{taskId}")
    public void deleteTask(@PathVariable Integer taskId) {
        taskService.deleteTask(taskId);
    }

    @GetMapping("/{taskId}")
    public TaskDto getTaskById(@PathVariable Integer taskId) {
        return taskService.getTaskById(taskId);
    }

    @GetMapping("/incident/{incidentId}")
    public List<TaskDto> getTasksByIncidentId(@PathVariable Integer incidentId) {
        return taskService.getTasksByIncidentId(incidentId);
    }

    @GetMapping
    public List<TaskDto> getAllTasks() {
        return taskService.getAllTasks();
    }

    @GetMapping("/assignee/{email}")
    public List<TaskDto> getTasksByAssignee(@PathVariable String email) {
        return taskService.getTasksByAssignee(email);
    }

    @GetMapping("/status/{status}")
    public List<TaskDto> getTasksByStatus(@PathVariable TaskStatus status) {
        return taskService.getTasksByStatus(status);
    }

    @GetMapping("/search")
    public List<TaskDto> getTasksByKeyword(@RequestParam String keyword) {
        return taskService.getTasksByKeyword(keyword);
    }

    @GetMapping("/daterange")
    public List<TaskDto> getTasksByDateRange(@RequestParam String start, @RequestParam String end) {
        return taskService.getTasksByDateRange(start, end);
    }
}
