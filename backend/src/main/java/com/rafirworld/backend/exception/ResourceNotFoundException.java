// src/main/java/com/rafirworld/backend/exception/ResourceNotFoundException.java
package com.rafirworld.backend.exception;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}