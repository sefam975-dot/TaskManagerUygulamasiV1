package com.project.TaskManager.infrastructure.persistence.entity;

import com.project.TaskManager.domain.enums.Role;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Long userId;

    @Column(name = "username", nullable = false, unique = true, length = 100)
    private String username;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @Column(name = "email", nullable = false, unique = true, length = 255)
    private String email;


    @Column(name = "password", nullable = false, length = 255)
    private String password;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private OffsetDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private OffsetDateTime updatedAt;

    @Column(nullable = false)
    private Boolean adminApprovalPending;

    @Column(nullable = true)
    private LocalDateTime adminRoleExpiresAt;

    @Column(name = "assigned_group_id", nullable = true)
    private Long assignedGroupId;


   /* @Column(name = "assigned_group_id", nullable = true)
    private Long assignedGroupId;

    */

   /* @OneToMany(mappedBy="group", cascade=CascadeType.ALL,orphanRemoval=true)
    private List<GroupEntity> group= new ArrayList<>();



    */
   @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
   private List<UserGroupEntity> userGroups = new ArrayList<>();

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY) ///!!!!!!!!!!!
    private List<TaskAssignmentEntity> taskAssignments = new ArrayList<>();


}