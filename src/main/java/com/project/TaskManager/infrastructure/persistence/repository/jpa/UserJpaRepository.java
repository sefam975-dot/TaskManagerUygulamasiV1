package com.project.TaskManager.infrastructure.persistence.repository.jpa;

import com.project.TaskManager.domain.enums.Role;
import com.project.TaskManager.infrastructure.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserJpaRepository extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity> findByUsername(String username);
    Optional<UserEntity> findByEmail(String email);
    /*boolean existsByUsername(String username);
    boolean existsByEmail(String email);

     */
    List<UserEntity> findByAdminApprovalPendingTrue();


    // Süresi Dolan Adminler
    List<UserEntity> findByRoleAndAdminRoleExpiresAtBefore(Role role, LocalDateTime now);
}
/* entity ile çöalışır */