package com.project.TaskManager.domain.model;

import com.project.TaskManager.domain.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    private Long userId;
    private String username;
    private String password;
    private String email;

    private Role role;
    private Boolean isActive;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;

    private Boolean adminApprovalPending;

    private LocalDateTime adminRoleExpiresAt;
    //private Long assignedGroupId;
    private Long assignedGroupId;


}