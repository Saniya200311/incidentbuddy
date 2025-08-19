package com.incidentbuddy.incident_management.payloads;

import java.sql.Date;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.incidentbuddy.incident_management.models.enums.Category;
import com.incidentbuddy.incident_management.models.enums.IncidentStatus;
import com.incidentbuddy.incident_management.models.enums.Priority;

import lombok.Data;

@Data
public class IncidentRequestDto {
    private Integer id;
    private String title;
    private String description;
    private Priority priority;
    private IncidentStatus status;
    private Date dateReported;
    private Date dateResolved;
    private Category category;
    private Integer reporterId;
    private Integer assignedToTeamId;
    private Integer managerId;
    private List<MultipartFile> attachments;
}
