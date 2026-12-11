package com.project.TaskManager.domain.repository;

import com.project.TaskManager.domain.model.TaskStateHistory;

import java.util.List;
import java.util.Optional;

public interface TaskStateHistoryRepository {
    TaskStateHistory save(TaskStateHistory taskStateHistory);
    Optional<TaskStateHistory> findById(Long taskStateHistoryId);////////////!!!!!!!!!!!!!!!!
    List<TaskStateHistory> findByTaskAssignmentId(Long taskAssignmentId);
}