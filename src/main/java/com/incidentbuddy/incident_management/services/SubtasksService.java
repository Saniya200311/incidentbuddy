package com.incidentbuddy.incident_management.services;

import com.incidentbuddy.incident_management.models.Subtasks;
import com.incidentbuddy.incident_management.models.Task;
import com.incidentbuddy.incident_management.payloads.SubtasksDto;
import com.incidentbuddy.incident_management.repositories.SubtasksRepo;
import com.incidentbuddy.incident_management.repositories.TaskRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class SubtasksService {

    @Autowired
    private SubtasksRepo subtasksRepo;

    @Autowired
    private TaskRepo taskRepo;

    public SubtasksDto createSubtask(Integer taskId, SubtasksDto dto) {
        Task task = taskRepo.findById(taskId).orElseThrow(() -> new RuntimeException("Task not found"));
        Subtasks subtask = new Subtasks();
        subtask.setTitle(dto.getTitle());
        subtask.setDescription(dto.getDescription());
        subtask.setCreatedAt(dto.getCreatedAt());
        subtask.setUpdatedAt(dto.getUpdatedAt());
        subtask.setDone(dto.getDone());
        subtask.setTask(task);
        subtasksRepo.save(subtask);
        return mapToDto(subtask);
    }

    public SubtasksDto updateSubtask(Integer id, SubtasksDto dto) {
        Subtasks subtask = subtasksRepo.findById(id).orElseThrow(() -> new RuntimeException("Subtask not found"));
        subtask.setTitle(dto.getTitle());
        subtask.setDescription(dto.getDescription());
        subtask.setUpdatedAt(dto.getUpdatedAt());
        subtask.setDone(dto.getDone());
        subtasksRepo.save(subtask);
        return mapToDto(subtask);
    }

    public void deleteSubtask(Integer id) {
        subtasksRepo.deleteById(id);
    }

    public SubtasksDto getSubtaskById(Integer id) {
        Subtasks subtask = subtasksRepo.findById(id).orElseThrow(() -> new RuntimeException("Subtask not found"));
        return mapToDto(subtask);
    }

    public List<SubtasksDto> getSubtasksByDoneStatus(Boolean done) {
        Optional<List<Subtasks>> subtasks = subtasksRepo.findByDone(done);
        return subtasks.orElseThrow(() -> new RuntimeException("No subtasks found"))
                       .stream()
                       .map(this::mapToDto)
                       .collect(Collectors.toList());
    }

    private SubtasksDto mapToDto(Subtasks subtask) {
        SubtasksDto dto = new SubtasksDto();
        dto.setId(subtask.getId());
        dto.setTitle(subtask.getTitle());
        dto.setDescription(subtask.getDescription());
        dto.setCreatedAt(subtask.getCreatedAt());
        dto.setUpdatedAt(subtask.getUpdatedAt());
        dto.setDone(subtask.getDone());
        return dto;
    }
}
