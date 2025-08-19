package com.incidentbuddy.incident_management.services.impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.incidentbuddy.incident_management.exceptions.ResourceNotFoundException;
import com.incidentbuddy.incident_management.models.User;
import com.incidentbuddy.incident_management.payloads.TeamDto;
import com.incidentbuddy.incident_management.payloads.UserDto;
import com.incidentbuddy.incident_management.repositories.UserRepo;
import com.incidentbuddy.incident_management.services.UserService;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private UserRepo userRepo;

    @Override
    public UserDto getUser(Integer id) {

        // return modelMapper.map(userRepo.findById(id)
        // .orElseThrow(() -> new ResourceNotFoundException("UserDto", "user id",
        // Integer.toString(id))),
        // UserDto.class);

        User user = userRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", id.toString()));

        UserDto userDto = modelMapper.map(user, UserDto.class);

        return userDto;
    }

    @Override
    public UserDto updateUser(UserDto userDto, String email) {
        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User", "email", email));
        modelMapper.map(userDto, user);
        User updatedUser = userRepo.save(user);
        return modelMapper.map(updatedUser, UserDto.class);

    }

    @Override
    public void deleteUser(Integer id) {
        try {
            userRepo.deleteById(id);
        } catch (Exception e) {
            throw new ResourceNotFoundException("User", "id", id.toString());
        }
    }

    @Override
    public UserDto getUserByEmail(String email) {
        return userRepo.findByEmail(email)
                .map(user -> modelMapper.map(user, UserDto.class))
                .orElseThrow(() -> new ResourceNotFoundException("User", "email", email));
    }

    @Override
    public UserDto getUserById(Integer id) {
        return userRepo.findById(id)
                .map(user -> modelMapper.map(user, UserDto.class))
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", id.toString()));
    }

    @Override
    public List<UserDto> getAllUsers() {
        List<User> users = userRepo.findAll();
        return users.stream()
                .map(user -> modelMapper.map(user, UserDto.class))
                .toList();
    }

    @Override
    public TeamDto getTeamByUserId(Integer userId) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId.toString()));

        if (user.getTeam() == null) {
            throw new ResourceNotFoundException("Team", "user id", userId.toString());
        }

        return modelMapper.map(user.getTeam(), TeamDto.class);
    }

    @Override
    public Boolean isTeamLead(String email) {
        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User", "email", email));
        if (user.getTeamLeading() != null) {
            return true;
        }
        return false;
    }

}
