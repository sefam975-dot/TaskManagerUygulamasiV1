package com.project.TaskManager.infrastructure.persistence.repository.jpa;

import com.project.TaskManager.domain.model.Task;
import com.project.TaskManager.infrastructure.persistence.entity.TaskEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TaskJpaRepository extends JpaRepository<TaskEntity, Long> {
    Optional<TaskEntity> findByTaskIdAndIsActiveTrue(Long taskId); //
    //Optional<TaskEntity> findByTaskId(Long taskId);


        List<TaskEntity> findByIsActiveTrue();
}