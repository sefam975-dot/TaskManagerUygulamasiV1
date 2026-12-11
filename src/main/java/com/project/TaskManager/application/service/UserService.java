package com.project.TaskManager.application.service;

import com.project.TaskManager.application.dto.request.UserCreateRequest;
import com.project.TaskManager.application.dto.request.UserRoleUpdateRequest;
import com.project.TaskManager.application.dto.response.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse createUser(UserCreateRequest request);
    UserResponse getUserById(Long userId); // !!!!!!!!!!!!!!!!
    UserResponse getUserByUsername(String username);
    List<UserResponse> getAllActiveUsers();
    UserResponse updateUserRole(Long userId, UserRoleUpdateRequest request);
    void deleteUser(Long userId);

    List<UserResponse> getPendingAdminRequests();
    UserResponse processAdminRequest(Long userId, boolean adminApprovalPending); // controller çagırır

    void processAdminRequest(Long currentUserId, Long targetUserId, boolean approved, Integer durationDays, Long groupId);
    UserResponse requestAdminRole(Long userId);
    void punishGroupUser(Long adminId, Long targetUserId);



}