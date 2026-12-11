package com.project.TaskManager.infrastructure.persistence.repository.jpa;

import com.project.TaskManager.infrastructure.persistence.entity.TaskStateHistoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TaskStateHistoryJpaRepository extends JpaRepository<TaskStateHistoryEntity, Long> {
    List<TaskStateHistoryEntity> findByTaskAssignment_AssignmentId(Long assignmentId);
    Optional<TaskStateHistoryEntity> findByTaskStateHistoryId(Long taskStateHistoryId);

}