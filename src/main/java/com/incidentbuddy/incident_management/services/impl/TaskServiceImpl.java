
package com.incidentbuddy.incident_management.services.impl;

import com.incidentbuddy.incident_management.exceptions.ResourceNotFoundException;
import com.incidentbuddy.incident_management.models.Incident;
import com.incidentbuddy.incident_management.models.Subtasks;
import com.incidentbuddy.incident_management.models.Task;
import com.incidentbuddy.incident_management.models.User;
import com.incidentbuddy.incident_management.models.enums.TaskStatus;
import com.incidentbuddy.incident_management.payloads.SubtasksDto;
import com.incidentbuddy.incident_management.payloads.TaskDto;
import com.incidentbuddy.incident_management.repositories.IncidentRepo;
import com.incidentbuddy.incident_management.repositories.SubtasksRepo;
import com.incidentbuddy.incident_management.repositories.TaskRepo;
import com.incidentbuddy.incident_management.repositories.UserRepo;
import com.incidentbuddy.incident_management.services.TaskService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskServiceImpl implements TaskService {

    @Autowired
    private TaskRepo taskRepo;

    @Autowired
    private IncidentRepo incidentRepo;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private SubtasksRepo subtasksRepo;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public void createTask(Integer incidentId, TaskDto taskDto) {
        Incident incident = incidentRepo.findById(incidentId)
                .orElseThrow(() -> new ResourceNotFoundException("Incident", "id", incidentId.toString()));
        User assignedTo = userRepo.findByEmail(taskDto.getAssignedTo().getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("User", "email", taskDto.getAssignedTo().getEmail()));
        Task task = modelMapper.map(taskDto, Task.class);
        task.setIncident(incident);
        task.setAssignee(assignedTo);
        task.setCreatedAt(new Date());
        taskRepo.save(task);
    }

    @Override
    public void updateTask(Integer taskId, TaskDto taskDto) {
        Task task = taskRepo.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task", "id", taskId.toString()));
        User assignedTo = userRepo.findByEmail(taskDto.getAssignedTo().getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("User", "email", taskDto.getAssignedTo().getEmail()));
        task.setDescription(taskDto.getDescription());
        task.setStatus(taskDto.getStatus());
        task.setAssignee(assignedTo);
        if (taskDto.getDueDate() != null) {
            try {
                Date dueDate = new SimpleDateFormat("yyyy-MM-dd").parse(taskDto.getDueDate());
                task.setDueDate(dueDate);
            } catch (ParseException e) {
                throw new RuntimeException("Invalid date format for due date", e);
            }
        }
        taskRepo.save(task);
    }

    @Override
    public void deleteTask(Integer taskId) {
        Task task = taskRepo.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task", "id", taskId.toString()));
        taskRepo.delete(task);
    }

    @Override
    public TaskDto getTaskById(Integer taskId) {
        Task task = taskRepo.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task", "id", taskId.toString()));
        return modelMapper.map(task, TaskDto.class);
    }

    @Override
    public void createSubtask(Integer taskId, SubtasksDto subtasksDto) {
        Task task = taskRepo.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task", "id", taskId.toString()));
        Subtasks subtask = modelMapper.map(subtasksDto, Subtasks.class);
        subtask.setTask(task);
        subtask.setCreatedAt(new Date());
        subtasksRepo.save(subtask);
    }

    @Override
    public void updateSubtask(Integer subtaskId, SubtasksDto dto) {
        Subtasks subtask = subtasksRepo.findById(subtaskId)
                .orElseThrow(() -> new ResourceNotFoundException("Subtask", "id", subtaskId.toString()));
        subtask.setTitle(dto.getTitle());
        subtask.setDescription(dto.getDescription());
        subtask.setUpdatedAt(new Date());
        subtask.setDone(dto.getDone());
        subtasksRepo.save(subtask);
    }

    @Override
    public void deleteSubtask(Integer subtaskId) {
        Subtasks subtask = subtasksRepo.findById(subtaskId)
                .orElseThrow(() -> new ResourceNotFoundException("Subtask", "id", subtaskId.toString()));
        subtasksRepo.delete(subtask);
    }

    @Override
    public List<SubtasksDto> getAllSubtasks(Integer taskId) {
        Task task = taskRepo.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task", "id", taskId.toString()));
        List<Subtasks> subtasks = task.getSubtasks();
        return subtasks.stream()
                .map(subtask -> modelMapper.map(subtask, SubtasksDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<SubtasksDto> getAllSubtasksDone(Integer taskId) {
        Task task = taskRepo.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task", "id", taskId.toString()));
        List<Subtasks> doneSubtasks = task.getSubtasks().stream()
                .filter(Subtasks::getDone)
                .collect(Collectors.toList());
        return doneSubtasks.stream()
                .map(subtask -> modelMapper.map(subtask, SubtasksDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public Integer getAllSubtasksCompleted(Integer taskId) {
        Task task = taskRepo.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task", "id", taskId.toString()));
        return (int) task.getSubtasks().stream()
                .filter(Subtasks::getDone)
                .count();
    }

    @Override
    public SubtasksDto getSubtaskById(Integer id) {
        Subtasks subtask = subtasksRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Subtask", "id", id.toString()));
        return modelMapper.map(subtask, SubtasksDto.class);
    }

    @Override
    public List<TaskDto> getTasksByIncidentId(Integer incidentId) {
        List<Task> tasks = taskRepo.findByIncidentId(incidentId);
        return tasks.stream()
                .map(task -> modelMapper.map(task, TaskDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<TaskDto> getAllTasks() {
        List<Task> tasks = taskRepo.findAll();
        return tasks.stream()
                .map(task -> modelMapper.map(task, TaskDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<TaskDto> getTasksByAssignee(String assigneeEmail) {
        User user = userRepo.findByEmail(assigneeEmail)
                .orElseThrow(() -> new ResourceNotFoundException("User", "email", assigneeEmail));
        List<Task> tasks = taskRepo.findByAssignee(user);
        return tasks.stream()
                .map(task -> modelMapper.map(task, TaskDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<TaskDto> getTasksByStatus(TaskStatus status) {
        List<Task> tasks = taskRepo.findByStatus(status);
        return tasks.stream()
                .map(task -> modelMapper.map(task, TaskDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<TaskDto> getTasksByKeyword(String keyword) {
        List<Task> tasks = taskRepo.findByDescriptionContaining(keyword);
        return tasks.stream()
                .map(task -> modelMapper.map(task, TaskDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<TaskDto> getTasksByDateRange(String startDateStr, String endDateStr) {
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date startDate = formatter.parse(startDateStr);
            Date endDate = formatter.parse(endDateStr);
            List<Task> tasks = taskRepo.findTasksByDateRange(startDate, endDate);
            return tasks.stream()
                    .map(task -> modelMapper.map(task, TaskDto.class))
                    .collect(Collectors.toList());
        } catch (ParseException e) {
            throw new IllegalArgumentException("Invalid date format. Please use yyyy-MM-dd.", e);
        }
    }
}
