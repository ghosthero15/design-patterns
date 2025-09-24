package com.library.factory.method;

import com.library.model.Libro;

/**
 * Factory concreto para crear libros de ficción.
 * Implementa el patrón Factory Method.
 */
public class FiccionFactory extends LibroFactory {
    
    @Override
    public Libro createLibro(String titulo, String autor) {
        validateLibroData(titulo, autor);
        return new Libro(titulo, autor, "Ficción", "Físico", "Disponible");
    }
}