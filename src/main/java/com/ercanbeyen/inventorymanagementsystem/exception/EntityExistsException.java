package com.ercanbeyen.inventorymanagementsystem.exception;

public class EntityExistsException extends RuntimeException {
    public EntityExistsException(String message) {
        super(message);
    }
}
