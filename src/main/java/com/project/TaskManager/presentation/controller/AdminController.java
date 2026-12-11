package com.project.TaskManager.presentation.controller;

import com.project.TaskManager.application.dto.response.UserResponse;
import com.project.TaskManager.application.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final UserService userService;

    @GetMapping("/requests") // BEKLEYENLERİ GETİR
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN')") // ROLLERİNDE BİRİ YETERLİ
    public ResponseEntity<List<UserResponse>> getPendingRequests() {
        return ResponseEntity.ok(userService.getPendingAdminRequests());
    }

    @PostMapping("/requests/{userId}/process") // ONAYLA || REDDET
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN')")
    public ResponseEntity<String> processRequest(
            @PathVariable Long userId,
            @RequestParam boolean isApproved,
            @RequestParam(required = false) Integer durationDays,
            @RequestParam(required = false) Long groupId,
            @RequestParam Long currentUserId) { // currentUserId normalde JWT'den alınır, test için @RequestParam bıraktık.

        userService.processAdminRequest(currentUserId, userId, isApproved, durationDays, groupId);

        String mesaj = isApproved ? "Onaylandı, belirtilen süre ve grup yetkisiyle ADMIN yapıldı." : "İstek reddedildi/Kullanıcı USER yapıldı.";
        return ResponseEntity.ok(mesaj);
    }

    // Adminlerin kendi grubundaki bir kişiyi cezalandırması için endpoint
    @PostMapping("/punish/{userId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN')")
    public ResponseEntity<String> punishUser(@RequestParam Long adminId, @PathVariable Long userId) {
        userService.punishGroupUser(adminId, userId);
        return ResponseEntity.ok("Kullanıcı başarıyla cezalandırıldı ve hesabı askıya alındı.");
    }
}




/*
package com.project.taskmanager.presentation.controller;


import com.project.taskmanager.application.dto.response.UserResponse;
import com.project.taskmanager.application.service.UserService;
import com.project.taskmanager.domain.model.User;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@Tag(name = "Admin Onay API", description = "Sadece ADMIN rolündeki kullanıcıların istekleri onaylayabileceği alan")
public class AdminController {

    private final UserService userService;

    @GetMapping("/requests")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @Operation(summary = "Adminlik onay bekleyenleri listele")
    public ResponseEntity<List<UserResponse>> getPendingRequests() {
        return ResponseEntity.ok(userService.getPendingAdminRequests());
    }

    @PostMapping("/requests/{userId}/process")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @Operation(summary = "Adminlik isteğini onayla veya reddet")
    public ResponseEntity<String> processRequest(
            @PathVariable Long userId,
            @RequestParam boolean isApproved) {

        userService.processAdminRequest(userId, isApproved);

        String mesaj = isApproved ? "onaylandı ve ADMIN yapıldı." : "reddedildi, USER olarak kaldı.";
        return ResponseEntity.ok("Kullanıcının adminlik isteği " + mesaj);
    }
}

 */