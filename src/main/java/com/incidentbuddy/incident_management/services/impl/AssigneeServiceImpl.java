package com.incidentbuddy.incident_management.services.impl;

import java.sql.Date;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.incidentbuddy.incident_management.exceptions.ResourceNotFoundException;
import com.incidentbuddy.incident_management.models.FollowUp;
import com.incidentbuddy.incident_management.models.Incident;
import com.incidentbuddy.incident_management.models.Task;
import com.incidentbuddy.incident_management.models.enums.TaskStatus;
import com.incidentbuddy.incident_management.payloads.IncidentDto;
import com.incidentbuddy.incident_management.payloads.TaskDto;
import com.incidentbuddy.incident_management.repositories.IncidentRepo;
import com.incidentbuddy.incident_management.repositories.TaskRepo;
import com.incidentbuddy.incident_management.repositories.UserRepo;
import com.incidentbuddy.incident_management.services.AssigneeService;

@Service
public class AssigneeServiceImpl implements AssigneeService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private IncidentRepo incidentRepo;

    @Autowired
    private TaskRepo taskRepo;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public List<TaskDto> getAllAssignedTasks(Integer userId) {
        List<Task> tasks = taskRepo.findByAssignee(userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId.toString())));
        return tasks.stream().map(task -> modelMapper.map(task, TaskDto.class)).toList();
    }

    @Override
    public TaskDto getTaskById(Integer taskId) {
        return modelMapper.map(taskRepo.findById(taskId), TaskDto.class);
    }

    @Override
    public void addTaskFollowUp(Integer taskId, String followUp) {
        FollowUp newFollowUp = new FollowUp();
        newFollowUp.setComment(followUp);
        newFollowUp.setPostedOn(new Date(System.currentTimeMillis()));
        Task task = taskRepo.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("task", "task id", taskId.toString()));
        task.getFollowUps().add(newFollowUp);
        taskRepo.save(task);
    }

    @Override
    public void updateTaskStatus(Integer taskId, TaskStatus status) {
        Task task = taskRepo.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task", "task id", taskId.toString()));
        task.setStatus(status);
        taskRepo.save(task);
    }

    @Override
    public IncidentDto getIncidentByTaskId(Integer taskId) {
        Incident foundIncident = incidentRepo.findAll().stream()
                .filter(incident -> incident.getTasks().stream().anyMatch(task -> task.getId().equals(taskId)))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Incident", "task id", taskId.toString()));
        return modelMapper.map(foundIncident, IncidentDto.class);
    }

}
