package com.incidentbuddy.incident_management.services;

import java.io.IOException;
import java.sql.Date;
import java.util.List;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.incidentbuddy.incident_management.models.enums.Category;
import com.incidentbuddy.incident_management.models.enums.IncidentStatus;
import com.incidentbuddy.incident_management.models.enums.Priority;
import com.incidentbuddy.incident_management.payloads.IncidentDto;
import com.incidentbuddy.incident_management.payloads.IncidentRequestDto;

public interface IncidentService {

    public void createIncident(IncidentRequestDto incidentDto, String email)
            throws JsonMappingException, JsonProcessingException, IOException;

    public IncidentDto getIncidentById(Integer incidentId);

    public void updateIncident(Integer incidentId, IncidentRequestDto incidentDto);

    public void deleteIncident(Integer incidentId);

    public List<IncidentDto> getAllIncidents();

    public List<IncidentDto> getIncidentsByStatus(IncidentStatus status);

    public List<IncidentDto> getIncidentsByAssignee(Integer assigneeId);

    public List<IncidentDto> getIncidentsByReporter(Integer reporterId);

    public List<IncidentDto> getIncidentsByPriority(Priority priority);

    public List<IncidentDto> getIncidentsByCategory(Category category);

    public List<IncidentDto> getIncidentsByTeam(Integer teamId);

    public List<IncidentDto> getIncidentsByDateRange(Date startDate, Date endDate);

    public List<IncidentDto> getIncidentsByKeyword(String keyword);

    public void addIncidentComment(Integer incidentId, String comment, String email);

}
