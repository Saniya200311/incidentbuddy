package com.incidentbuddy.incident_management.services.impl;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.incidentbuddy.incident_management.exceptions.InvalidCredentialsException;
import com.incidentbuddy.incident_management.exceptions.ResourceNotFoundException;
import com.incidentbuddy.incident_management.models.User;
import com.incidentbuddy.incident_management.models.enums.Role;
import com.incidentbuddy.incident_management.payloads.AuthenticationResponse;
import com.incidentbuddy.incident_management.payloads.LoginRequestDto;
import com.incidentbuddy.incident_management.payloads.UserDto;
import com.incidentbuddy.incident_management.payloads.UserRequestDto;
import com.incidentbuddy.incident_management.repositories.UserRepo;
import com.incidentbuddy.incident_management.services.AuthService;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private JwtServiceImpl jwtService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Override
    public AuthenticationResponse registerAdmin(UserRequestDto userDto) {
        User user = modelMapper.map(userDto, User.class);

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(Role.ADMIN);

        User savedUser = userRepo.save(user);

        String token = jwtService.generateToken(savedUser);

        return new AuthenticationResponse(token, savedUser.getEmail(), savedUser.getRole().name());

    }

    @Override
    public AuthenticationResponse registerReporter(UserRequestDto userDto) {
        User user = modelMapper.map(userDto, User.class);

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(Role.REPORTER);

        User savedUser = userRepo.save(user);

        String token = jwtService.generateToken(savedUser);

        return new AuthenticationResponse(token, savedUser.getEmail(), savedUser.getRole().name());
    }

    @Override
    public AuthenticationResponse authenticate(LoginRequestDto userDto) {
        try {
            // Map the request to a User object
            User user = modelMapper.map(userDto, User.class);

            // Attempt authentication
            authenticationManager
                    .authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));

            // Retrieve the user from the repository
            User byUsername = userRepo.findByEmail(user.getUsername())
                    .orElseThrow(() -> new ResourceNotFoundException("user", "username", user.getUsername()));

            // Generate JWT token
            String token = jwtService.generateToken(byUsername);

            // Return successful authentication response
            return new AuthenticationResponse(
                    token,
                    byUsername.getEmail(),
                    byUsername.getRole().name());

        } catch (AuthenticationException e) {
            // Handle authentication failure
            throw new InvalidCredentialsException("Invalid credentials");
        }
    }

    public UserDto getUserByEmail(String email) {
        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("user", "email", email));

        return modelMapper.map(user, UserDto.class);
    }

}
