package com.project.TaskManager.domain.repository;

import com.project.TaskManager.domain.model.Group;
import java.util.List;
import java.util.Optional;

public interface GroupRepository {
    Group save(Group group);
    Optional<Group> findById(Long groupId);
    Optional<Group> findByName(String groupName);
    List<Group> findAllActive();
}


/*
public interface GroupRepository {
    Group save(Group group);
    Optional<Group> findById(Long groupId); //
    Optional<Group> findByName(String groupName);
    List<Group> findAllActive();
}

 */