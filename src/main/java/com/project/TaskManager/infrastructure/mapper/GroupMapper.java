package com.project.TaskManager.infrastructure.mapper;

import com.project.TaskManager.application.dto.response.GroupResponse;
import com.project.TaskManager.domain.model.Group;
import com.project.TaskManager.infrastructure.persistence.entity.GroupEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface GroupMapper {

   // GroupEntity toEntity(Group domain);
   @Mapping(target = "groupName", source = "name")
   @Mapping(target = "user", ignore = true)          // createdBy Long → UserEntity dönüşümü service'te yapılmalı
   @Mapping(target = "description", ignore = true)
   @Mapping(target = "taskAssignments", ignore = true)
   @Mapping(target = "userGroups", ignore = true)
   GroupEntity toEntity(Group domain);

    //Group toDomain(GroupEntity entity);

    /*
    @Mapping(target = "groupId", source = "groupId") // !!! dikkatli ayarla
    @Mapping(target = "name", source = "name")
    @Mapping(target = "createdBy", source = "createdBy")
    @Mapping(target = "isActive", source = "isActive")
    @Mapping(target = "createdAt", source = "createdAt")
    @Mapping(target = "updatedAt", source = "updatedAt")
    GroupResponse toResponse(Group domain);

     */
    @Mapping(target = "name", source = "groupName")
    @Mapping(target = "createdBy", source = "user.userId")
    Group toDomain(GroupEntity entity);

    @Mapping(target = "name", source = "name")
    GroupResponse toResponse(Group domain);
}