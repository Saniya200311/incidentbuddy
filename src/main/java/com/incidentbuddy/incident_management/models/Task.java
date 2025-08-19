package com.incidentbuddy.incident_management.models;

import java.util.ArrayList;
import java.util.Date; // Use java.util.Date
import java.util.List;

import com.incidentbuddy.incident_management.models.enums.TaskStatus;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "incident_id")
    private Incident incident;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User assignee; // Corrected name

    private String description;

    @OneToMany(mappedBy = "task", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Subtasks> subtasks = new ArrayList<>(); // added a new field for subtasks, each tasks should have several subtasks to determine percentage of the task done

    private TaskStatus status;

    private Date createdAt; // Corrected name and type

    private Date dueDate; // Corrected type

    @OneToMany(mappedBy = "task", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<FollowUp> followUps = new ArrayList<>();
}