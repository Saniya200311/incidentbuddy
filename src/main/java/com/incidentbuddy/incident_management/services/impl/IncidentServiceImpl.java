package com.incidentbuddy.incident_management.services.impl;

import java.sql.Date;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.incidentbuddy.incident_management.exceptions.ResourceNotFoundException;
import com.incidentbuddy.incident_management.models.Incident;
import com.incidentbuddy.incident_management.models.enums.Category;
import com.incidentbuddy.incident_management.models.enums.IncidentStatus;
import com.incidentbuddy.incident_management.models.enums.Priority;
import com.incidentbuddy.incident_management.payloads.IncidentDto;
import com.incidentbuddy.incident_management.repositories.IncidentRepo;
import com.incidentbuddy.incident_management.repositories.TeamRepo;
import com.incidentbuddy.incident_management.repositories.UserRepo;
import com.incidentbuddy.incident_management.services.IncidentService;

@Service
public class IncidentServiceImpl implements IncidentService {

    @Autowired
    private IncidentRepo incidentRepo;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private TeamRepo teamRepo;

    @Override
    public void createIncident(IncidentDto incidentDto, String email) {
        try {
            Incident incident = modelMapper.map(incidentDto, Incident.class);
            incident.setDateReported(new Date(System.currentTimeMillis()));

            if (email != null) {
                userRepo.findByEmail(email).ifPresent(user -> {
                    incident.setReporter(user);
                });

                incidentRepo.save(incident);
            } else {
                throw new ResourceNotFoundException("User", "email", email);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error creating incident: " + e.getMessage(), e);
        }

    }

    @Override
    public IncidentDto getIncidentById(Integer incidentId) {
        return incidentRepo.findById(incidentId)
                .map(incident -> modelMapper.map(incident, IncidentDto.class))
                .orElseThrow(() -> new ResourceNotFoundException("Incident", "id", incidentId.toString()));
    }

    @Override
    public void updateIncident(Integer incidentId, IncidentDto incidentDto) {
        Incident incident = incidentRepo.findById(incidentId)
                .orElseThrow(() -> new ResourceNotFoundException("Incident", "id", incidentId.toString()));

        modelMapper.map(incidentDto, incident);
        incidentRepo.save(incident);
    }

    @Override
    public void deleteIncident(Integer incidentId) {
        Incident incident = incidentRepo.findById(incidentId)
                .orElseThrow(() -> new ResourceNotFoundException("Incident", "id", incidentId.toString()));
        incidentRepo.delete(incident);
    }

    @Override
    public List<IncidentDto> getAllIncidents() {
        List<Incident> incidents = incidentRepo.findAll();
        return incidents.stream()
                .map(incident -> modelMapper.map(incident, IncidentDto.class))
                .toList();
    }

    @Override
    public List<IncidentDto> getIncidentsByStatus(IncidentStatus status) {
        return incidentRepo.findByStatus(status)
                .map(incidents -> incidents.stream()
                        .map(incident -> modelMapper.map(incident, IncidentDto.class))
                        .toList())
                .orElseThrow(() -> new ResourceNotFoundException("Incident", "status", status.toString()));
    }

    @Override
    public List<IncidentDto> getIncidentsByAssignee(Integer assigneeId) {
        userRepo.findById(assigneeId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", assigneeId.toString()));
        List<Incident> incidents = incidentRepo.findAll().stream()
                .filter(incident -> incident.getAssignedTo() != null
                        && incident.getAssignedTo().getId().equals(assigneeId))
                .toList();
        return incidents.stream()
                .map(incident -> modelMapper.map(incident, IncidentDto.class)).toList();
    }

    @Override
    public List<IncidentDto> getIncidentsByReporter(Integer reporterId) {
        userRepo.findById(reporterId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", reporterId.toString()));
        List<Incident> incidents = incidentRepo.findAll().stream()
                .filter(incident -> incident.getReporter() != null
                        && incident.getReporter().getId().equals(reporterId))
                .toList();
        return incidents.stream()
                .map(incident -> modelMapper.map(incident, IncidentDto.class)).toList();
    }

    @Override
    public List<IncidentDto> getIncidentsByPriority(Priority priority) {
        return incidentRepo.findByPriority(priority)
                .map(incidents -> incidents.stream()
                        .map(incident -> modelMapper.map(incident, IncidentDto.class))
                        .toList())
                .orElseThrow(() -> new ResourceNotFoundException("Incident", "priority", priority.toString()));
    }

    @Override
    public List<IncidentDto> getIncidentsByCategory(Category category) {
        return incidentRepo.findAll().stream()
                .filter(incident -> incident.getCategory() != null && incident.getCategory().equals(category))
                .map(incident -> modelMapper.map(incident, IncidentDto.class))
                .toList();
    }

    @Override
    public List<IncidentDto> getIncidentsByTeam(Integer teamId) {

        List<Incident> incidents = incidentRepo.findAll().stream()
                .filter(incident -> incident.getAssignedTo() != null
                        && incident.getAssignedTo().getId().equals(teamId))
                .toList();
        return incidents.stream()
                .map(incident -> modelMapper.map(incident, IncidentDto.class)).toList();
    }

    @Override
    public List<IncidentDto> getIncidentsByDateRange(Date startDate, Date endDate) {
        return incidentRepo.findAll().stream()
                .filter(incident -> incident.getDateReported() != null
                        && !incident.getDateReported().before(startDate)
                        && !incident.getDateReported().after(endDate))
                .map(incident -> modelMapper.map(incident, IncidentDto.class))
                .toList();
    }

    @Override
    public List<IncidentDto> getIncidentsByKeyword(String keyword) {
        return incidentRepo.findAll().stream()
                .filter(incident -> incident.getTitle().contains(keyword)
                        || incident.getDescription().contains(keyword))
                .map(incident -> modelMapper.map(incident, IncidentDto.class))
                .toList();
    }

    @Override
    public void addIncidentComment(Integer incidentId, String comment, String email) {
       
    }

}
