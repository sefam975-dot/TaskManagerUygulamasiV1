package com.project.TaskManager.infrastructure.mapper;

import com.project.TaskManager.domain.model.UserGroup;
import com.project.TaskManager.infrastructure.persistence.entity.UserGroupEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
//import org.springframework.web.bind.annotation.Mapping;
import org.mapstruct.Mapping;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserGroupMapper {

    /*@Mapping(target = "id.userId", source = "userId")
    @Mapping(target = "id.groupId", source = "groupId")
    @Mapping(target = "user", ignore = true) // Servis katmanında entity yüklenerek atanabilir
    @Mapping(target = "group", ignore = true)*/
   // UserGroupEntity toEntity(UserGroup domain);

   /* @Mapping(target = "userId", source = "id.userId")
    @Mapping(target = "groupId", source = "id.groupId")*/
   // UserGroup toDomain(UserGroupEntity entity);
   @Mapping(target = "userGroupId.userId", source = "userId")
   @Mapping(target = "userGroupId.groupId", source = "groupId")
   @Mapping(target = "user", ignore = true)
   @Mapping(target = "group", ignore = true)
   UserGroupEntity toEntity(UserGroup domain);

    @Mapping(target = "userId", source = "userGroupId.userId")
    @Mapping(target = "groupId", source = "userGroupId.groupId")
    @Mapping(target = "userGroupId", ignore = true) // domain'de Long, entity'de UserGroupId
    UserGroup toDomain(UserGroupEntity entity);
}
