package com.library.factory.method;

import com.library.model.Libro;

/**
 * Factory concreto para crear libros de no ficción.
 * Implementa el patrón Factory Method.
 */
public class NoFiccionFactory extends LibroFactory {
    
    @Override
    public Libro createLibro(String titulo, String autor) {
        validateLibroData(titulo, autor);
        return new Libro(titulo, autor, "No Ficción", "Físico", "Disponible");
    }
}