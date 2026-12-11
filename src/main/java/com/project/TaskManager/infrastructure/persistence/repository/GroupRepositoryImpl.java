package com.project.TaskManager.infrastructure.persistence.repository;

//import com.project.TaskManager.application.domain.model.Group; yanlış yol hatası veriyordu bir asağıda düzeltıldı

import com.project.TaskManager.domain.model.Group;

import com.project.TaskManager.domain.repository.GroupRepository;
import com.project.TaskManager.infrastructure.mapper.GroupMapper;
import com.project.TaskManager.infrastructure.persistence.entity.GroupEntity;
import com.project.TaskManager.infrastructure.persistence.repository.jpa.GroupJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;



@Component
@RequiredArgsConstructor
public class GroupRepositoryImpl implements GroupRepository {

    private final GroupJpaRepository jpaRepository;
    private final GroupMapper groupMapper;
    //private final Group

    @Override
    public Group save(Group group) {
        GroupEntity entity = groupMapper.toEntity(group);
        GroupEntity savedEntity = jpaRepository.save(entity);
        return groupMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Group> findById(Long groupId) {
        return jpaRepository.findByGroupIdAndIsActiveTrue(groupId)
                .map(groupMapper::toDomain);
    }

    @Override
    public Optional<Group> findByName(String name) {
        return jpaRepository.findByGroupNameAndIsActiveTrue(name)
                .map(groupMapper::toDomain);
    }

    @Override
    public List<Group> findAllActive() {
        return jpaRepository.findByIsActiveTrueOrderByCreatedAtDesc().stream()
                .map(groupMapper::toDomain)
                .toList();
    }
}