package com.incidentbuddy.incident_management.services;

import java.util.List;

import com.incidentbuddy.incident_management.models.enums.TaskStatus;
import com.incidentbuddy.incident_management.payloads.SubtasksDto;
import com.incidentbuddy.incident_management.payloads.TaskDto;

public interface TaskService {

    public void createTask(Integer incidentId, TaskDto taskDto);

    public void updateTask(Integer taskId, TaskDto taskDto);

    public void deleteTask(Integer taskId);

    public TaskDto getTaskById(Integer taskId);

    public void createSubtask(Integer taskId, SubtasksDto subtasksDto);

    public void updateSubtask(Integer subtaskId, SubtasksDto dto);

    public void deleteSubtask(Integer subtaskId);

    public List<TaskDto> getTasksByIncidentId(Integer incidentId);

    public List<TaskDto> getAllTasks();

    public List<SubtasksDto> getAllSubtasks(Integer taskId);

    public List<SubtasksDto> getAllSubtasksDone(Integer taskId);

    public Integer getAllSubtasksCompleted(Integer taskId);

    public SubtasksDto getSubtaskById(Integer id);

    public List<TaskDto> getTasksByAssignee(String assigneeEmail);

    public List<TaskDto> getTasksByStatus(TaskStatus status);

    public List<TaskDto> getTasksByKeyword(String keyword);

    public List<TaskDto> getTasksByDateRange(String startDate, String endDate);
}
