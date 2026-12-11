package com.project.TaskManager.presentation.controller;

import com.project.TaskManager.application.dto.request.UserCreateRequest;
import com.project.TaskManager.application.dto.request.UserLoginRequest;
import com.project.TaskManager.application.dto.response.AuthResponse;
import com.project.TaskManager.application.dto.response.UserResponse;
import com.project.TaskManager.application.service.AuthService;
import com.project.TaskManager.application.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final UserService userService;


    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody UserLoginRequest request) {
        AuthResponse response = authService.login(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody UserCreateRequest request) {

        return ResponseEntity.ok(
                userService.createUser(request)
        );
    }

}