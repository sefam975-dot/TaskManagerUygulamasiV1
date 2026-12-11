package com.project.TaskManager.presentation.controller;

import com.project.TaskManager.application.dto.request.UserCreateRequest;
import com.project.TaskManager.application.dto.request.UserRoleStateRequest;
import com.project.TaskManager.application.dto.request.UserRoleUpdateRequest;
import com.project.TaskManager.application.dto.response.UserResponse;
import com.project.TaskManager.application.service.UserService;
import com.project.TaskManager.infrastructure.persistence.entity.UserEntity;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/create")
    @PreAuthorize("hasRole('SUPER_ADMIN')") // ADMIN EKLEYEBİLİR!!!?????? sadece Super Admşin kullanıcı olusturabilir
    public ResponseEntity<UserResponse> createUser(@Valid @RequestBody UserCreateRequest request) {
        UserResponse response = userService.createUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long userId) {
        UserResponse response = userService.getUserById(userId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/getallusers")
    @PreAuthorize("hasAnyRole('ADMIN','SUPER_ADMIN')")
    public ResponseEntity<List<UserResponse>> getAllActiveUsers() {
        List<UserResponse> response = userService.getAllActiveUsers();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/username/{username}")
    public ResponseEntity<UserResponse> getUserByUsername(@PathVariable String username) {
        UserResponse response = userService.getUserByUsername(username);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{userId}")
    @PreAuthorize("hasRole('SUPER_ADMIN')") // anyAuthority olmaz sadece super admin silebilr kullanıcıyı super adminlik sartı
    public ResponseEntity<Void> deleteUser(@PathVariable Long userId) {
        userService.deleteUser(userId);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{userId}/role")
    @PreAuthorize("hasRole('SUPER_ADMIN')")  // kullanıcı rolünü sadece super admin değiştirebilir
    public ResponseEntity<UserResponse> updateUserRole(
            @PathVariable Long userId,
            @RequestBody UserRoleUpdateRequest request) {
        UserResponse response = userService.updateUserRole(userId, request);
        return ResponseEntity.ok(response);
    }

//  BURALARI TEKRARDAN ASAGIYI GÖZDEN GEÇİR !!!!!!!!!!!!!!!!!!!!!!!!!

    @PatchMapping("/{userId}/wantadmin/role")
    @PreAuthorize("hasRole('USER')") //sadece userlar istekte bulunabilir.
    public ResponseEntity<UserResponse> requestAdminRole(
            @PathVariable Long userId,
            @RequestBody UserRoleUpdateRequest request){
        UserResponse response = userService.requestAdminRole(userId); // istekte  dönmesi hemen gerekli ddeği onaylanması beklenecek !!!!!!!
        return ResponseEntity.ok(response);
    }



    @PatchMapping("/{userId}")
    @PreAuthorize("hasAnyRole('USER')")
    public ResponseEntity<UserResponse> processAdminRequest(
            @PathVariable Long userId,
            @RequestBody UserRoleStateRequest request) {
        UserResponse response = userService.processAdminRequest(userId, request.getIsApproved());
        return ResponseEntity.ok(response);
    }
    //void processAdminRequest(Long userId, boolean isApproved); // controller çagırır

}