package com.project.TaskManager.infrastructure.persistence.repository.adapter;

import com.project.TaskManager.domain.model.TaskStateHistory;
import com.project.TaskManager.domain.repository.TaskStateHistoryRepository;
import com.project.TaskManager.infrastructure.mapper.TaskStateHistoryMapper;
import com.project.TaskManager.infrastructure.persistence.repository.jpa.TaskStateHistoryJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class TaskStateHistoryRepositoryAdapter implements TaskStateHistoryRepository {

    private final TaskStateHistoryJpaRepository jpaRepository;
    private final TaskStateHistoryMapper mapper;

    @Override
    public TaskStateHistory save(TaskStateHistory history) {
        var entity = mapper.toEntity(history);
        var savedEntity = jpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public Optional<TaskStateHistory> findById(Long taskStateHistoryId) {
        return jpaRepository.findByTaskStateHistoryId(taskStateHistoryId)
                .map(mapper::toDomain);
    }

    @Override
    public List<TaskStateHistory> findByTaskAssignmentId(Long assignmentId) {
        return jpaRepository.findByTaskAssignment_AssignmentId(assignmentId).stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }
}