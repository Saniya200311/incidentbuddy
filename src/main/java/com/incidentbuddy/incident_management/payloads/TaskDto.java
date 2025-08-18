package com.incidentbuddy.incident_management.payloads;

import com.incidentbuddy.incident_management.models.enums.TaskStatus;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date; // 1. Switched to java.util.Date

@Getter
@Setter
@NoArgsConstructor
public class TaskDto {

    private Integer id;
    private String description;
    private TaskStatus status;

    
    private UserDto assignedTo;

    
    private Date createdAt;

    
    private String dueDate;

   
    private Integer incidentId;
}