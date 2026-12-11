package com.project.TaskManager.domain.repository;

import com.project.TaskManager.domain.model.UserGroup;
import java.util.List;
import java.util.Optional;

public interface UserGroupRepository {
    UserGroup save(UserGroup userGroup);

    Optional<UserGroup> findById(Long userId, Long groupId);

    List<UserGroup> findActiveByUserId(Long userId);

    List<UserGroup> findActiveByGroupId(Long groupId);

    Optional<UserGroup> findActiveByUserIdAndGroupId(Long userId, Long groupId);

    boolean existsActiveByGroupIdAndUserId(Long groupId, Long userId);
    Optional<UserGroup> findByUserIdAndGroupIdAndIsActiveTrue(Long userId, Long groupId);

}


/*
public interface UserGroupRepository {
    UserGroup save(UserGroup userGroup);
    Optional<UserGroup> findById(Long userId, Long groupId); // veya UserGroupId  !!!!!!
    List<UserGroup> findByUser_UserIdAndIsActiveTrue(Long userId);
    List<UserGroup> findByGroup_GroupIdAndIsActiveTrue(Long groupId);
    Optional<UserGroup> findByUser_UserIdAndGroup_GroupIdAndIsActiveTrue(Long userId, Long groupId);
    boolean existsByGroup_GroupIdAndUser_UserIdAndIsActiveTrue(Long groupId, Long userId);


}

 */