package com.library.chain;

import com.library.model.Libro;

/**
 * Validador concreto para el autor del libro.
 * Implementa el patrón Chain of Responsibility.
 */
public class ValidadorAutor extends Validador {
    
    @Override
    protected void doValidation(Libro libro) throws ValidationException {
        if (libro.getAutor() == null || libro.getAutor().trim().isEmpty()) {
            throw new ValidationException("El autor del libro no puede estar vacío");
        }
        
        if (libro.getAutor().length() > 255) {
            throw new ValidationException("El nombre del autor no puede exceder 255 caracteres");
        }
        
        // Validar que contenga al menos letras
        if (!libro.getAutor().matches(".*[a-zA-ZáéíóúÁÉÍÓÚñÑ].*")) {
            throw new ValidationException("El nombre del autor debe contener al menos una letra");
        }
        
        // Validar que no contenga caracteres especiales problemáticos
        if (libro.getAutor().matches(".*[<>\"&].*")) {
            throw new ValidationException("El nombre del autor contiene caracteres no permitidos");
        }
        
        System.out.println("✓ Autor válido: " + libro.getAutor());
    }
}