package com.project.TaskManager.application.service;

import com.project.TaskManager.application.dto.request.TaskAssignRequest;
import com.project.TaskManager.application.dto.request.TaskCreateRequest;
import com.project.TaskManager.application.dto.request.TaskStateUpdateRequest;
import com.project.TaskManager.application.dto.response.TaskAssignmentResponse;
import com.project.TaskManager.application.dto.response.TaskResponse;

import java.util.List;

public interface TaskService {
    TaskResponse createTask(TaskCreateRequest request);
    TaskAssignmentResponse assignTask(TaskAssignRequest request);
 //   TaskAssignmentResponse updateTaskState(TaskStateUpdateRequest request);
    TaskResponse getTaskById(Long taskId);
    List<TaskResponse> getAllActiveTasks();
    void deleteTask(Long taskId);
}
//