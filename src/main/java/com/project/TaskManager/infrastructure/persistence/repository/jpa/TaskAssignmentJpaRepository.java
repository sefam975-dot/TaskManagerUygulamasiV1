package com.project.TaskManager.infrastructure.persistence.repository.jpa;

import com.project.TaskManager.infrastructure.persistence.entity.TaskAssignmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskAssignmentJpaRepository extends JpaRepository<TaskAssignmentEntity, Long> {
    List<TaskAssignmentEntity> findByAssignmentId(Long taskId);
    List<TaskAssignmentEntity> findByUser_UserId(Long userId);
    List<TaskAssignmentEntity> findByGroup_GroupId(Long groupId); //  !!!!!  SONRADAN EKLENDIII IHTIYAC HALINDE SILINEBILIR

            //List .findByTaskTaskId(taskId).stream()

}