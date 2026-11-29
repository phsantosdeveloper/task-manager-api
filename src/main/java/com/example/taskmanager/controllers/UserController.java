package com.example.taskmanager.controllers;

import com.example.taskmanager.dtos.UserResponseDTO;
import com.example.taskmanager.services.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/me")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_USER')")
    public ResponseEntity<UserResponseDTO> getMe() {
        UserResponseDTO dto = userService.getMe();
        return ResponseEntity.ok().body(dto);
    }
}
