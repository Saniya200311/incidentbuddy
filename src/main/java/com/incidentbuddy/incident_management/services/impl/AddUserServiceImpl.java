package com.incidentbuddy.incident_management.services.impl;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.incidentbuddy.incident_management.exceptions.ResourceNotFoundException;
import com.incidentbuddy.incident_management.models.User;
import com.incidentbuddy.incident_management.payloads.UserDto;
import com.incidentbuddy.incident_management.repositories.UserRepo;
import com.incidentbuddy.incident_management.services.AddUserService;

@Service
public class AddUserServiceImpl implements AddUserService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public void addUser(UserDto userDto) {
        User user = modelMapper.map(userDto, User.class);
        userRepo.save(user);
    }

    @Override
    public void deleteUser(String userId) {
        User user = userRepo.findById(Integer.parseInt(userId))
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));
        userRepo.delete(user);
    }

    @Override
    public UserDto updateUser(UserDto userDto, String userId) {
        User user = userRepo.findById(Integer.parseInt(userId))
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));
        modelMapper.map(userDto, user); // update fields
        User updatedUser = userRepo.save(user);
        return modelMapper.map(updatedUser, UserDto.class);
    
    }
}