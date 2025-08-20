package com.incidentbuddy.incident_management.services.impl;

import java.io.IOException;
import java.sql.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.incidentbuddy.incident_management.exceptions.ResourceNotFoundException;
import com.incidentbuddy.incident_management.models.Comment;
import com.incidentbuddy.incident_management.models.Incident;
import com.incidentbuddy.incident_management.models.User;
import com.incidentbuddy.incident_management.models.enums.Category;
import com.incidentbuddy.incident_management.models.enums.IncidentStatus;
import com.incidentbuddy.incident_management.models.enums.Priority;
import com.incidentbuddy.incident_management.payloads.IncidentDto;
import com.incidentbuddy.incident_management.payloads.IncidentRequestDto;
import com.incidentbuddy.incident_management.repositories.IncidentRepo;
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
        private S3ServiceImpl s3ServiceImpl;

        @Autowired
        private ObjectMapper objectMapper;

        @Override
        public void createIncident(IncidentRequestDto incidentDto, String email)
                        throws JsonMappingException, JsonProcessingException, IOException {

                User user = userRepo.findByEmail(email)
                                .orElseThrow(() -> new ResourceNotFoundException("user", "email", email));

                // upload multipart attachments (if any) to S3 and collect returned URLs
                List<String> attachments;
                try {
                        attachments = incidentDto.getAttachments() != null
                                        ? incidentDto.getAttachments().stream()
                                                        .map(attachment -> {
                                                                try {
                                                                        return s3ServiceImpl.uploadFile(attachment);
                                                                } catch (Exception e) {
                                                                        // skip failed upload for one file and continue
                                                                        return null;
                                                                }
                                                        })
                                                        .filter(s -> s != null)
                                                        .collect(Collectors.toList())
                                        : List.of();
                } catch (Exception e) {
                        attachments = List.of(); // fallback to empty list
                }

                // map request DTO to entity using ObjectMapper (convertValue)
                Incident incident = objectMapper.convertValue(incidentDto, Incident.class);
                incident.setDateReported(new Date(System.currentTimeMillis()));
                incident.setStatus(IncidentStatus.NEW);
                incident.setReporter(user);
                // overwrite attachments with uploaded URLs
                incident.setAttachments(attachments);

                incidentRepo.save(incident);

        }

        @Override
        public IncidentDto getIncidentById(Integer incidentId) {
                return incidentRepo.findById(incidentId)
                                .map(incident -> modelMapper.map(incident, IncidentDto.class))
                                .orElseThrow(() -> new ResourceNotFoundException("Incident", "id",
                                                incidentId.toString()));
        }

        @Override
        public void updateIncident(Integer incidentId, IncidentRequestDto incidentDto) {
                Incident incident = incidentRepo.findById(incidentId)
                                .orElseThrow(() -> new ResourceNotFoundException("Incident", "id",
                                                incidentId.toString()));

                // apply non-null fields from DTO onto existing entity using ObjectMapper
                try {
                        objectMapper.updateValue(incident, incidentDto);
                } catch (JsonMappingException | IllegalArgumentException e) {
                        // fallback to ModelMapper when updateValue fails
                        modelMapper.map(incidentDto, incident);
                }

                incidentRepo.save(incident);
        }

        @Override
        public void deleteIncident(Integer incidentId) {
                Incident incident = incidentRepo.findById(incidentId)
                                .orElseThrow(() -> new ResourceNotFoundException("Incident", "id",
                                                incidentId.toString()));

                incident.getAttachments().forEach(attachment -> {
                        Boolean deleteFile = s3ServiceImpl.deleteFile(attachment);
                        if (!deleteFile) {
                                throw new RuntimeException("failed to delete file");
                        }
                });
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
                                .orElseThrow(() -> new ResourceNotFoundException("Incident", "status",
                                                status.toString()));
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
                                .orElseThrow(() -> new ResourceNotFoundException("Incident", "priority",
                                                priority.toString()));
        }

        @Override
        public List<IncidentDto> getIncidentsByCategory(Category category) {
                return incidentRepo.findAll().stream()
                                .filter(incident -> incident.getCategory() != null
                                                && incident.getCategory().equals(category))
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
                Comment newComment = new Comment();
                newComment.setComment(comment);
                newComment.setCommentedOn(new Date(System.currentTimeMillis()));
                newComment.setCommentor(userRepo.findByEmail(email)
                                .orElseThrow(() -> new ResourceNotFoundException("User", "email", email)));
                Incident incident = incidentRepo.findById(incidentId)
                                .orElseThrow(() -> new ResourceNotFoundException("Incident", "id",
                                                incidentId.toString()));
                incident.getComments().add(newComment);
                incidentRepo.save(incident);
        }

}
