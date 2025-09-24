package com.library.decorator;

import com.library.model.Libro;

/**
 * Interfaz base para el patrón Decorator.
 * Define las operaciones básicas que pueden ser decoradas.
 */
public interface ILibro {
    
    /**
     * Obtiene la información del libro.
     */
    String getInfo();
    
    /**
     * Obtiene el libro base.
     */
    Libro getLibro();
    
    /**
     * Realiza el préstamo del libro.
     */
    void prestar();
    
    /**
     * Realiza la devolución del libro.
     */
    void devolver();
}