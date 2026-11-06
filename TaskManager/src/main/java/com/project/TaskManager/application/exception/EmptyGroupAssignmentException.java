package com.project.TaskManager.application.exception;

public class EmptyGroupAssignmentException extends RuntimeException {
    public EmptyGroupAssignmentException(String message) {
        super(message);
    }
}