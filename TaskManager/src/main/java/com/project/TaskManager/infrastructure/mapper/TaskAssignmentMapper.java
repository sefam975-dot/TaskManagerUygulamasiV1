package com.project.TaskManager.infrastructure.mapper;

import com.project.TaskManager.application.dto.response.TaskAssignmentResponse;
import com.project.TaskManager.domain.model.TaskAssignment;
import com.project.TaskManager.infrastructure.persistence.entity.TaskAssignmentEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TaskAssignmentMapper {
    TaskAssignment toModel(TaskAssignmentEntity entity);
    TaskAssignmentEntity toEntity(TaskAssignment model);
    TaskAssignmentResponse toResponse(TaskAssignment model);
}