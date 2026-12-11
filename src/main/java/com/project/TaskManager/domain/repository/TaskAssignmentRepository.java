package com.project.TaskManager.domain.repository;

import com.project.TaskManager.domain.model.TaskAssignment;

import java.util.List;
import java.util.Optional;

public interface TaskAssignmentRepository {
    TaskAssignment save(TaskAssignment taskAssignment);
    Optional<TaskAssignment> findByTaskAssignmentAssignmentId(Long assignmentId);
    List<TaskAssignment> findAll();
    List<TaskAssignment> findByTaskId(Long taskId);
    List<TaskAssignment> findByUserId(Long userId);
    List<TaskAssignment> findByGroupId(Long groupId);
    void deleteById(Long assignmentId);

}