package com.incidentbuddy.incident_management.services.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.incidentbuddy.incident_management.configs.AiConfig;
import com.incidentbuddy.incident_management.exceptions.ResourceNotFoundException;
import com.incidentbuddy.incident_management.models.FollowUp;
import com.incidentbuddy.incident_management.models.Incident;
import com.incidentbuddy.incident_management.models.Task;
import com.incidentbuddy.incident_management.payloads.CommentDto;
import com.incidentbuddy.incident_management.repositories.IncidentRepo;
import com.incidentbuddy.incident_management.repositories.TeamRepo;
import com.incidentbuddy.incident_management.repositories.UserRepo;
import com.incidentbuddy.incident_management.services.AssignIncident;

@Service
public class AssignIncidentImpl implements AssignIncident {

    @Autowired
    private IncidentRepo incidentRepo;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private TeamRepo teamRepo;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private AiConfig aiConfig;

    @Override
    public void assignIncidentToTeam(Integer incidentId, Integer teamId, Integer managerId) {
        Incident incident = incidentRepo.findById(incidentId)
                .orElseThrow(() -> new ResourceNotFoundException("incident", "Incident id", incidentId.toString()));
        incident.setManager(userRepo.findById(managerId).get());

        incident.setAssignedTo(teamRepo.findById(teamId)
                .orElseThrow(() -> new ResourceNotFoundException("team", "Team id", teamId.toString())));

        incidentRepo.save(incident);

    }

    @Override
    public void reassignIncidentToTeam(Integer incidentId, Integer teamId, Integer managerId) {
        Incident incident = incidentRepo.findById(incidentId)
                .orElseThrow(() -> new ResourceNotFoundException("incident", "Incident id", incidentId.toString()));
        incident.setManager(userRepo.findById(managerId).get());
        incident.setAssignedTo(teamRepo.findById(teamId)
                .orElseThrow(() -> new ResourceNotFoundException("team", "Team id", teamId.toString())));
        incidentRepo.save(incident);
    }

    @Override
    public List<CommentDto> checkCommentsOfIncident(Integer incidentId) {
        Incident incident = incidentRepo.findById(incidentId)
                .orElseThrow(() -> new ResourceNotFoundException("incident", "Incident id", incidentId.toString()));
        return incident.getComments().stream()
                .map(comment -> modelMapper.map(comment, CommentDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public String getIncidentDailySummary(Integer incidentId) {
        Incident incident = incidentRepo.findById(incidentId)
                .orElseThrow(() -> new ResourceNotFoundException("incident", "Incident id", incidentId.toString()));
        List<CommentDto> comments = incident.getComments().stream()
                .filter(comment -> comment.getCommentedOn().toLocalDate().isEqual(java.time.LocalDate.now()))
                .map(comment -> modelMapper.map(comment, CommentDto.class)).toList();

        List<FollowUp> followups = incident.getTasks().stream().map(Task::getFollowUps)
                .flatMap(List::stream)
                .filter(followUp -> followUp.getPostedOn().toLocalDate().isEqual(java.time.LocalDate.now()))
                .toList();

        StringBuilder prompt = new StringBuilder();
        comments.forEach(comment -> {
            prompt.append("Comment: ").append(comment.getComment()).append("\n");
        });
        followups.forEach(followUp -> {
            prompt.append("Follow-up: ").append(followUp.getComment()).append("\n");
        });

        StringBuilder summary = new StringBuilder();
        summary.append("Incident Title: ").append(incident.getTitle()).append("\n");

        String result = aiConfig.getPrompt(
                "Generate a daily summary of the incident based on the following comments and follow-ups:\n"
                        + prompt.toString());

        summary.append("Summary: ").append(result).append("\n");
        summary.append("Total Comments: ").append(comments.size()).append("\n");
        summary.append("Total Follow-ups: ").append(followups.size()).append("\n");
        return summary.toString();

    }

    @Override
    public String getIncidentWeeklySummary(Integer incidentId) {
        Incident incident = incidentRepo.findById(incidentId)
                .orElseThrow(() -> new ResourceNotFoundException("incident", "Incident id", incidentId.toString()));
        List<CommentDto> comments = incident.getComments().stream()
                .filter(comment -> comment.getCommentedOn().toLocalDate()
                        .isAfter(java.time.LocalDate.now().minusDays(7)))
                .map(comment -> modelMapper.map(comment, CommentDto.class)).toList();

        List<FollowUp> followups = incident.getTasks().stream().map(Task::getFollowUps)
                .flatMap(List::stream)
                .filter(followUp -> followUp.getPostedOn().toLocalDate()
                        .isAfter(java.time.LocalDate.now().minusDays(7)))
                .toList();

        StringBuilder prompt = new StringBuilder();
        comments.forEach(comment -> {
            prompt.append("Comment: ").append(comment.getComment()).append("\n");
        });
        followups.forEach(followUp -> {
            prompt.append("Follow-up: ").append(followUp.getComment()).append("\n");
        });

        StringBuilder summary = new StringBuilder();
        summary.append("Incident Title: ").append(incident.getTitle()).append("\n");

        String result = aiConfig.getPrompt(
                "Generate a weekly summary of the incident based on the following comments and follow-ups:\n"
                        + prompt.toString());

        summary.append("Summary: ").append(result).append("\n");
        summary.append("Total Comments: ").append(comments.size()).append("\n");
        summary.append("Total Follow-ups: ").append(followups.size()).append("\n");
        return summary.toString();
    }

}
