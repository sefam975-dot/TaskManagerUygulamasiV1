package com.project.TaskManager.infrastructure.persistence.repository.jpa;

import com.project.TaskManager.infrastructure.persistence.entity.GroupEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface GroupJpaRepository extends JpaRepository<GroupEntity, Long> {
    Optional<GroupEntity> findByGroupIdAndIsActiveTrue(Long groupId);
    //Optional<GroupEntity> findByNameAndIsActiveTrue(String name);
    Optional<GroupEntity> findByGroupNameAndIsActiveTrue(String groupName);
    List<GroupEntity> findByIsActiveTrueOrderByCreatedAtDesc();
}