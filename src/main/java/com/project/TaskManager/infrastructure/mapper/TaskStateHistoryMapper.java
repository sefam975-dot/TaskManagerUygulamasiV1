package com.project.TaskManager.infrastructure.mapper;

import com.project.TaskManager.domain.model.TaskStateHistory;
import com.project.TaskManager.infrastructure.persistence.entity.TaskStateHistoryEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TaskStateHistoryMapper {
    TaskStateHistory toDomain(TaskStateHistoryEntity entity);
    TaskStateHistoryEntity toEntity(TaskStateHistory model);
}