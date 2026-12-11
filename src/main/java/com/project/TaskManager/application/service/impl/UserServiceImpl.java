
/*
package com.project.TaskManager.application.service.impl;

import com.project.TaskManager.application.dto.request.UserCreateRequest;
import com.project.TaskManager.application.dto.request.UserRoleUpdateRequest;
import com.project.TaskManager.application.dto.response.UserResponse;
import com.project.TaskManager.application.exception.UserNotFoundException;
import com.project.TaskManager.application.service.UserService;
import com.project.TaskManager.domain.enums.Role;
import com.project.TaskManager.domain.model.User;
import com.project.TaskManager.domain.model.UserGroup;
import com.project.TaskManager.domain.repository.UserGroupRepository;
import com.project.TaskManager.domain.repository.UserRepository;
import com.project.TaskManager.infrastructure.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserGroupRepository userGroupRepository;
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
    public UserResponse getUserById(Long userId) {
        User user = userRepository.findById(userId)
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
    public UserResponse updateUserRole(Long userId, UserRoleUpdateRequest request) {
        User user = userRepository.findById(userId)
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
    public void deleteUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found"));
        user.setIsActive(false);
        user.setUpdatedAt(OffsetDateTime.now());
        userRepository.save(user);
    }

    @Override
    public List<UserResponse> getPendingAdminRequests() {
        List<User> pendingUsers = userRepository.findByAdminApprovalPendingTrue();
        return pendingUsers.stream()
                .map(userMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public UserResponse processAdminRequest(Long userId, boolean isApproved) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("Kullanıcı bulunamadı: " + userId));

        if (!Boolean.TRUE.equals(user.getAdminApprovalPending())) {
            throw new RuntimeException("Bu kullanıcının bekleyen bir adminlik isteği bulunmuyor.");
        }

        user.setRole(isApproved ? Role.ROLE_ADMIN : Role.ROLE_USER);
        user.setAdminApprovalPending(false);
        user.setUpdatedAt(OffsetDateTime.now());
        userRepository.save(user);
        return userMapper.toResponse(user);
    }

    @Override
    @Transactional
    public UserResponse requestAdminRole(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        if (Boolean.TRUE.equals(user.getAdminApprovalPending())
                && (user.getRole() == Role.ROLE_ADMIN || user.getRole() == Role.ROLE_SUPER_ADMIN)) {
            throw new RuntimeException("Bekleyen admin isteği mevcut");
        }

        user.setAdminApprovalPending(true);
        user.setUpdatedAt(OffsetDateTime.now());
        userRepository.save(user);
        return userMapper.toResponse(user);
    }

    @Override
    @Transactional
    public void processAdminRequest(Long currentUserId, Long targetUserId, boolean approved, Integer durationDays, Long groupId) {
        User currentUser = userRepository.findById(currentUserId)
                .orElseThrow(() -> new UserNotFoundException("İşlemi yapan kullanıcı bulunamadı."));

        User targetUser = userRepository.findById(targetUserId)
                .orElseThrow(() -> new UserNotFoundException("İşlem yapılacak kullanıcı bulunamadı."));

        if (currentUser.getRole() == Role.ROLE_ADMIN
                && (targetUser.getRole() == Role.ROLE_ADMIN || targetUser.getRole() == Role.ROLE_SUPER_ADMIN)) {
            throw new AccessDeniedException("Yetkiniz yetersiz! Bir admin, başka bir adminin rolünü değiştiremez.");
        }

        if (targetUser.getRole() == Role.ROLE_SUPER_ADMIN) {
            throw new AccessDeniedException("Süper Admin'in yetkileri değiştirilemez veya geri alınamaz!");
        }

        if (approved) {
            targetUser.setRole(Role.ROLE_ADMIN);
            targetUser.setAdminApprovalPending(false);
            if (durationDays != null && durationDays > 0) {
                targetUser.setAdminRoleExpiresAt(LocalDateTime.now().plusDays(durationDays));
            }

            if (groupId != null) {
                UserGroup userGroup = userGroupRepository.findByUserIdAndGroupIdAndIsActiveTrue(targetUserId, groupId)
                        .orElseGet(() -> UserGroup.builder()
                                .userId(targetUserId)
                                .groupId(groupId)
                                .isActive(true)
                                .joinedAt(OffsetDateTime.now())
                                .build());
                userGroupRepository.save(userGroup);
            }
        } else {
            targetUser.setRole(Role.ROLE_USER);
            targetUser.setAdminApprovalPending(false);
            targetUser.setAdminRoleExpiresAt(null);
        }

        targetUser.setUpdatedAt(OffsetDateTime.now());
        userRepository.save(targetUser);
    }

    @Override
    @Transactional
    public void punishGroupUser(Long adminId, Long targetUserId) {
        User admin = userRepository.findById(adminId)
                .orElseThrow(() -> new UserNotFoundException("Admin bulunamadı."));
        User targetUser = userRepository.findById(targetUserId)
                .orElseThrow(() -> new UserNotFoundException("Kullanıcı bulunamadı."));

        if (admin.getRole() == Role.ROLE_SUPER_ADMIN) {
            targetUser.setIsActive(false);
            targetUser.setUpdatedAt(OffsetDateTime.now());
            userRepository.save(targetUser);
            return;
        }

        boolean sharesActiveGroup = userGroupRepository.findById(adminId,targetUserId).stream()
                .filter(ug -> Boolean.TRUE.equals(ug.getIsActive()))
                .anyMatch(ug -> userGroupRepository.existsActiveByGroupIdAndUserId(ug.getGroupId(), targetUserId));

        if (!sharesActiveGroup) {
            throw new AccessDeniedException("Bu kullanıcıya ceza veremezsiniz! Kullanıcı sizin bulunduğunuz aktif grupta değil.");
        }

        targetUser.setIsActive(false);
        targetUser.setUpdatedAt(OffsetDateTime.now());
        userRepository.save(targetUser);
    }
}

 */
