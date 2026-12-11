package com.project.TaskManager.application.dto.response;

import com.project.TaskManager.domain.enums.NotificationType;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
public class NotificationResponse {
    private Long notificationId;
    private Long userId;
    private Long assignmentId;
    private NotificationType notificationType;
    private String message;
    private Boolean isRead;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
}