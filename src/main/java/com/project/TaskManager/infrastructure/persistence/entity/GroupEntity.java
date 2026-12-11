package com.project.TaskManager.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "groups")
@Getter
@Setter
@NoArgsConstructor
public class GroupEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "group_id")
    private Long groupId;  // Primary Key

    @Column(name = "group_name", nullable = false, unique = true, length = 100)
    private String groupName;

    @Column(name = "description", length = 500)
    private String description;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    ////////
    ///
    ///
   /* @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name=user_id , nullable=false)
    @Column(name="created_by" , nullable=false, unique=true, optional=false)
    private UserEntity user; */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by", referencedColumnName = "user_id", nullable = false)
    private UserEntity user;  // Foreign Key kim tarafından oluşturuldu

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private OffsetDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private OffsetDateTime updatedAt;

    @OneToMany(mappedBy = "group", fetch = FetchType.LAZY)
    private List<TaskAssignmentEntity> taskAssignments = new ArrayList<>();



    @OneToMany(mappedBy = "group", fetch = FetchType.LAZY)
    private List<UserGroupEntity> userGroups = new ArrayList<>();
}