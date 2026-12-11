package com.project.TaskManager.infrastructure.mapper;

import com.project.TaskManager.application.dto.response.UserResponse;
import com.project.TaskManager.domain.model.User;
import com.project.TaskManager.infrastructure.persistence.entity.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = "spring")
//@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)

public interface UserMapper {

   // @Mapping(target = "email", ignore = true)              // domain'de yok
    @Mapping(target = "userGroups", ignore = true)
    @Mapping(target = "taskAssignments", ignore = true)
    UserEntity toEntity(User domain);

    User toDomain(UserEntity entity);


/*
   @Mapping(target = "adminApprovalPending", source = "adminApprovalPending")
   @Mapping(target = "userId", source = "userId")
   @Mapping(target = "username", source = "username")
   @Mapping(target = "role", source = "role")
   @Mapping(target = "isActive", source = "isActive")
   @Mapping(target = "createdAt", source = "createdAt")
   @Mapping(target = "updatedAt", source = "updatedAt")
   UserEntity toEntity(User domain);

    @Mapping(target = "adminApprovalPending", source = "adminApprovalPending")
    @Mapping(target = "userId", source = "userId")
    @Mapping(target = "username", source = "username")
    @Mapping(target = "role", source = "role")
    @Mapping(target = "isActive", source = "isActive")
    @Mapping(target = "createdAt", source = "createdAt")
    @Mapping(target = "updatedAt", source = "updatedAt")
    User toDomain(UserEntity entity);


 */

   /* @Mapping(target = "userId", source = "userId")
    @Mapping(target = "username", source = "username")
    @Mapping(target = "role", source = "role")
    @Mapping(target = "isActive", source = "isActive")
    @Mapping(target = "createdAt", source = "createdAt")
    @Mapping(target = "updatedAt", source = "updatedAt")

    */

        @Mapping(target = "adminApprovalPending", source = "adminApprovalPending")
        UserResponse toResponse(User domain);


}