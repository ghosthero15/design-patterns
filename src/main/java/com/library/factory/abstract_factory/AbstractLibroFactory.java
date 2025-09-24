package com.library.factory.abstract_factory;

import com.library.model.Libro;

/**
 * Abstract Factory para crear familias de libros según su formato.
 * Define la interfaz para crear libros de ficción y no ficción.
 */
public abstract class AbstractLibroFactory {
    
    /**
     * Crea un libro de ficción con el formato específico de esta factory.
     */
    public abstract Libro createFiccion(String titulo, String autor);
    
    /**
     * Crea un libro de no ficción con el formato específico de esta factory.
     */
    public abstract Libro createNoFiccion(String titulo, String autor);
    
    /**
     * Método común para validar datos del libro.
     */
    protected void validateLibroData(String titulo, String autor) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("El título no puede estar vacío");
        }
        if (autor == null || autor.trim().isEmpty()) {
            throw new IllegalArgumentException("El autor no puede estar vacío");
        }
    }
}