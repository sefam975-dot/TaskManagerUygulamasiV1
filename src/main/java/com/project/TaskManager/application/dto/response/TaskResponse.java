package com.project.TaskManager.application.dto.response;

import com.project.TaskManager.domain.enums.AssignmentRule;
import com.project.TaskManager.domain.enums.TaskPriority;
import com.project.TaskManager.domain.enums.TaskState;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
public class TaskResponse {
    private Long taskId;
    private String title;
    private String description;
    private TaskPriority priority;
    private AssignmentRule assignmentRule;
    private OffsetDateTime dueDate;
    private TaskState status;
    private Long createdBy;
    private Boolean isActive;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
}