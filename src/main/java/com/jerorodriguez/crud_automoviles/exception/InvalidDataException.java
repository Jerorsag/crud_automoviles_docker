package com.jerorodriguez.crud_automoviles.exception;

/**
 * Excepción lanzada cuando los datos proporcionados son inválidos.
 */
public class InvalidDataException extends RuntimeException {

    public InvalidDataException(String message) {
        super(message);
    }

    public InvalidDataException(String message, Throwable cause) {
        super(message, cause);
    }
}