package com.project.TaskManager.application.service.impl;

import com.project.TaskManager.application.dto.request.UserCreateRequest;
import com.project.TaskManager.application.dto.request.UserRoleUpdateRequest;
import com.project.TaskManager.application.dto.response.UserResponse;
import com.project.TaskManager.application.exception.UserNotFoundException;
import com.project.TaskManager.application.service.UserService;
import com.project.TaskManager.domain.enums.Role;
import com.project.TaskManager.domain.model.User;
import com.project.TaskManager.domain.model.UserGroup;
import com.project.TaskManager.domain.repository.UserGroupRepository;
import com.project.TaskManager.domain.repository.UserRepository;
import com.project.TaskManager.infrastructure.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserGroupRepository userGroupRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    @Override
    public UserResponse createUser(UserCreateRequest request) {
        User user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .email(request.getEmail())
                //.role(Role.ROLE_USER)
                .role(request.getRole() != null ? request.getRole() : Role.ROLE_USER) // Request'ten gelen rolü alır, boşsa USER yapar
                .adminApprovalPending(false) // <-- Veritabanı hatasını çözen satır //
                .isActive(true)
                .createdAt(OffsetDateTime.now())
                .updatedAt(OffsetDateTime.now())
                .build();

        User savedUser = userRepository.save(user);
        return userMapper.toResponse(savedUser);
    }

    @Override
    public UserResponse getUserById(Long userId) {
        User user = userRepository.findById(userId)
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
    public UserResponse updateUserRole(Long userId, UserRoleUpdateRequest request) {
        User user = userRepository.findById(userId)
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
    public void deleteUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found"));
        user.setIsActive(false);
        user.setUpdatedAt(OffsetDateTime.now());
        userRepository.save(user);
    }

    @Override
    public List<UserResponse> getPendingAdminRequests() {
        List<User> pendingUsers = userRepository.findByAdminApprovalPendingTrue();
        return pendingUsers.stream()
                .map(userMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public UserResponse processAdminRequest(Long userId, boolean isApproved) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("Kullanıcı bulunamadı: " + userId));

        if (!Boolean.TRUE.equals(user.getAdminApprovalPending())) {
            throw new RuntimeException("Bu kullanıcının bekleyen bir adminlik isteği bulunmuyor.");
        }

        user.setRole(isApproved ? Role.ROLE_ADMIN : Role.ROLE_USER);
        user.setAdminApprovalPending(false);
        user.setUpdatedAt(OffsetDateTime.now());
        userRepository.save(user);
        return userMapper.toResponse(user);
    }

    @Override
    @Transactional
    public UserResponse requestAdminRole(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        if (Boolean.TRUE.equals(user.getAdminApprovalPending())
                && (user.getRole() == Role.ROLE_ADMIN || user.getRole() == Role.ROLE_SUPER_ADMIN)) {
            throw new RuntimeException("Bekleyen admin isteği mevcut");
        }

        user.setAdminApprovalPending(true);
        user.setUpdatedAt(OffsetDateTime.now());
        userRepository.save(user);
        return userMapper.toResponse(user);
    }

    @Override
    @Transactional
    public void processAdminRequest(Long currentUserId, Long targetUserId, boolean approved, Integer durationDays, Long groupId) {
        User currentUser = userRepository.findById(currentUserId)
                .orElseThrow(() -> new UserNotFoundException("İşlemi yapan kullanıcı bulunamadı."));

        User targetUser = userRepository.findById(targetUserId)
                .orElseThrow(() -> new UserNotFoundException("İşlem yapılacak kullanıcı bulunamadı."));

        if (currentUser.getRole() == Role.ROLE_ADMIN
                && (targetUser.getRole() == Role.ROLE_ADMIN || targetUser.getRole() == Role.ROLE_SUPER_ADMIN)) {
            throw new AccessDeniedException("Yetkiniz yetersiz! Bir admin, başka bir adminin rolünü değiştiremez.");
        }

        if (targetUser.getRole() == Role.ROLE_SUPER_ADMIN) {
            throw new AccessDeniedException("Süper Admin'in yetkileri değiştirilemez veya geri alınamaz!");
        }

        if (approved) {
            targetUser.setRole(Role.ROLE_ADMIN);
            targetUser.setAdminApprovalPending(false);
            if (durationDays != null && durationDays > 0) {
                targetUser.setAdminRoleExpiresAt(LocalDateTime.now().plusDays(durationDays));
            }

            if (groupId != null) {
                UserGroup userGroup = userGroupRepository.findActiveByUserIdAndGroupId(targetUserId, groupId)
                        .orElseGet(() -> UserGroup.builder()
                                .userId(targetUserId)
                                .groupId(groupId)
                                .isActive(true)
                                .joinedAt(OffsetDateTime.now())
                                .build());
                userGroupRepository.save(userGroup);
            }
        } else {
            targetUser.setRole(Role.ROLE_USER);
            targetUser.setAdminApprovalPending(false);
            targetUser.setAdminRoleExpiresAt(null);
        }

        targetUser.setUpdatedAt(OffsetDateTime.now());
        userRepository.save(targetUser);
    }

    @Override
    @Transactional
    public void punishGroupUser(Long adminId, Long targetUserId) {
        User admin = userRepository.findById(adminId)
                .orElseThrow(() -> new UserNotFoundException("Admin bulunamadı."));
        User targetUser = userRepository.findById(targetUserId)
                .orElseThrow(() -> new UserNotFoundException("Kullanıcı bulunamadı."));

        if (admin.getRole() == Role.ROLE_SUPER_ADMIN) {
            targetUser.setIsActive(false);
            targetUser.setUpdatedAt(OffsetDateTime.now());
            userRepository.save(targetUser);
            return;
        }

        boolean sharesActiveGroup = userGroupRepository.findActiveByUserId(adminId).stream()
                .filter(ug -> Boolean.TRUE.equals(ug.getIsActive()))
                .anyMatch(ug -> userGroupRepository.existsActiveByGroupIdAndUserId(ug.getGroupId(), targetUserId));

        if (!sharesActiveGroup) {
            throw new AccessDeniedException("Bu kullanıcıya ceza veremezsiniz! Kullanıcı sizin bulunduğunuz aktif grupta değil.");
        }

        targetUser.setIsActive(false);
        targetUser.setUpdatedAt(OffsetDateTime.now());
        userRepository.save(targetUser);
    }
}