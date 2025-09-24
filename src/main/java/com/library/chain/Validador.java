package com.library.chain;

import com.library.model.Libro;

/**
 * Clase abstracta para el patrón Chain of Responsibility.
 * Define la estructura básica para validadores de libros.
 */
public abstract class Validador {
    protected Validador siguiente;
    
    /**
     * Establece el siguiente validador en la cadena.
     */
    public Validador setSiguiente(Validador validador) {
        this.siguiente = validador;
        return validador;
    }
    
    /**
     * Procesa la validación y pasa al siguiente si es necesario.
     */
    public void validar(Libro libro) throws ValidationException {
        if (libro == null) {
            throw new ValidationException("El libro no puede ser null");
        }
        
        // Ejecutar validación específica
        doValidation(libro);
        
        // Pasar al siguiente validador si existe
        if (siguiente != null) {
            siguiente.validar(libro);
        }
    }
    
    /**
     * Método abstracto que debe implementar cada validador concreto.
     */
    protected abstract void doValidation(Libro libro) throws ValidationException;
}