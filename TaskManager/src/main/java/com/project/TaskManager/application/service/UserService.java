package com.project.TaskManager.application.service;

import com.project.TaskManager.application.dto.request.UserCreateRequest;
import com.project.TaskManager.application.dto.request.UserRoleUpdateRequest;
import com.project.TaskManager.application.dto.response.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse createUser(UserCreateRequest request);
    UserResponse getUserById(Long id);
    UserResponse getUserByUsername(String username);
    List<UserResponse> getAllActiveUsers();
    UserResponse updateUserRole(Long id, UserRoleUpdateRequest request);
    void deleteUser(Long id);
}