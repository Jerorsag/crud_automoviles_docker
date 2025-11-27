package com.jerorodriguez.crud_automoviles.exception;

/**
 * Excepción lanzada cuando no se encuentra un automóvil.
 */
public class AutomovilNotFoundException extends RuntimeException {

    public AutomovilNotFoundException(String message) {
        super(message);
    }

    public AutomovilNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}

