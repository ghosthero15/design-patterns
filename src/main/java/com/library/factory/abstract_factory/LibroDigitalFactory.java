package com.library.factory.abstract_factory;

import com.library.model.Libro;

/**
 * Factory concreto para crear libros en formato digital.
 * Implementa el patrón Abstract Factory.
 */
public class LibroDigitalFactory extends AbstractLibroFactory {
    
    @Override
    public Libro createFiccion(String titulo, String autor) {
        validateLibroData(titulo, autor);
        return new Libro(titulo, autor, "Ficción", "Digital", "Disponible");
    }
    
    @Override
    public Libro createNoFiccion(String titulo, String autor) {
        validateLibroData(titulo, autor);
        return new Libro(titulo, autor, "No Ficción", "Digital", "Disponible");
    }
}