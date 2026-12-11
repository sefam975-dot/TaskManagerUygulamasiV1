package com.project.TaskManager.application.dto.request;

import com.project.TaskManager.domain.enums.Role;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRoleStateRequest {
    private Role role;
    private Boolean isApproved;
}