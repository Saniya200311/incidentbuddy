package com.incidentbuddy.incident_management.services;

import java.util.List;

import com.incidentbuddy.incident_management.payloads.CommentDto;

public interface AssignIncident {

    public void assignIncidentToTeam(Integer incidentId, Integer teamId, Integer managerId);

    public void reassignIncidentToTeam(Integer incidentId, Integer teamId, Integer managerId);

    public List<CommentDto> checkCommentsOfIncident(Integer incidentId);

    public String getIncidentDailySummary(Integer incidentId);

    public String getIncidentWeeklySummary(Integer incidentId);
}
