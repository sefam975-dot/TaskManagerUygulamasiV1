package com.project.TaskManager.application.service.impl;

import com.project.TaskManager.application.dto.request.UserCreateRequest;
import com.project.TaskManager.application.dto.request.UserRoleUpdateRequest;
import com.project.TaskManager.application.dto.response.UserResponse;
import com.project.TaskManager.application.exception.UserNotFoundException;
import com.project.TaskManager.application.service.UserService;
import com.project.TaskManager.domain.enums.Role;
import com.project.TaskManager.domain.model.User;
import com.project.TaskManager.domain.repository.UserRepository;
import com.project.TaskManager.infrastructure.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    @Override
    public UserResponse createUser(UserCreateRequest request) {
        User user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.ROLE_USER)
                .isActive(true)
                .createdAt(OffsetDateTime.now())
                .updatedAt(OffsetDateTime.now())
                .build();

        User savedUser = userRepository.save(user);
        return userMapper.toResponse(savedUser);
    }

    @Override
    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found"));
        return userMapper.toResponse(user);
    }

    @Override
    public List<UserResponse> getAllActiveUsers() {
        return userRepository.findAllActive().stream()
                .map(userMapper::toResponse)
                .toList();
    }

    @Override
    public UserResponse updateUserRole(Long id, UserRoleUpdateRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found"));
        user.setRole(request.getRole());
        user.setUpdatedAt(OffsetDateTime.now());
        return userMapper.toResponse(userRepository.save(user));
    }

    @Override
    public UserResponse getUserByUsername(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException("User not found"));
        return userMapper.toResponse(user);
    }

    @Override
    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found"));
        user.setIsActive(false);
        user.setUpdatedAt(OffsetDateTime.now());
        userRepository.save(user);
    }
}