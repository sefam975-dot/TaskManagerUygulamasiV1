package com.project.TaskManager.domain.repository;

import com.project.TaskManager.domain.enums.Role;
import com.project.TaskManager.domain.model.User;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface UserRepository {
    User save(User user);
    Optional<User> findById(Long userId);
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
    List<User> findAllActive();
    List<User> findByAdminApprovalPending();
    List<User> findByAdminApprovalPendingTrue();
    List<User> findByRoleAdminRoleExpiresAtBefore(Role role, LocalDateTime now);
}

/*
public interface UserRepository {
    User save(User user);
    Optional<User> findById(Long userId);
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
    List<User> findAllActive();
    List<User> findByAdminApprovalPending();
    List<User> findByAdminApprovalPendingTrue();


    List<User> findByRoleAdminRoleExpiresAtBefore(Role role, LocalDateTime now);

}

 */