package com.library.decorator;

import com.library.model.Libro;

/**
 * Implementación base del componente a decorar.
 * Wrapper básico para objetos Libro.
 */
public class LibroBasico implements ILibro {
    protected Libro libro;
    
    public LibroBasico(Libro libro) {
        this.libro = libro;
    }
    
    @Override
    public String getInfo() {
        return libro.toString();
    }
    
    @Override
    public Libro getLibro() {
        return libro;
    }
    
    @Override
    public void prestar() {
        if ("Disponible".equals(libro.getEstado())) {
            libro.setEstado("Prestado");
        } else {
            throw new IllegalStateException("El libro no está disponible para préstamo");
        }
    }
    
    @Override
    public void devolver() {
        if ("Prestado".equals(libro.getEstado())) {
            libro.setEstado("Disponible");
        } else {
            throw new IllegalStateException("El libro no está prestado");
        }
    }
}