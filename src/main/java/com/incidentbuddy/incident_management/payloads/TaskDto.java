
package com.incidentbuddy.incident_management.payloads;

<<<<<<< SCRUM-36-Create-DTOs-for-all-the-entities-that-have-been-created
import com.incidentbuddy.incident_management.models.Incident;
import com.incidentbuddy.incident_management.models.enums.TaskStatus;
=======
import java.sql.Date;

import com.incidentbuddy.incident_management.models.TaskStatus;

>>>>>>> main
import lombok.Data;

@Data
public class TaskDto {
    private Integer id;
    private Incident incident;
    private Integer assigneeId;
    private String description;
    private TaskStatus status;
    private Date createdDate;
    private Date dueDate;

    // Getters and setters
    // ... (implement as above)
}
