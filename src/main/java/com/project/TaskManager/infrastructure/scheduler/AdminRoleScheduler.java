package com.project.TaskManager.infrastructure.scheduler;

import com.project.TaskManager.infrastructure.persistence.repository.jpa.UserJpaRepository;
import com.project.TaskManager.infrastructure.persistence.entity.UserEntity;
import com.project.TaskManager.domain.enums.Role;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class AdminRoleScheduler {

    private final UserJpaRepository userJpaRepository;

//    @Scheduled(cron = "0 0 * * * *") // Her saat başı tetiklenir
@Scheduled(fixedDelay = 432_000_000L)
    @Transactional
    public void checkExpiredAdmins() {
        List<UserEntity> users = userJpaRepository.findAll();

        for(UserEntity user : users) {
            // Sınıf ismi (UserEntity) yerine nesne ismi (user) kullanılarak hata düzeltildi
            if(user.getAdminRoleExpiresAt() != null && user.getAdminRoleExpiresAt().isBefore(LocalDateTime.now())) {

                user.setRole(Role.ROLE_USER); // Rütbesi düşürüldü zamanı gelince düşürülür
                user.setAdminRoleExpiresAt(null); // Süresi sıfırlandı
                user.setAssignedGroupId(null); // Atandığı gruptan yetkisi alındı

                userJpaRepository.save(user);
                System.out.println("[SÜRE DOLDU] Adminliği sonlandırılan kullanıcı: " + user.getUsername());
            }
        }
    }
}






/*
package com.project.taskmanager.infrastructure.scheduler;

import com.project.taskmanager.infrastructure.persistence.repository.UserJpaRepository;
import com.project.taskmanager.infrastructure.persistence.entity.UserEntity;
import com.project.taskmanager.domain.enums.Role;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class AdminRoleScheduler {

    private final UserJpaRepository userJpaRepository;

    @Scheduled(cron = "0 0 * * * *")
    public void checkExpiredAdmins() {

        List<UserEntity> users =
                userJpaRepository.findAll();

        for(UserEntity user : users) {

            if(UserEntity.getAdminRoleExpiresAt() != null &&
                    UserEntity.getAdminRoleExpiresAt()
                            .isBefore(LocalDateTime.now())) {

                UserEntity.setRole(Role.ROLE_USER);

                UserEntity.setAdminRoleExpiresAt(null);

                userJpaRepository.save(user);
            }
        }
    }

}

 */