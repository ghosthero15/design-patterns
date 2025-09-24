package com.library.builder;

import com.library.model.Libro;

/**
 * Patrón Builder para construir objetos Libro de manera flexible.
 * Permite crear libros paso a paso con validaciones.
 */
public class LibroBuilder {
    private String titulo;
    private String autor;
    private String tipo;
    private String formato;
    private String estado = "Disponible"; // Valor por defecto
    
    public LibroBuilder withTitulo(String titulo) {
        this.titulo = titulo;
        return this;
    }
    
    public LibroBuilder withAutor(String autor) {
        this.autor = autor;
        return this;
    }
    
    public LibroBuilder withTipo(String tipo) {
        this.tipo = tipo;
        return this;
    }
    
    public LibroBuilder withFormato(String formato) {
        this.formato = formato;
        return this;
    }
    
    public LibroBuilder withEstado(String estado) {
        this.estado = estado;
        return this;
    }
    
    /**
     * Construye el objeto Libro con validaciones.
     * @return Libro construido
     * @throws IllegalArgumentException si faltan datos obligatorios
     */
    public Libro build() {
        // Validaciones
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("El título es obligatorio");
        }
        if (autor == null || autor.trim().isEmpty()) {
            throw new IllegalArgumentException("El autor es obligatorio");
        }
        if (tipo == null || tipo.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo es obligatorio");
        }
        if (formato == null || formato.trim().isEmpty()) {
            throw new IllegalArgumentException("El formato es obligatorio");
        }
        
        // Validar valores permitidos
        if (!tipo.equals("Ficción") && !tipo.equals("No Ficción")) {
            throw new IllegalArgumentException("El tipo debe ser 'Ficción' o 'No Ficción'");
        }
        if (!formato.equals("Físico") && !formato.equals("Digital")) {
            throw new IllegalArgumentException("El formato debe ser 'Físico' o 'Digital'");
        }
        if (!estado.equals("Disponible") && !estado.equals("Prestado")) {
            throw new IllegalArgumentException("El estado debe ser 'Disponible' o 'Prestado'");
        }
        
        return new Libro(titulo, autor, tipo, formato, estado);
    }
    
    /**
     * Reinicia el builder para construir un nuevo libro.
     */
    public LibroBuilder reset() {
        this.titulo = null;
        this.autor = null;
        this.tipo = null;
        this.formato = null;
        this.estado = "Disponible";
        return this;
    }
}