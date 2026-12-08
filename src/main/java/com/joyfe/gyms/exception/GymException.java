package com.joyfe.gyms.exception;

// Excepción base del dominio. Es unchecked (hereda de RuntimeException).
public abstract class GymException extends RuntimeException {

    protected GymException(String message) {
        super(message);
    }
}
