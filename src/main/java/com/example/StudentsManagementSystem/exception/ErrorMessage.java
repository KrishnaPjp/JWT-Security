package com.example.StudentsManagementSystem.exception;

public enum ErrorMessage {

    STUDENT_NOT_FOUND("Student not found"),
    USER_NOT_FOUND("User not found"),
    USER_ALREADY_EXISTS("Username already exists");


    private final String message;
//User not found
    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
