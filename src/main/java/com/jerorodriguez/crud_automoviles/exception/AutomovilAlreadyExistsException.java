package com.jerorodriguez.crud_automoviles.exception;

/**
 * Excepción lanzada cuando se intenta registrar un automóvil con una placa que ya existe.
 */
public class AutomovilAlreadyExistsException extends RuntimeException {

    public AutomovilAlreadyExistsException(String message) {
        super(message);
    }

    public AutomovilAlreadyExistsException(String message, Throwable cause) {
        super(message, cause);
    }
}

