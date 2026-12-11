package com.project.TaskManager.infrastructure.mapper;

import com.project.TaskManager.domain.model.Notification;
import com.project.TaskManager.application.dto.response.NotificationResponse;
import com.project.TaskManager.infrastructure.persistence.entity.NotificationEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface NotificationMapper {
    Notification toDomain(NotificationEntity entity);
    NotificationEntity toEntity(Notification model);
  //
    NotificationResponse toResponse(Notification model);
}