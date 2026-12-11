package com.project.TaskManager.application.service;

import com.project.TaskManager.application.dto.request.TaskAssignRequest;
import com.project.TaskManager.application.dto.request.TaskStateUpdateRequest;
import com.project.TaskManager.application.dto.response.TaskAssignmentResponse;
import com.project.TaskManager.domain.model.TaskAssignment;

import java.util.List;
import java.util.Optional;

public interface TaskAssignmentService {
    TaskAssignmentResponse assignTask(TaskAssignRequest request);
    TaskAssignmentResponse updateTaskState(TaskStateUpdateRequest request);
    List<TaskAssignmentResponse> getAllAssignments();
    List<TaskAssignmentResponse> getAssignmentsByUserId(Long userId);
    List<TaskAssignmentResponse> getAssignmentsByTaskId(Long taskId);
    List<TaskAssignmentResponse> getAssignmentsByGroupId(Long groupId);
    void applyPenaltiesForOverdueTasks();

    // Optional<TaskAssignmentResponse> findByTaskAssignmentId(Long assignmentId) ;

        void checkAndApplyPenalties(); ///
}
