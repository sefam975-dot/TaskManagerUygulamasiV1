package com.project.TaskManager.infrastructure.persistence.entity;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import org.hibernate.annotations.CreationTimestamp;

import java.time.OffsetDateTime;

@Entity
@Table(name = "user_groups", indexes = {
        @Index(name = "idx_user_groups_user_id", columnList = "user_id"),
        @Index(name = "idx_user_groups_group_id", columnList = "group_id")
})
@Getter
@Setter
@NoArgsConstructor
public class UserGroupEntity {

    /*
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_group_id") // Veya sadece "id"
    private Long UserGroupId;

     */

    @EmbeddedId
    private UserGroupId  userGroupId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("userId") /* !!!Bileşik anahtar (@EmbeddedId) kullanırken,
    entity içindeki ilişki alanlarının (user ve group) @MapsId ile
    eşleştirilmesi zorunludur.
    */
    @JoinColumn(name = "user_id", referencedColumnName = "user_id",nullable = false)
    private UserEntity user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("groupId")
    @JoinColumn(name = "group_id", referencedColumnName = "group_id" , nullable = false)
    private GroupEntity group;

    // buradaki n-m ilşkisi buraya INDEX EKLEMEYI UNUTMA

    @Column(name = "is_active")
    private Boolean isActive = true;

    @CreationTimestamp
    @Column(name = "joined_at", updatable = false)
    private OffsetDateTime joinedAt;

    @Column(name = "left_at")
    private OffsetDateTime leftAt;
}

