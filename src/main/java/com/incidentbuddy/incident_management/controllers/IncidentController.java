package com.incidentbuddy.incident_management.controllers;

import java.sql.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.incidentbuddy.incident_management.models.enums.Category;
import com.incidentbuddy.incident_management.models.enums.IncidentStatus;
import com.incidentbuddy.incident_management.models.enums.Priority;
import com.incidentbuddy.incident_management.payloads.IncidentDto;
import com.incidentbuddy.incident_management.payloads.IncidentRequestDto;
import com.incidentbuddy.incident_management.services.IncidentService;

@RestController
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RequestMapping("/incident")
public class IncidentController {

    @Autowired
    private IncidentService incidentService;

    /**
     * // This method in the `IncidentController` class is responsible for creating
     * a new incident. Here's a breakdown of what it does:
     * 
     * @param email
     * @param dto
     * @return
     */
    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasRole('REPORTER')")
    public ResponseEntity<String> createIncident(@RequestParam String email, @ModelAttribute IncidentRequestDto dto) {
        try {
            incidentService.createIncident(dto, email);
            return new ResponseEntity<String>("Incident successfully created", HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<String>("Incident creation failed:\n" + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * 
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public ResponseEntity<IncidentDto> getIncidentById(@PathVariable Integer id) {
        try {
            return new ResponseEntity<IncidentDto>(incidentService.getIncidentById(id), HttpStatus.OK);

        } catch (Exception e) {
            return new ResponseEntity<>(new IncidentDto(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('REPORTER','MANAGER')")
    public ResponseEntity<String> updateIncident(@PathVariable Integer id, @RequestBody IncidentRequestDto dto) {
        try {
            incidentService.updateIncident(id, dto);
            return new ResponseEntity<String>("Incident successfully updated", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<String>("Incident update failed:\n" + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<String> deleteIncident(@PathVariable Integer id) {
        try {
            incidentService.deleteIncident(id);
            return new ResponseEntity<>("Deleted successfully", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Deletion failed:\n" + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/")
    @PreAuthorize("hasAnyRole('MANAGER','ADMIN')")
    public ResponseEntity<List<IncidentDto>> getAllIncidents() {
        try {

            return new ResponseEntity<List<IncidentDto>>(incidentService.getAllIncidents(), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<List<IncidentDto>>(List.of(new IncidentDto()), HttpStatus.INTERNAL_SERVER_ERROR);

        }
    }

    // Filter by status: /incident/status?status=NEW
    @GetMapping("/status")
    @PreAuthorize("hasAnyRole('MANAGER','ADMIN')")
    public ResponseEntity<List<IncidentDto>> getIncidentsByStatus(@RequestParam IncidentStatus status) {
        try {
            return new ResponseEntity<>(incidentService.getIncidentsByStatus(status), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(List.of(new IncidentDto()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // By assignee id: /incident/assignee/{assigneeId}
    @GetMapping("/assignee/{assigneeId}")
    public ResponseEntity<List<IncidentDto>> getIncidentsByAssignee(@PathVariable Integer assigneeId) {
        try {
            return new ResponseEntity<>(incidentService.getIncidentsByAssignee(assigneeId), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(List.of(new IncidentDto()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // By reporter id: /incident/reporter/{reporterId}
    @GetMapping("/reporter/{reporterId}")
    @PreAuthorize("hasAnyRole('MANAGER','ADMIN')")
    public ResponseEntity<List<IncidentDto>> getIncidentsByReporter(@PathVariable Integer reporterId) {
        try {
            return new ResponseEntity<>(incidentService.getIncidentsByReporter(reporterId), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(List.of(new IncidentDto()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // By priority: /incident/priority?priority=HIGH
    @GetMapping("/priority")
    @PreAuthorize("hasAnyRole('MANAGER','ADMIN')")
    public ResponseEntity<List<IncidentDto>> getIncidentsByPriority(@RequestParam Priority priority) {
        try {
            return new ResponseEntity<>(incidentService.getIncidentsByPriority(priority), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(List.of(new IncidentDto()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // By category: /incident/category?category=NETWORK
    @GetMapping("/category")
    @PreAuthorize("hasAnyRole('MANAGER','ADMIN')")
    public ResponseEntity<List<IncidentDto>> getIncidentsByCategory(@RequestParam Category category) {
        try {
            return new ResponseEntity<>(incidentService.getIncidentsByCategory(category), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(List.of(new IncidentDto()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // By team id: /incident/team/{teamId}
    @GetMapping("/team/{teamId}")
    @PreAuthorize("hasAnyRole('MANAGER','ADMIN')")
    public ResponseEntity<List<IncidentDto>> getIncidentsByTeam(@PathVariable Integer teamId) {
        try {
            return new ResponseEntity<>(incidentService.getIncidentsByTeam(teamId), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(List.of(new IncidentDto()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // By date range: /incident/daterange?start=2023-01-01&end=2023-01-31
    @GetMapping("/daterange")
    @PreAuthorize("hasAnyRole('MANAGER','ADMIN')")
    public ResponseEntity<List<IncidentDto>> getIncidentsByDateRange(@RequestParam String start,
            @RequestParam String end) {
        try {
            Date startDate = Date.valueOf(start);
            Date endDate = Date.valueOf(end);
            return new ResponseEntity<>(incidentService.getIncidentsByDateRange(startDate, endDate), HttpStatus.OK);
        } catch (IllegalArgumentException ie) {
            return new ResponseEntity<>(List.of(new IncidentDto()), HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            return new ResponseEntity<>(List.of(new IncidentDto()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Keyword search: /incident/search?keyword=database
    @GetMapping("/search")
    @PreAuthorize("hasAnyRole('MANAGER','ADMIN')")
    public ResponseEntity<List<IncidentDto>> searchIncidentsByKeyword(@RequestParam String keyword) {
        try {
            return new ResponseEntity<>(incidentService.getIncidentsByKeyword(keyword), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(List.of(new IncidentDto()), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Add comment: POST /incident/{id}/comment?email=...&comment=...
    @PostMapping("/{id}/comment")
    public ResponseEntity<String> addIncidentComment(@PathVariable Integer id, @RequestParam String email,
            @RequestParam String comment) {
        try {
            incidentService.addIncidentComment(id, comment, email);
            return new ResponseEntity<>("Comment added", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Adding comment failed:\n" + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
