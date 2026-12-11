package com.project.TaskManager.infrastructure.persistence.repository.jpa;

import com.project.TaskManager.domain.model.Notification;
import com.project.TaskManager.domain.model.Task;
import com.project.TaskManager.infrastructure.persistence.entity.NotificationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Repository
public interface NotificationJpaRepository extends JpaRepository<NotificationEntity, Long> {
    List<NotificationEntity> findByNotificationId(Long notificationId);
    //List<NotificationEntity> findByUserId(Long userId);
   // List<NotificationEntity> findByUserIdAndIsReadFalse(Long userId);List<NotificationEntity> findByUser_UserId(Long userId);
    //List<NotificationEntity> findByUser_UserIdAndIsReadFalse(Long userId);
    List<NotificationEntity> findByUser_UserId(Long userId);
    List<NotificationEntity> findByUser_UserIdAndIsReadFalse(Long userId);
   // List<NotificationEntity> findByNotificationId(Long notificationId);

   // Collection<Object> findByUser_UserIdAndIsReadFalse(Long userId);
}