package com.project.TaskManager.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.OffsetDateTime;

@Entity
@Table(name = "task_state_history", indexes = {
        @Index(name = "idx_task_state_history_assignment_id", columnList = "task_assignment_id")
})
@Getter
@Setter
@NoArgsConstructor
public class TaskStateHistoryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "task_state_history_id")
    private Long taskStateHistoryId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "task_assignment_id")
    private TaskAssignmentEntity taskAssignment;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private UserEntity user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="group_id",referencedColumnName = "group_id")
    private GroupEntity group;

    @Column(name = "previous_state", length = 20)
    private String previousState;

    @Column(name = "new_state", nullable = false, length = 20)
    private String newState;

    @Column(name = "changed_by")
    private Long changedBy;

    @Column(name = "changed_at")
    private OffsetDateTime changedAt;

    @PrePersist
    protected void onCreate() {
        this.changedAt = OffsetDateTime.now();
    }
}