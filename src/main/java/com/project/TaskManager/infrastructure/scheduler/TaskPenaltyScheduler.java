package com.project.TaskManager.infrastructure.scheduler;

import com.project.TaskManager.application.service.TaskAssignmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TaskPenaltyScheduler {

    private final TaskAssignmentService taskAssignmentService;

    //@Scheduled(cron = "0 0 * * * *")
    @Scheduled(fixedDelay = 432_000_000L)

    public void processOverdueTaskPenalties() {
        taskAssignmentService.applyPenaltiesForOverdueTasks();
    }
}