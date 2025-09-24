package com.library.adapter;

import com.library.decorator.ILibro;
import com.library.model.Libro;

/**
 * Adapter que permite integrar libros del sistema legacy con nuestro sistema actual.
 * Implementa el patrón Adapter.
 */
public class LegacyLibroAdapter implements ILibro {
    private LegacyLibro legacyLibro;
    private Libro adaptedLibro;
    
    public LegacyLibroAdapter(LegacyLibro legacyLibro) {
        this.legacyLibro = legacyLibro;
        this.adaptedLibro = convertToModernLibro();
    }
    
    /**
     * Convierte un LegacyLibro a nuestro formato Libro actual.
     */
    private Libro convertToModernLibro() {
        // Mapear categoría legacy a nuestro tipo
        String tipo = mapCategory(legacyLibro.getBookCategory());
        
        // Mapear formato
        String formato = legacyLibro.isPhysicalFormat() ? "Físico" : "Digital";
        
        // Mapear estado
        String estado = legacyLibro.isCurrentlyAvailable() ? "Disponible" : "Prestado";
        
        return new Libro(
            legacyLibro.getBookTitle(),
            legacyLibro.getBookAuthor(),
            tipo,
            formato,
            estado
        );
    }
    
    /**
     * Mapea las categorías del sistema legacy a nuestros tipos.
     */
    private String mapCategory(String legacyCategory) {
        if (legacyCategory == null) {
            return "No Ficción"; // Valor por defecto
        }
        
        switch (legacyCategory.toLowerCase()) {
            case "fiction":
            case "novel":
            case "fantasy":
            case "science fiction":
            case "romance":
                return "Ficción";
            case "non-fiction":
            case "biography":
            case "history":
            case "science":
            case "technical":
            case "educational":
                return "No Ficción";
            default:
                return "No Ficción"; // Valor por defecto para categorías desconocidas
        }
    }
    
    @Override
    public String getInfo() {
        return String.format("LEGACY BOOK ADAPTED: %s (Original: %s)", 
                           adaptedLibro.toString(), legacyLibro.toString());
    }
    
    @Override
    public Libro getLibro() {
        // Sincronizar estado antes de retornar
        syncState();
        return adaptedLibro;
    }
    
    @Override
    public void prestar() {
        if (!legacyLibro.isCurrentlyAvailable()) {
            throw new IllegalStateException("El libro legacy no está disponible para préstamo");
        }
        
        legacyLibro.setAvailabilityStatus(false);
        adaptedLibro.setEstado("Prestado");
        
        System.out.println("📚 Libro legacy prestado: " + legacyLibro.getBookTitle());
    }
    
    @Override
    public void devolver() {
        if (legacyLibro.isCurrentlyAvailable()) {
            throw new IllegalStateException("El libro legacy no está prestado");
        }
        
        legacyLibro.setAvailabilityStatus(true);
        adaptedLibro.setEstado("Disponible");
        
        System.out.println("📚 Libro legacy devuelto: " + legacyLibro.getBookTitle());
    }
    
    /**
     * Sincroniza el estado entre el objeto legacy y el adaptado.
     */
    private void syncState() {
        String nuevoEstado = legacyLibro.isCurrentlyAvailable() ? "Disponible" : "Prestado";
        adaptedLibro.setEstado(nuevoEstado);
    }
    
    /**
     * Obtiene el objeto legacy original.
     */
    public LegacyLibro getLegacyLibro() {
        return legacyLibro;
    }
}