package com.project.TaskManager.application.service;

import com.project.TaskManager.application.dto.response.NotificationResponse;
import com.project.TaskManager.domain.enums.NotificationType;

import java.util.List;

public interface NotificationService {
    void sendNotification(Long userId, Long taskAssignmentId, NotificationType type, String message);
    List<NotificationResponse> getUserNotifications(Long userId);
    List<NotificationResponse> getUnreadUserNotifications(Long userId);
    List<NotificationResponse> markAsRead(Long notificationId);

    List<NotificationResponse> getNotificationsByUserId(Long userId);
    List<NotificationResponse> getUnreadNotificationsByUserId(Long userId);
}
