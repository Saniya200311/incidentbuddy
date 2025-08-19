package com.incidentbuddy.incident_management.models;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;

/**
 * The `Subtasks` class represents subtasks with properties such as id, title,
 * description, createdAt, updatedAt, task association, and done status.
 */
@Entity
@Data
public class Subtasks {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String title;

    private String description;

    private Date createdAt;   // ✅ Changed to java.util.Date

    private Date updatedAt;   // ✅ Changed to java.util.Date

    @ManyToOne
    private Task task;

    private Boolean done;
}
