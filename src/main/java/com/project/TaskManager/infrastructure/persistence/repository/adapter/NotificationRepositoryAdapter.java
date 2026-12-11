package com.project.TaskManager.infrastructure.persistence.repository.adapter;

import com.project.TaskManager.domain.model.Notification;
import com.project.TaskManager.domain.repository.NotificationRepository;
import com.project.TaskManager.infrastructure.mapper.NotificationMapper;
import com.project.TaskManager.infrastructure.persistence.repository.jpa.NotificationJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class NotificationRepositoryAdapter implements NotificationRepository {

    private final NotificationJpaRepository jpaRepository;
    private final NotificationMapper mapper;

    @Override
    public Notification save(Notification notification) {
        var entity = mapper.toEntity(notification);
        var savedEntity = jpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public List<Notification> findByNotificationId(Long notificationId) {
        return jpaRepository.findByNotificationId(notificationId).stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Notification> findByUserId(Long userId) {
        return jpaRepository.findByUser_UserId(userId).stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Notification> findUnreadByUserId(Long userId) {
        List<Notification> collect = jpaRepository.findByUser_UserIdAndIsReadFalse(userId).stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
        return collect;
    }
}