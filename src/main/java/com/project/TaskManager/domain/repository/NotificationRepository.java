package com.project.TaskManager.domain.repository;

import com.project.TaskManager.domain.model.Notification;

import java.util.List;

public interface NotificationRepository {
    Notification save(Notification notification);
    List<Notification> findByNotificationId(Long notificationId);
    List<Notification> findByUserId(Long userId);
    List<Notification> findUnreadByUserId(Long userId);
}