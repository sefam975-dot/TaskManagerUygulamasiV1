package com.project.TaskManager.infrastructure.persistence.entity;

import com.project.TaskManager.domain.enums.TaskState;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.OffsetDateTime;

@Entity
@Table(name = "task_assignments", indexes = {
        @Index(name = "idx_task_assignments_task_id", columnList = "task_id"),
        @Index(name = "idx_task_assignments_user_id", columnList = "user_id"),
        @Index(name = "idx_task_assignments_group_id", columnList = "group_id")
})
@Getter
@Setter
@NoArgsConstructor
public class TaskAssignmentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "assignment_id")
    private Long assignmentId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "task_id", nullable = false)
    private TaskEntity task;

    @ManyToOne(fetch = FetchType.LAZY) // nullable true olabiliri
    @JoinColumn(name = "user_id", nullable = true)
    private UserEntity user;

    @ManyToOne(fetch = FetchType.LAZY)  // nullable true olabilri gruba ya da kullanıcı ya atanabilir
    @JoinColumn(name = "group_id",nullable = true)
    private GroupEntity group;

    @Column(name = "task_state", length = 20)
    private String taskState = "TODO";

    @Column(name = "penalty_applied")
    private Boolean penaltyApplied = false;

    @Column(name = "completed_at")
    private OffsetDateTime completedAt;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private OffsetDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private OffsetDateTime updatedAt;

    @Version
    @Column(name = "version")
    private Long version;

    @PrePersist
    protected void onCreate() {
        this.createdAt = OffsetDateTime.now();
        this.updatedAt = OffsetDateTime.now();
        if (this.penaltyApplied == null) {
            this.penaltyApplied = false;
        }
        if (this.taskState == null) {
            this.taskState = String.valueOf(TaskState.IN_PROGRESS);
        }
    }



    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = OffsetDateTime.now();
    }
}