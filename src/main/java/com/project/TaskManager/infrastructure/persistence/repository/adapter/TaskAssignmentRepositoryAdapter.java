package com.project.TaskManager.infrastructure.persistence.repository.adapter;

import com.project.TaskManager.domain.model.TaskAssignment;
import com.project.TaskManager.domain.repository.TaskAssignmentRepository;
import com.project.TaskManager.infrastructure.mapper.TaskAssignmentMapper;
import com.project.TaskManager.infrastructure.persistence.repository.jpa.TaskAssignmentJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class TaskAssignmentRepositoryAdapter implements TaskAssignmentRepository {

    private final TaskAssignmentJpaRepository taskAssignmentJpaRepository;
    private final TaskAssignmentMapper mapper;

    @Override
    public TaskAssignment save(TaskAssignment taskAssignment) {
        var entity = mapper.toEntity(taskAssignment);
        var savedEntity = taskAssignmentJpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public Optional<TaskAssignment> findByTaskAssignmentAssignmentId(Long assignmentId) {
        return Optional.empty();
    }

   /* @Override
    public Optional<TaskAssignment> findByTaskAssignmentId(Long assignmentId) {
        return taskAssignmentJpaRepository.findByTaskAssignmentAssignmentId(assignmentId).stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    */

    @Override
    public List<TaskAssignment> findAll() {
        return taskAssignmentJpaRepository.findAll().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<TaskAssignment> findByTaskId(Long taskId) {
        return taskAssignmentJpaRepository.findByAssignmentId(taskId).stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<TaskAssignment> findByUserId(Long userId) {
        return taskAssignmentJpaRepository.findByUser_UserId(userId).stream()  // JPA HATASI İÇİN findByUserUserId user->id yerine user, UserId diyae arayacak
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<TaskAssignment> findByGroupId(Long groupId) {
        return taskAssignmentJpaRepository.findByGroup_GroupId(groupId).stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override

    public void deleteById(Long assignmentId) {
        taskAssignmentJpaRepository.deleteById(assignmentId);
    }

}