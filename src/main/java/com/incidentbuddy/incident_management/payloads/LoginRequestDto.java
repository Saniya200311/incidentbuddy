package com.incidentbuddy.incident_management.payloads;

import lombok.Data;

@Data
public class LoginRequestDto {
    private String email;
    private String password;
}
