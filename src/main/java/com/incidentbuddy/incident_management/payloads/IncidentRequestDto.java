package com.incidentbuddy.incident_management.payloads;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.incidentbuddy.incident_management.models.enums.Category;
import com.incidentbuddy.incident_management.models.enums.Priority;

import lombok.Data;

@Data
public class IncidentRequestDto {
    private String title;
    private String description;
    private Category category;
    private Priority priority;
    private List<MultipartFile> attachments;
}
