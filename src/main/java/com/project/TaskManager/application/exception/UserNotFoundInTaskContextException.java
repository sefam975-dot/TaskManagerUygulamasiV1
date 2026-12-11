package com.project.TaskManager.application.exception;

public class UserNotFoundInTaskContextException extends RuntimeException {
    public UserNotFoundInTaskContextException(String message) {
        super(message);
    }
}