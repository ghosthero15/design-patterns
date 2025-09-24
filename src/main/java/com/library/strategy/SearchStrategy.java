package com.library.strategy;

import com.library.model.Libro;
import java.util.List;

/**
 * Interfaz para el patrón Strategy.
 * Define diferentes estrategias de búsqueda de libros.
 */
public interface SearchStrategy {
    
    /**
     * Busca libros según la estrategia específica implementada.
     * @param libros Lista de libros donde buscar
     * @param searchTerm Término de búsqueda
     * @return Lista de libros que coinciden con el criterio
     */
    List<Libro> search(List<Libro> libros, String searchTerm);
}