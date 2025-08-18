package com.incidentbuddy.incident_management.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.incidentbuddy.incident_management.payloads.AuthenticationResponse;
import com.incidentbuddy.incident_management.payloads.LoginRequestDto;
import com.incidentbuddy.incident_management.payloads.UserDto;
import com.incidentbuddy.incident_management.payloads.UserRequestDto;
import com.incidentbuddy.incident_management.services.AuthService;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@CrossOrigin(origins = "*", allowedHeaders = "*")
// @RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private AuthService authService;

    @PostMapping("/register/admin")
    public ResponseEntity<AuthenticationResponse> registerAdmin(@RequestBody UserRequestDto dto) {
        AuthenticationResponse registered = authService.registerAdmin(dto);

        return ResponseEntity.ok(registered);
    }

    @PostMapping("/register/reporter")
    public ResponseEntity<AuthenticationResponse> registerReporter(@RequestBody UserRequestDto dto) {
        AuthenticationResponse registered = authService.registerReporter(dto);

        return ResponseEntity.ok(registered);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthenticationResponse> login(@RequestBody LoginRequestDto request) {
        AuthenticationResponse authenticatedUser = authService.authenticate(request);

        return ResponseEntity.ok(authenticatedUser);
    }

    @GetMapping("/user")
    public ResponseEntity<UserDto> getUser(@RequestParam String email) {
        return new ResponseEntity<UserDto>(authService.getUserByEmail(email), HttpStatus.OK);
    }

}
