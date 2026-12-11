package com.project.TaskManager.infrastructure.persistence.repository.adapter;

import com.project.TaskManager.domain.model.Task;
import com.project.TaskManager.domain.repository.TaskRepository;
import com.project.TaskManager.infrastructure.mapper.TaskMapper;
import com.project.TaskManager.infrastructure.persistence.repository.jpa.TaskJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class TaskRepositoryAdapter implements TaskRepository {

    private final TaskJpaRepository taskJpaRepository;
    private final TaskMapper taskEntityMapper;


    @Override
    public Task save(Task task) {
        var entity = taskEntityMapper.toEntity(task);
        var savedEntity = taskJpaRepository.save(entity);
        return taskEntityMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Task> findById(Long taskId) {
        return taskJpaRepository.findById(taskId)
                .map(taskEntityMapper::toDomain);
    }

    @Override
    public Optional<Task> findActiveById(Long taskId) {
        return taskJpaRepository.findByTaskIdAndIsActiveTrue(taskId)  // TaskTaskId değil, TaskId
                .map(taskEntityMapper::toDomain);
    }

    @Override
    public List<Task> findAllActive() {
        return taskJpaRepository.findByIsActiveTrue()                 // TaskIsActiveTrue değil
                .stream()
                .map(taskEntityMapper::toDomain)
                .toList();
    }

    @Override
    public void delete(Long taskId) {
        taskJpaRepository.deleteById(taskId);
    }


    /*
    @Override
    public Task save(Task task) {
        var entity = taskEntityMapper.toEntity(task);
        var savedEntity = taskJpaRepository.save(entity);
        return taskEntityMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Task> findById(Long taskId) {
        return taskJpaRepository.findById(taskId)
                .map(taskEntityMapper::toDomain);
    }

    @Override
    public Optional<Task> findActiveById(Long taskId) {
        return taskJpaRepository.findByTaskTaskIdAndIsActiveTrue(taskId)
                .map(taskEntityMapper::toDomain);
    }

    @Override
    public List<Task> findAllActive() {
        return taskJpaRepository.findByTaskIsActiveTrue()
                .map(taskEntityMapper::toDomain);
    }

    @Override
    public void delete(Long taskId) {
        taskJpaRepository.deleteById(taskId);
    }

     */
}
