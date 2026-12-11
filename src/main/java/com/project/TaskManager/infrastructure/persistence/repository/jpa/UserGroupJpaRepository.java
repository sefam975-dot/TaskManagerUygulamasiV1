package com.project.TaskManager.infrastructure.persistence.repository.jpa;

import com.project.TaskManager.infrastructure.persistence.entity.UserGroupEntity;
import com.project.TaskManager.infrastructure.persistence.entity.UserGroupId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserGroupJpaRepository extends JpaRepository<UserGroupEntity, UserGroupId> {

    Optional<UserGroupEntity> findByUserGroupIdAndIsActiveTrue(UserGroupId userGroupId);

    List<UserGroupEntity> findByUserGroupId_UserIdAndIsActiveTrue(Long userId);

    List<UserGroupEntity> findByUserGroupId_GroupIdAndIsActiveTrue(Long groupId);

    Optional<UserGroupEntity> findByUserGroupId_UserIdAndUserGroupId_GroupIdAndIsActiveTrue(Long userId, Long groupId);

    boolean existsByUserGroupId_GroupIdAndUserGroupId_UserIdAndIsActiveTrue(Long groupId, Long userId);
}


/*
package com.project.TaskManager.infrastructure.persistence.repository.jpa;

import com.project.TaskManager.infrastructure.persistence.entity.UserGroupEntity;
import com.project.TaskManager.infrastructure.persistence.entity.UserGroupId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserGroupJpaRepository extends JpaRepository<UserGroupEntity, Long> {
    //Optional<UserGroupEntity> findByIdAndIsActiveTrue(Long id);

    Optional<UserGroupEntity> findByUserGroup_GroupIdAndIsActiveTrue(UserGroupId userGroupId);;///

    // Spring Data JPA nested property sorgulama standardı (id.userId)

    List<UserGroupEntity> findByUserGroup_UserIdAndIsActiveTrue(Long userId);
    List<UserGroupEntity> findByUserGroup_GroupIdAndIsActiveTrue(Long groupId);
    Optional<UserGroupEntity> findByUserGroup_UserIdAndUserGroup_GroupIdAndIsActiveTrue(Long userId, Long groupId);

    boolean existsByGroup_GroupIdAndUser_UserIdAndIsActiveTrue(Long groupId, Long userId);

}
*/