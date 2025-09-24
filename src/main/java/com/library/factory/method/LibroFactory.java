package com.library.factory.method;

import com.library.model.Libro;

/**
 * Clase abstracta para el patrón Factory Method.
 * Define la interfaz para crear libros de diferentes tipos.
 * 
 * IMPLEMENTACIÓN DEL PATRÓN FACTORY METHOD:
 * - Clase abstracta: Define la estructura común para todas las factories
 * - Método abstracto: Obliga a las subclases a implementar la creación específica
 * - Método común: Proporciona funcionalidad reutilizable (validaciones)
 * - Extensibilidad: Nuevos tipos de libros = nuevas factories sin modificar código existente
 * 
 * Para una explicación detallada paso a paso del patrón Factory Method,
 * consultar: docs/factory-method-pattern-explanation.md
 */
public abstract class LibroFactory {
    
    /**
     * Método factory que debe ser implementado por las subclases.
     * Crea un libro específico según el tipo de factory.
     */
    public abstract Libro createLibro(String titulo, String autor);
    
    /**
     * Método común que puede ser usado por todas las factories.
     * Valida los datos básicos del libro.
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