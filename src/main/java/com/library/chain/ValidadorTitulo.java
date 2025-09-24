package com.library.chain;

import com.library.model.Libro;

/**
 * Validador concreto para el título del libro.
 * Implementa el patrón Chain of Responsibility.
 */
public class ValidadorTitulo extends Validador {
    
    @Override
    protected void doValidation(Libro libro) throws ValidationException {
        if (libro.getTitulo() == null || libro.getTitulo().trim().isEmpty()) {
            throw new ValidationException("El título del libro no puede estar vacío");
        }
        
        if (libro.getTitulo().length() > 255) {
            throw new ValidationException("El título del libro no puede exceder 255 caracteres");
        }
        
        // Validar que no contenga caracteres especiales problemáticos
        if (libro.getTitulo().matches(".*[<>\"&].*")) {
            throw new ValidationException("El título contiene caracteres no permitidos");
        }
        
        System.out.println("✓ Título válido: " + libro.getTitulo());
    }
}