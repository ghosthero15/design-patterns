package com.library.strategy;

import com.library.model.Libro;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Estrategia concreta para buscar libros por autor.
 * Implementa el patrón Strategy.
 */
public class SearchByAuthor implements SearchStrategy {
    
    @Override
    public List<Libro> search(List<Libro> libros, String searchTerm) {
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            return libros; // Retorna todos si no hay término de búsqueda
        }
        
        String lowerSearchTerm = searchTerm.toLowerCase();
        return libros.stream()
                .filter(libro -> libro.getAutor() != null && 
                        libro.getAutor().toLowerCase().contains(lowerSearchTerm))
                .collect(Collectors.toList());
    }
}