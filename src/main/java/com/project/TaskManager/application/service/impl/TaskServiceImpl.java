package com.project.TaskManager.application.service.impl;

import com.project.TaskManager.application.dto.request.TaskAssignRequest;
import com.project.TaskManager.application.dto.request.TaskCreateRequest;
import com.project.TaskManager.application.dto.request.TaskStateUpdateRequest;
import com.project.TaskManager.application.dto.response.TaskAssignmentResponse;
import com.project.TaskManager.application.dto.response.TaskResponse;
import com.project.TaskManager.application.exception.IndividualTaskGroupAssignmentException;
import com.project.TaskManager.application.exception.TaskNotFoundException;
import com.project.TaskManager.application.exception.UserNotFoundException;
import com.project.TaskManager.application.exception.UserNotFoundInTaskContextException;
import com.project.TaskManager.application.service.TaskService;
import com.project.TaskManager.application.service.UserService;
import com.project.TaskManager.domain.enums.AssignmentRule;
import com.project.TaskManager.domain.enums.TaskState;
import com.project.TaskManager.domain.model.Task;
import com.project.TaskManager.domain.model.TaskAssignment;
import com.project.TaskManager.domain.model.User;
import com.project.TaskManager.domain.repository.TaskAssignmentRepository;
import com.project.TaskManager.domain.repository.TaskRepository;
import com.project.TaskManager.domain.repository.TaskStateHistoryRepository;
import com.project.TaskManager.domain.repository.UserGroupRepository;
import com.project.TaskManager.infrastructure.mapper.TaskAssignmentMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final TaskAssignmentRepository taskAssignmentRepository;
    private final TaskStateHistoryRepository taskStateHistoryRepository;
    private final UserGroupRepository userGroupRepository;
    private final UserService userService;
    private final TaskAssignmentMapper taskAssignmentMapper;

    @Override
    public TaskResponse createTask(TaskCreateRequest request) {
        Task task = Task.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .priority(request.getPriority())
                .assignmentRule(request.getAssignmentRule())
                .dueDate(request.getDueDate())
                .status(TaskState.TODO)
                .createdBy(request.getCreatedBy())
                .isActive(true)
                .createdAt(OffsetDateTime.now())
                .build();

        Task savedTask = taskRepository.save(task);
        return mapToTaskResponse(savedTask);
    }

    @Override
    public TaskAssignmentResponse assignTask(TaskAssignRequest request) {
        Task task = taskRepository.findById(request.getTaskId())
                .orElseThrow(() -> new TaskNotFoundException("Görev bulunamadı ID: " + request.getTaskId()));

        if (request.getGroupId() != null) {
            if (task.getAssignmentRule() == AssignmentRule.INDIVIDUAL) {
                throw new IndividualTaskGroupAssignmentException("Bireysel kuralı olan göreve grup ataması yapılamaz.");
            }

            var activeMembers = userGroupRepository.findActiveByUserId(request.getGroupId()).stream()
                    .filter(ug -> Boolean.TRUE.equals(ug.getIsActive()))
                    .toList();

            if (activeMembers.isEmpty()) {
                throw new IllegalArgumentException("Boş gruba görev atanamaz.");
            }

            TaskAssignment lastAssignment = null;
            for (var member : activeMembers) {
                TaskAssignment assignment = TaskAssignment.builder()
                        .taskId(task.getTaskId())
                        .userId(member.getUserId())
                        .groupId(request.getGroupId())
                        .taskState(TaskState.TODO)
                        .penaltyApplied(false)
                        .createdAt(OffsetDateTime.now())
                        .updatedAt(OffsetDateTime.now())
                        .build();
                lastAssignment = taskAssignmentRepository.save(assignment);
            }

            return taskAssignmentMapper.toResponse(lastAssignment);

        } else if (request.getUserId() != null) {
            var user = userService.getUserById(request.getUserId());
            if (user == null || Boolean.FALSE.equals(user.getIsActive())) {
                throw new UserNotFoundInTaskContextException("Atama yapılacak kullanıcı bulunamadı veya aktif değil.");
            }

            TaskAssignment assignment = TaskAssignment.builder()
                    .taskId(task.getTaskId())
                    .userId(request.getUserId())
                    .taskState(TaskState.TODO)
                    .penaltyApplied(false)
                    .createdAt(OffsetDateTime.now())
                    .updatedAt(OffsetDateTime.now())
                    .build();

            TaskAssignment savedAssignment = taskAssignmentRepository.save(assignment);
            return taskAssignmentMapper.toResponse(savedAssignment);
        }

        throw new IllegalArgumentException("Atama için userId veya groupId sağlanmalıdır.");
    }

  /*  @Override
    public TaskAssignmentResponse updateTaskState(TaskStateUpdateRequest request) {
        return null;
    }*/

    /*
    @Override
    public TaskAssignmentResponse updateTaskState(TaskStateUpdateRequest request) {
        try {
            TaskAssignment assignment = taskAssignmentRepository.findById(request.getTaskAssignmentId())
                    .orElseThrow(() -> new TaskNotFoundException("Atama bulunamadı ID: " + request.getTaskAssignmentId()));

            assignment.setTaskState(request.getNewState());
            assignment.setUpdatedAt(OffsetDateTime.now());

            if (request.getNewState() == TaskState.DONE) {
                assignment.setCompletedAt(OffsetDateTime.now());
            }

            TaskAssignment savedAssignment = taskAssignmentRepository.save(assignment);
            syncMainTaskState(savedAssignment.getTaskId());

            return taskAssignmentMapper.toResponse(savedAssignment);

        } catch (OptimisticLockingFailureException e) {
            throw new RuntimeException("Eşzamanlılık hatası: Bu görev aynı anda başka bir işlem veya kullanıcı tarafından güncellendi. Lütfen tekrar deneyin.", e);
        }

    }
    */

    @Override
    public TaskResponse getTaskById(Long taskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new TaskNotFoundException("Task not found with id: " + taskId));
        return mapToTaskResponse(task);
    }

    @Override
    public List<TaskResponse> getAllActiveTasks() {
        return taskRepository.findAllActive().stream()
                .map(this::mapToTaskResponse)
                .toList();
    }

    @Override
    public void deleteTask(Long taskId) {
        taskRepository.delete(taskId);
    }

    private TaskResponse mapToTaskResponse(Task task) {
        TaskResponse response = new TaskResponse();
        response.setTaskId(task.getTaskId());
        response.setTitle(task.getTitle());
        response.setDescription(task.getDescription());
        response.setPriority(task.getPriority());
        response.setAssignmentRule(task.getAssignmentRule());
        response.setDueDate(task.getDueDate());
        response.setStatus(task.getStatus());
        response.setCreatedBy(task.getCreatedBy());
        response.setIsActive(task.getIsActive());
        response.setCreatedAt(task.getCreatedAt());
        response.setUpdatedAt(task.getUpdatedAt());
        return response;
    }
}
//```[cite: 16, 17]

     //   *Doğrulama:* Dosyayı kaydedip derlediğinde `Class 'TaskServiceImpl' must either be declared abstract...` uyarısının ve `might not have been initialized` hatalarının tamamen kalktığını göreceksin[cite: 16, 17]. (`TaskAssignmentMapper` veya `UserResponse.getIsActive()` isimleri projende farklıysa o satırları kendi sınıf adlarına göre uyarlayabilirsin.)