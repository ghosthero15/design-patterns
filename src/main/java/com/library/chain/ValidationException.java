package com.library.chain;

/**
 * Excepción personalizada para errores de validación.
 * Utilizada en el patrón Chain of Responsibility.
 */
public class ValidationException extends Exception {
    
    public ValidationException(String message) {
        super(message);
    }
    
    public ValidationException(String message, Throwable cause) {
        super(message, cause);
    }
}