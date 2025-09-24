package com.library.model;

/**
 * Clase que representa un libro en el sistema de biblioteca.
 * Implementa Clean Code y principios SOLID.
 */
public class Libro {
    private Long id;
    private String titulo;
    private String autor;
    private String tipo; // Ficción/No Ficción
    private String formato; // Físico/Digital
    private String estado; // Disponible/Prestado
    
    // Constructor por defecto
    public Libro() {}
    
    // Constructor completo
    public Libro(Long id, String titulo, String autor, String tipo, String formato, String estado) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.tipo = tipo;
        this.formato = formato;
        this.estado = estado;
    }
    
    // Constructor sin ID (para casos donde el ID se genera automáticamente)
    public Libro(String titulo, String autor, String tipo, String formato, String estado) {
        this.titulo = titulo;
        this.autor = autor;
        this.tipo = tipo;
        this.formato = formato;
        this.estado = estado;
    }
    
    // Getters y Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getTitulo() {
        return titulo;
    }
    
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    
    public String getAutor() {
        return autor;
    }
    
    public void setAutor(String autor) {
        this.autor = autor;
    }
    
    public String getTipo() {
        return tipo;
    }
    
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    
    public String getFormato() {
        return formato;
    }
    
    public void setFormato(String formato) {
        this.formato = formato;
    }
    
    public String getEstado() {
        return estado;
    }
    
    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    @Override
    public String toString() {
        return String.format("Libro{id=%d, titulo='%s', autor='%s', tipo='%s', formato='%s', estado='%s'}", 
                           id, titulo, autor, tipo, formato, estado);
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        
        Libro libro = (Libro) o;
        return id != null ? id.equals(libro.id) : libro.id == null;
    }
    
    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }
}