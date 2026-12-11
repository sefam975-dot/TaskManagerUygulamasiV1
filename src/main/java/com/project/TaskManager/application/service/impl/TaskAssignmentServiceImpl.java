package com.project.TaskManager.application.service.impl;

import com.project.TaskManager.application.dto.request.TaskAssignRequest;
import com.project.TaskManager.application.dto.request.TaskStateUpdateRequest;
import com.project.TaskManager.application.dto.response.TaskAssignmentResponse;
import com.project.TaskManager.application.exception.IndividualTaskGroupAssignmentException;
import com.project.TaskManager.application.exception.TaskNotFoundException;
import com.project.TaskManager.application.exception.UserNotFoundInTaskContextException;
import com.project.TaskManager.application.service.NotificationService;
import com.project.TaskManager.application.service.TaskAssignmentService;
import com.project.TaskManager.application.service.UserService;
import com.project.TaskManager.domain.enums.AssignmentRule;
import com.project.TaskManager.domain.enums.NotificationType;
import com.project.TaskManager.domain.enums.TaskState;
import com.project.TaskManager.domain.model.Task;
import com.project.TaskManager.domain.model.TaskAssignment;
import com.project.TaskManager.domain.repository.TaskAssignmentRepository;
import com.project.TaskManager.domain.repository.TaskRepository;
import com.project.TaskManager.domain.repository.UserGroupRepository;
import com.project.TaskManager.infrastructure.mapper.TaskAssignmentMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskAssignmentServiceImpl implements TaskAssignmentService {

    private final TaskAssignmentRepository taskAssignmentRepository;
    private final TaskRepository taskRepository;
    private final UserService userService;
    private final UserGroupRepository userGroupRepository;
    private final NotificationService notificationService;
    private final TaskAssignmentMapper taskAssignmentMapper;
    //private final TaskAssignmentRepository taskAssignmentRepository;


    @Override
    @Transactional
    public TaskAssignmentResponse assignTask(TaskAssignRequest request) {
        Task task = taskRepository.findById(request.getTaskId())
                .orElseThrow(() -> new TaskNotFoundException("Görev bulunamadı ID: " + request.getTaskId()));

        if (request.getGroupId() != null) {
            if (task.getAssignmentRule() == AssignmentRule.INDIVIDUAL) {
                throw new IndividualTaskGroupAssignmentException("Bireysel kuralı olan göreve grup ataması yapılamaz.");
            }

            var activeMembers = userGroupRepository.findActiveByGroupId(request.getGroupId()).stream()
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
            if (user == null || !user.getIsActive()) {
                throw new UserNotFoundInTaskContextException("Atama yapılacak kullanıcı bulunamadı veya aktif değil.");
            }

            TaskAssignment assignment = TaskAssignment.builder()
                    .taskId(task.getTaskId()) //getId getTaskId oldu !!!!!!!!!!!!!!!!!!!!!!!!!!!!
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

    @Override
    @Transactional
    public TaskAssignmentResponse updateTaskState(TaskStateUpdateRequest request) {
        try {
            TaskAssignment assignment = taskAssignmentRepository.findByTaskAssignmentAssignmentId(request.getAssignmentId())
                    .orElseThrow(() -> new TaskNotFoundException("Atama bulunamadı ID: " + request.getAssignmentId()));
            // !!!!!!!!!!!!! getTaskAssignmentId   getAssignmentId oldu !!!!!!!!!!!!!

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

    @Override
    public List<TaskAssignmentResponse> getAllAssignments() {
        return taskAssignmentRepository.findAll().stream()
                .map(taskAssignmentMapper::toResponse)
                .toList();
    }

    @Override
    public List<TaskAssignmentResponse> getAssignmentsByUserId(Long userId) {
        return taskAssignmentRepository.findByUserId(userId).stream()
                .map(taskAssignmentMapper::toResponse)
                .toList();
    }

    @Override
    public List<TaskAssignmentResponse> getAssignmentsByTaskId(Long taskId) {
        return taskAssignmentRepository.findByTaskId(taskId).stream()
                .map(taskAssignmentMapper::toResponse)
                .toList();
    }

    @Override
    public List<TaskAssignmentResponse> getAssignmentsByGroupId(Long groupId) {
        return taskAssignmentRepository.findByGroupId(groupId).stream()
                .map(taskAssignmentMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public void applyPenaltiesForOverdueTasks() {
        OffsetDateTime now = OffsetDateTime.now();

        taskRepository.findAllActive().stream()
                .filter(task -> task.getDueDate() != null)
                .filter(task -> task.getDueDate().isBefore(now))
                .filter(task -> task.getStatus() != TaskState.DONE)
                .forEach(task -> taskAssignmentRepository.findByTaskId(task.getTaskId()).stream()
                        .filter(assignment -> assignment.getTaskState() != TaskState.DONE)
                        .filter(assignment -> !Boolean.TRUE.equals(assignment.getPenaltyApplied()))
                        .forEach(assignment -> {
                            assignment.setPenaltyApplied(true);
                            assignment.setUpdatedAt(now);
                            TaskAssignment savedAssignment = taskAssignmentRepository.save(assignment);

                            if (savedAssignment.getUserId() != null) {
                                notificationService.sendNotification(
                                        savedAssignment.getUserId(),
                                        savedAssignment.getAssignmentId(), // getId getAssignmentId oldu  !!!!!!!!!!!!!!!!!!!!!!!!
                                        NotificationType.PENALTY,
                                        "Görev teslim tarihi geçti: " + task.getTitle()
                                );
                            }
                        }));
    }

    private void syncMainTaskState(Long taskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new TaskNotFoundException("Görev bulunamadı ID: " + taskId));

        List<TaskAssignment> assignments = taskAssignmentRepository.findByTaskId(taskId);

        if (task.getAssignmentRule() == AssignmentRule.GROUP_ANYONE) {
            boolean anyDone = assignments.stream().anyMatch(a -> a.getTaskState() == TaskState.DONE);
            if (anyDone) {
                task.setStatus(TaskState.DONE);
                task.setUpdatedAt(OffsetDateTime.now());
                taskRepository.save(task);

                for (TaskAssignment a : assignments) {
                    if (a.getTaskState() != TaskState.DONE) {
                        a.setTaskState(TaskState.DONE);
                        a.setUpdatedAt(OffsetDateTime.now());
                        taskAssignmentRepository.save(a);
                    }
                }
            }
        } else if (task.getAssignmentRule() == AssignmentRule.GROUP_EVERYONE || task.getAssignmentRule() == AssignmentRule.INDIVIDUAL) {
            boolean allDone = assignments.stream().allMatch(a -> a.getTaskState() == TaskState.DONE);
            if (allDone) {
                task.setStatus(TaskState.DONE);
                task.setUpdatedAt(OffsetDateTime.now());
                taskRepository.save(task);
            }
        }
    }

    /// ///////
    @Override
    public void checkAndApplyPenalties() {
        // Todo: Zamanı geçmiş görevleri bulup kullanıcıların puanlarından ceza düşme mantığı
        applyPenaltiesForOverdueTasks();
        //System.out.println("Zamanı geçen görevler kontrol ediliyor ve cezalar uygulanıyor...");
    }

}