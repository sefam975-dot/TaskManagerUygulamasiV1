package com.project.TaskManager.presentation.controller;

import com.project.TaskManager.application.dto.request.TaskAssignRequest;
import com.project.TaskManager.application.dto.request.TaskStateUpdateRequest;
import com.project.TaskManager.application.dto.response.TaskAssignmentResponse;
import com.project.TaskManager.application.service.TaskAssignmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/task-assignments")
@RequiredArgsConstructor
public class TaskAssignmentController {

    private final TaskAssignmentService taskAssignmentService;

    @PostMapping("/assign")
    @PreAuthorize("hasAnyRole('ADMIN','SUPER_ADMIN')")
    public ResponseEntity<TaskAssignmentResponse> assignTask(@RequestBody TaskAssignRequest request) {
        TaskAssignmentResponse response = taskAssignmentService.assignTask(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PatchMapping("/state")
    public ResponseEntity<TaskAssignmentResponse> updateTaskState(@RequestBody TaskStateUpdateRequest request) {
        TaskAssignmentResponse response = taskAssignmentService.updateTaskState(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping()
    @PreAuthorize("hasAnyRole('ADMIN','SUPER_ADMIN')")
    public ResponseEntity<List<TaskAssignmentResponse>> getAllAssignments() {
        return ResponseEntity.ok(taskAssignmentService.getAllAssignments());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<TaskAssignmentResponse>> getAssignmentsByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(taskAssignmentService.getAssignmentsByUserId(userId));
    }

    @GetMapping("/task/{taskId}")
    public ResponseEntity<List<TaskAssignmentResponse>> getAssignmentsByTaskId(@PathVariable Long taskId) {
        return ResponseEntity.ok(taskAssignmentService.getAssignmentsByTaskId(taskId));
    }

    @GetMapping("/group/{groupId}")
    public ResponseEntity<List<TaskAssignmentResponse>> getAssignmentsByGroupId(@PathVariable Long groupId) {
        return ResponseEntity.ok(taskAssignmentService.getAssignmentsByGroupId(groupId));
    }
}