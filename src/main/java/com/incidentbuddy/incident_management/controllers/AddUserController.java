
package com.incidentbuddy.incident_management.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.incidentbuddy.incident_management.payloads.UserDto;
import com.incidentbuddy.incident_management.services.AddUserService;

@RestController
@RequestMapping("/api/users")
public class AddUserController {

    @Autowired
    private AddUserService addUserService;

    @PostMapping
    public ResponseEntity<Void> addUser(@RequestBody UserDto userDto) {
        addUserService.addUser(userDto);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> deleteUser(@PathVariable String userId) {
        addUserService.deleteUser(userId);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{userId}")
    public ResponseEntity<UserDto> updateUser(@RequestBody UserDto userDto, @PathVariable String userId) {
        UserDto updatedUser = addUserService.updateUser(userDto, userId);
        return ResponseEntity.ok(updatedUser);
        }    
    }