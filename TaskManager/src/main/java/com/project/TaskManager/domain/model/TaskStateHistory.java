package com.project.TaskManager.domain.model;

import com.project.TaskManager.domain.enums.TaskState;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TaskStateHistory {
    private Long taskStateHistoryId;
    //private Long taskAssignmentId;
    private Long assignmentId;

    private TaskState previousState;
    private TaskState newState;
    private Long changedBy;
    private OffsetDateTime changedAt;
    private Long version;
}