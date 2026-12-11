package com.project.TaskManager.application.service;

import com.project.TaskManager.application.dto.request.GroupCreateRequest;
import com.project.TaskManager.application.dto.request.UserGroupAddRequest;
import com.project.TaskManager.application.dto.response.GroupResponse;

import java.util.List;

public interface GroupService {
    GroupResponse createGroup(GroupCreateRequest request, Long adminId);
    GroupResponse getGroupById(Long groupId); //
    List<GroupResponse> getGroupsByUserId(Long userId);
    List<GroupResponse> getAllActiveGroups();
    void addUserToGroup(UserGroupAddRequest request);
    void removeUserFromGroup(Long userId, Long groupId);
    void deleteGroup(Long groupId);
}