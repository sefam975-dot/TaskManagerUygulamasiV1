package com.project.TaskManager.application.exception;

public class TaskAssignmentNotFoundException extends RuntimeException {
    public TaskAssignmentNotFoundException(String message) {
        super(message);
    }
}
