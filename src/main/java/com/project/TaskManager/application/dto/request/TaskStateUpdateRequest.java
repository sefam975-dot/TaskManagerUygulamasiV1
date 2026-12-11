package com.project.TaskManager.application.dto.request;

import com.project.TaskManager.domain.enums.TaskState;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TaskStateUpdateRequest {
    //private Long taskAssignmentId;
    private Long assignmentId;
    private TaskState newState;
    private Long userId;
}