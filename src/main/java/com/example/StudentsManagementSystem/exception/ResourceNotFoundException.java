package com.example.StudentsManagementSystem.exception;

public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(ErrorMessage errorMessage) {
        super(errorMessage.getMessage());
    }
}
