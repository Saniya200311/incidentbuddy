package com.incidentbuddy.incident_management.payloads;

import lombok.Data;

@Data
public class UserRequestDto {
    private String name;
    private String email;
    private String password;
    private String contact;
    private String profileImage;
}
