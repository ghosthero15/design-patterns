package com.library.chain;

import com.library.model.Libro;

/**
 * Validador concreto para el tipo y formato del libro.
 * Implementa el patrón Chain of Responsibility.
 */
public class ValidadorTipoFormato extends Validador {
    
    @Override
    protected void doValidation(Libro libro) throws ValidationException {
        // Validar tipo
        if (libro.getTipo() == null || libro.getTipo().trim().isEmpty()) {
            throw new ValidationException("El tipo del libro no puede estar vacío");
        }
        
        if (!libro.getTipo().equals("Ficción") && !libro.getTipo().equals("No Ficción")) {
            throw new ValidationException("El tipo debe ser 'Ficción' o 'No Ficción'");
        }
        
        // Validar formato
        if (libro.getFormato() == null || libro.getFormato().trim().isEmpty()) {
            throw new ValidationException("El formato del libro no puede estar vacío");
        }
        
        if (!libro.getFormato().equals("Físico") && !libro.getFormato().equals("Digital")) {
            throw new ValidationException("El formato debe ser 'Físico' o 'Digital'");
        }
        
        // Validar estado
        if (libro.getEstado() == null || libro.getEstado().trim().isEmpty()) {
            throw new ValidationException("El estado del libro no puede estar vacío");
        }
        
        if (!libro.getEstado().equals("Disponible") && !libro.getEstado().equals("Prestado")) {
            throw new ValidationException("El estado debe ser 'Disponible' o 'Prestado'");
        }
        
        System.out.println("✓ Tipo, formato y estado válidos: " + 
                          libro.getTipo() + " - " + libro.getFormato() + " - " + libro.getEstado());
    }
}