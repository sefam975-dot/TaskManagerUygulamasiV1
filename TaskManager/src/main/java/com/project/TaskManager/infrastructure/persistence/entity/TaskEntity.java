package com.project.TaskManager.infrastructure.persistence.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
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
@Table(name = "tasks", indexes = {
        @Index(name = "idx_tasks_created_by", columnList = "created_by"),
        @Index(name = "idx_tasks_high_priority", columnList = "priority")
})
@Getter
@Setter
@NoArgsConstructor
public class TaskEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "task_id")
    private Long taskId;

    @Column(name = "title", nullable = false, length = 200)
    private String title;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "priority", nullable = false, length = 20)
    private String priority;

    @Column(name = "assignment_rule", nullable = false, length = 50)
    private String assignmentRule;

    @Column(name = "due_date")
    private OffsetDateTime dueDate;

    @Column(name = "status", length = 20)
    private String status = "TODO";

    //  !!!! BURAYA DİKKAT
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(
            name = "created_by",           // Sizin tablonuzda oluşacak kolon adı
            referencedColumnName = "user_id", // UserEntity tablosundaki hedef kolon adı
            nullable = false               // Boş geçilemez
    )
    @JsonProperty("createdBy") // Frontend'e giderken JSON'da bu isimle görünür
    private UserEntity user;


    @Column(name = "is_active")
    private Boolean isActive = true;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private OffsetDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private OffsetDateTime updatedAt;

    @Version
    @Column(name = "version")
    private Long version;

    @OneToMany(mappedBy = "task", fetch = FetchType.LAZY)
    private List<TaskAssignmentEntity> taskAssignments = new ArrayList<>();



    @PrePersist
    protected void onCreate() {
        this.createdAt = OffsetDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = OffsetDateTime.now();
    }

}
/*import jakarta.persistence.*;
        import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;*/

