package com.incidentbuddy.incident_management.services;

import com.incidentbuddy.incident_management.payloads.AuthenticationResponse;
import com.incidentbuddy.incident_management.payloads.LoginRequestDto;
import com.incidentbuddy.incident_management.payloads.UserDto;
import com.incidentbuddy.incident_management.payloads.UserRequestDto;

public interface AuthService {
    public AuthenticationResponse registerAdmin(UserRequestDto userDto);

    public AuthenticationResponse registerReporter(UserRequestDto userDto);

    public AuthenticationResponse authenticate(LoginRequestDto userDto);

    public UserDto getUserByEmail(String email);
}
