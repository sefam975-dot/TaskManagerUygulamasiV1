package com.project.TaskManager.application.service;

import com.project.TaskManager.application.dto.request.UserCreateRequest;
import com.project.TaskManager.application.dto.request.UserLoginRequest;
import com.project.TaskManager.application.dto.response.AuthResponse;

public interface AuthService {
    AuthResponse login(UserLoginRequest request);
    // AuthResponse register(UserRegisterRequest request);
    AuthResponse register(UserCreateRequest request);

}