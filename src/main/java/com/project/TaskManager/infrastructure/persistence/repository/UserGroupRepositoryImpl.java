//package com.project.TaskManager.infrastructure.persistence.repository;
 /*
import com.project.TaskManager.domain.model.UserGroup;
import com.project.TaskManager.domain.repository.UserGroupRepository;
import com.project.TaskManager.infrastructure.mapper.UserGroupMapper;
import com.project.TaskManager.infrastructure.persistence.entity.UserGroupEntity;
import com.project.TaskManager.infrastructure.persistence.entity.UserGroupId;
import com.project.TaskManager.infrastructure.persistence.repository.jpa.UserGroupJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class UserGroupRepositoryImpl implements UserGroupRepository {

    private final UserGroupJpaRepository jpaRepository;
    private final UserGroupMapper userGroupMapper;

    @Override
    public UserGroup save(UserGroup userGroup) {
        UserGroupEntity entity = userGroupMapper.toEntity(userGroup);
        UserGroupEntity savedEntity = jpaRepository.save(entity);
        return userGroupMapper.toDomain(savedEntity);
    }

    @Override
    public List<UserGroup> findActiveByUserId(Long userId) {
        return jpaRepository.findByUserGroup_UserIdAndIsActiveTrue(userId).stream()
                .map(userGroupMapper::toDomain)
                .toList();
    }

    @Override
    public List<UserGroup> findActiveByGroupId(Long groupId) {
        return jpaRepository.findByUserGroup_GroupIdAndIsActiveTrue(groupId).stream()
                .map(userGroupMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<UserGroup> findActiveByUserIdAndGroupId(Long userId, Long groupId) {
        return jpaRepository.findByUserGroup_UserIdAndUserGroup_GroupIdAndIsActiveTrue(userId, groupId)
                .map(userGroupMapper::toDomain);
    }

    @Override
    public boolean existsActiveByGroupIdAndUserId(Long groupId, Long userId) {
        return jpaRepository.existsByGroup_GroupIdAndUser_UserIdAndIsActiveTrue(groupId, userId);
    }

    @Override
    public Optional<UserGroup> findByUserIdAndGroupIdAndIsActiveTrue(Long userId, Long groupId) {
        return Optional.empty();
    }

    @Override
    public Optional<UserGroup> findById(Long userId, Long groupId) {
        UserGroupId id = new UserGroupId();
        id.setUserId(userId);
        id.setGroupId(groupId);
        return jpaRepository.findByUserGroup_GroupIdAndIsActiveTrue(id) //
                .map(userGroupMapper::toDomain);
    }
}

  */
package com.project.TaskManager.infrastructure.persistence.repository;

import com.project.TaskManager.domain.model.UserGroup;
import com.project.TaskManager.domain.repository.UserGroupRepository;
import com.project.TaskManager.infrastructure.mapper.UserGroupMapper;
import com.project.TaskManager.infrastructure.persistence.entity.GroupEntity;
import com.project.TaskManager.infrastructure.persistence.entity.UserEntity;
import com.project.TaskManager.infrastructure.persistence.entity.UserGroupEntity;
import com.project.TaskManager.infrastructure.persistence.entity.UserGroupId;
import com.project.TaskManager.infrastructure.persistence.repository.jpa.UserGroupJpaRepository;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class UserGroupRepositoryImpl implements UserGroupRepository {

    private final UserGroupJpaRepository jpaRepository;
    private final UserGroupMapper userGroupMapper;
    private final EntityManager entityManager;

    @Override
    @Transactional
    public UserGroup save(UserGroup userGroup) {
        UserGroupEntity entity = userGroupMapper.toEntity(userGroup);
        if (userGroup.getUserId() != null) {
            entity.setUser(entityManager.getReference(UserEntity.class, userGroup.getUserId()));
        }
        if (userGroup.getGroupId() != null) {
            entity.setGroup(entityManager.getReference(GroupEntity.class, userGroup.getGroupId()));
        }
        UserGroupEntity savedEntity = jpaRepository.save(entity);
        return userGroupMapper.toDomain(savedEntity);
    }

    @Override
    public List<UserGroup> findActiveByUserId(Long userId) {
        return jpaRepository.findByUserGroupId_UserIdAndIsActiveTrue(userId).stream()
                .map(userGroupMapper::toDomain)
                .toList();
    }

    @Override
    public List<UserGroup> findActiveByGroupId(Long groupId) {
        return jpaRepository.findByUserGroupId_GroupIdAndIsActiveTrue(groupId).stream()
                .map(userGroupMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<UserGroup> findActiveByUserIdAndGroupId(Long userId, Long groupId) {
        return jpaRepository.findByUserGroupId_UserIdAndUserGroupId_GroupIdAndIsActiveTrue(userId, groupId)
                .map(userGroupMapper::toDomain);
    }

    @Override
    public boolean existsActiveByGroupIdAndUserId(Long groupId, Long userId) {
        return jpaRepository.existsByUserGroupId_GroupIdAndUserGroupId_UserIdAndIsActiveTrue(groupId, userId);
    }

    @Override
    public Optional<UserGroup> findByUserIdAndGroupIdAndIsActiveTrue(Long userId, Long groupId) {
        return jpaRepository.findByUserGroupId_UserIdAndUserGroupId_GroupIdAndIsActiveTrue(userId, groupId)
                .map(userGroupMapper::toDomain);
    }

    @Override
    public Optional<UserGroup> findById(Long userId, Long groupId) {
        UserGroupId id = new UserGroupId();
        id.setUserId(userId);
        id.setGroupId(groupId);
        return jpaRepository.findByUserGroupIdAndIsActiveTrue(id)
                .map(userGroupMapper::toDomain);
    }
}