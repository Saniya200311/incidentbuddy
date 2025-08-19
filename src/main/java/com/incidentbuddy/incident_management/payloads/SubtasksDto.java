package com.incidentbuddy.incident_management.payloads;

import java.sql.Date;

import lombok.Data;

@Data
public class SubtasksDto {
    private Integer id;

    private String title;

    private String description;

    private Date createdAt;

    private Date updatedAt;

    private TaskDto task;

    private Boolean done;
}
