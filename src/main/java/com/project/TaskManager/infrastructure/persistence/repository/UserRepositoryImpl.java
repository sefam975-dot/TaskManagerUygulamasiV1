package com.project.TaskManager.infrastructure.persistence.repository;

import com.project.TaskManager.domain.enums.Role;
import com.project.TaskManager.domain.model.User;
import com.project.TaskManager.domain.repository.UserRepository;

import com.project.TaskManager.infrastructure.mapper.UserMapper;
import com.project.TaskManager.infrastructure.persistence.entity.UserEntity;
import com.project.TaskManager.infrastructure.persistence.repository.jpa.UserJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static java.util.stream.Collectors.toList;

//@Component
@Repository
@RequiredArgsConstructor
public class UserRepositoryImpl implements UserRepository {

    private final UserJpaRepository userJpaRepository;
    private final UserMapper userMapper;

   /* private final UserGroupJpaRepository userGroupJpaRepository;
    private final UserGroupMapper userGroupMapper;

    */

    @Override
    public User save(User user) {
        UserEntity entity = userMapper.toEntity(user);
        UserEntity savedEntity = userJpaRepository.save(entity);
        return userMapper.toDomain(savedEntity);


    }

    @Override
    public Optional<User> findById(Long userId) {
        return userJpaRepository.findById(userId)
                .map(userMapper::toDomain);
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return userJpaRepository.findByUsername(username)
                .map(userMapper::toDomain);
    }

    @Override
    public List<User> findByAdminApprovalPending() {
        return userJpaRepository.findByAdminApprovalPendingTrue()
                .stream()
                .map(userMapper::toDomain) // Veritabanı modelini, Domain modeline çeviriyoruz  kıasca DB to Domain model
                .toList();
    }

    @Override
    public List<User> findByAdminApprovalPendingTrue() {
        return userJpaRepository.findByAdminApprovalPendingTrue()
                .stream()
                .map(userMapper::toDomain)
                .toList();
    }

    @Override
    public List<User> findByRoleAdminRoleExpiresAtBefore(Role role, LocalDateTime now) {
        return userJpaRepository.findByRoleAndAdminRoleExpiresAtBefore(role,now)
                .stream()
                .map(userMapper::toDomain)
                .toList();
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return userJpaRepository.findByEmail(email)
                .map(userMapper::toDomain);// Veritabanı modelini, Domain modeline çeviriyoruz  kıasca DB to Domain model


    }

    @Override
    public List<User> findAllActive() {
        return List.of();
    }


/*
    @Override
    public Optional<UserGroup> findByUserIdAndGroupIdAndIsActiveTrue(Long userId, Long groupId) {
        return userGroupJpaRepository.findByUserIdAndGroupIdAndIsActiveTrue(userId, groupId)
                .map(userGroupMapper::toDomain);
    }



 */
/*
    @Override
    public boolean existsByGroupIdAndUserIdAndIsActiveTrue(Long groupId, Long userId) {
        return userGroupJpaRepository.existsByGroupIdAndUserIdAndIsActiveTrue(groupId, userId);
    }


BUNLAR UserGroupRepository ve UserGroupRepositoryImpl de var gereksiz

 */




}