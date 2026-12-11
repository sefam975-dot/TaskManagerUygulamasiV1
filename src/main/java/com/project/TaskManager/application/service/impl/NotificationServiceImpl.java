package com.project.TaskManager.application.service.impl;

import com.project.TaskManager.application.dto.response.NotificationResponse;
import com.project.TaskManager.application.service.NotificationService;
import com.project.TaskManager.domain.enums.NotificationType;
import com.project.TaskManager.domain.model.Notification;
import com.project.TaskManager.domain.repository.NotificationRepository;
import com.project.TaskManager.infrastructure.mapper.NotificationMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final NotificationMapper notificationMapper;

    @Override
    @Transactional
    public void sendNotification(Long userId, Long assignmentId, NotificationType type, String message) {
        Notification notification = Notification.builder()
                .userId(userId)
                .assignmentId(assignmentId)
                .notificationType(type)
                .message(message)
                .isRead(false)
                .createdAt(OffsetDateTime.now())
                .updatedAt(OffsetDateTime.now())
                .build();

        notificationRepository.save(notification);
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificationResponse> getUserNotifications(Long userId) {
        return notificationRepository.findByUserId(userId).stream()
                .map(notificationMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificationResponse> getUnreadUserNotifications(Long userId) {
        return notificationRepository.findUnreadByUserId(userId).stream()
                .map(notificationMapper::toResponse)
                .collect(Collectors.toList());
    }


    @Override
    @Transactional
    public List<NotificationResponse> markAsRead(Long notificationId) {
        Notification notification = notificationRepository.findByNotificationId(notificationId)
                .stream()
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Bildirim bulunamadı ID: " + notificationId));

        notification.setIsRead(true);
        notification.setUpdatedAt(OffsetDateTime.now());
        notificationRepository.save(notification);

        return notificationRepository.findByUserId(notification.getUserId())
                .stream()
                .map(notificationMapper::toResponse)
                .toList();
    }


    /*
    @Override
    @Transactional
    public List<NotificationResponse> markAsRead(Long notificationId) {
        Notification notification = notificationRepository.findByNotificationId(notificationId)
                .orElseThrow(() -> new IllegalArgumentException("Bildirim bulunamadı ID: " + notificationId));

        notification.setIsRead(true);
        notification.setUpdatedAt(OffsetDateTime.now());
        notificationRepository.save(notification);

        // Aynı kullanıcının tüm bildirimlerini getir
        return notificationRepository.findByUserId(notification.getUserId())
                .stream()
                .map(notificationMapper::toResponse)
                .toList();
    }

    */

    /// ////////////

    @Override
    public List<NotificationResponse> getNotificationsByUserId(Long userId) {
        // Todo: Bildirimleri veritabanından getirme mantığı eklenecek
        return notificationRepository.findByUserId(userId).stream()
                .map(notificationMapper::toResponse)
                .collect(Collectors.toList());
        //return new ArrayList<>();
    }

    @Override
    public List<NotificationResponse> getUnreadNotificationsByUserId(Long userId) {
        // Todo: Okunmamış bildirimleri veritabanından getirme mantığı eklenecek
        return notificationRepository.findUnreadByUserId(userId).stream()
                .map(notificationMapper::toResponse)
                .collect(Collectors.toList());
       // return new ArrayList<>();
    }

}


