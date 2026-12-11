package com.project.TaskManager.infrastructure.mapper;

import com.project.TaskManager.domain.model.Task;
import com.project.TaskManager.infrastructure.persistence.entity.TaskEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TaskMapper {
    Task toDomain(TaskEntity entity);
    TaskEntity toEntity(Task model);
}