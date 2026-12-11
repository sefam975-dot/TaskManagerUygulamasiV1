package com.project.TaskManager.application.dto.request;

import com.project.TaskManager.domain.enums.AssignmentRule;
import com.project.TaskManager.domain.enums.TaskPriority;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
public class TaskCreateRequest {
    private String title;
    private String description;
    private TaskPriority priority;
    private AssignmentRule assignmentRule;
    private OffsetDateTime dueDate;
    private Long createdBy;
}