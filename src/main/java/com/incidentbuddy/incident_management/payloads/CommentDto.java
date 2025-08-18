
package com.incidentbuddy.incident_management.payloads;

import java.sql.Date;

import lombok.Data;

@Data
public class CommentDto {
    private Integer id;
    private CommentDto comment;
    private Date commentedOn;
    private Integer commentorId;
    private IncidentDto incident;

}
