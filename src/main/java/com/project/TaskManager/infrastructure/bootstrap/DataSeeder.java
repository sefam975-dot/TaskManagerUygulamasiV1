package com.project.TaskManager.infrastructure.bootstrap;


import com.project.TaskManager.domain.enums.Role;
import com.project.TaskManager.domain.model.User;
import com.project.TaskManager.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import java.time.OffsetDateTime;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.findByUsername("SuperAdmin").isEmpty()) {
            User admin = User.builder()
                    .username("SuperAdmin")
                    .email("admin@example.com")
                    .password(passwordEncoder.encode("123"))
                    .role(Role.ROLE_SUPER_ADMIN) // Sistem kurucusu doğrudan SUPER_ADMIN
                    .adminApprovalPending(false)
                    .isActive(true)
                    .createdAt(OffsetDateTime.now())
                    .updatedAt(OffsetDateTime.now())
                    .build();
            userRepository.save(admin);
            System.out.println("==== Sistem Süper Admini Başarıyla Oluşturuldu! [Kullanıcı: SuperAdmin, Şifre: 123] ====");
        }
    }
}

// Bunun yapılma sebebi admin yoksa kimse admin olamazsa sitemin çökmesini engellemek





/*
package com.project.taskmanager.infrastructure.bootstrap;

import com.project.taskmanager.domain.enums.Role;
import com.project.taskmanager.domain.model.User;
import com.project.taskmanager.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.findByUsername("SuperAdmin").isEmpty()) {
            User admin = User.builder()
                    .username("SuperAdmin")
                    .password(passwordEncoder.encode("123"))
                    .role(Role.ROLE_SUPER_ADMIN) // Sistem kurucusu direkt ADMIN
                    .adminApprovalPending(false) // Onay beklemiyor
                    .isActive(true)   // 25.05.2026
                    .createdAt(OffsetDateTime.now())
                    .updatedAt(OffsetDateTime.now())
                    .build();
            userRepository.save(admin);
            System.out.println("==== Sistem Süper Admini Başarıyla Oluşturuldu! [Kullanıcı: SuperAdmin, Şifre: 123] ====");
        }

        if(targetUser.getRole() == Role.ROLE_SUPER_ADMIN){

            throw new AccessDeniedException(
                    "Super Admin değiştirilemez.");
        }



    }
}

 */