package com.project.TaskManager.domain.repository;

import com.project.TaskManager.domain.model.Task;

import java.util.List;
import java.util.Optional;

public interface TaskRepository {
    Task save(Task task);
    Optional<Task> findById(Long taskId);
    Optional<Task> findActiveById(Long taskId);
    List<Task> findAllActive();
    void delete(Long taskId);


    /*Task save(Task task);
    Optional<Task> findByTaskAssignmentId(Long id);
    Optional<Task> findByTaskTaskIdAndIsActiveTrue(Long id);
    List<Task> findAllActive();
    void delete(Long id);

     */
}