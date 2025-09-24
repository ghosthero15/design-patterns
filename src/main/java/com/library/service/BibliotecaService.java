package com.library.service;

import com.library.dao.LibroDAO;
import com.library.dao.LibroDAOImpl;
import com.library.model.Libro;
import com.library.observer.Observer;
import com.library.strategy.SearchStrategy;
import com.library.decorator.ILibro;
import com.library.decorator.LibroBasico;
import com.library.decorator.PrestamoDecorator;
import com.library.chain.Validador;
import com.library.chain.ValidadorTitulo;
import com.library.chain.ValidadorAutor;
import com.library.chain.ValidadorTipoFormato;
import com.library.chain.ValidationException;

import java.util.ArrayList;
import java.util.List;

/**
 * Servicio principal para la gestión de la biblioteca.
 * Implementa el principio de responsabilidad única (SOLID).
 * Integra todos los patrones de diseño.
 */
public class BibliotecaService {
    private final LibroDAO libroDAO;
    private final List<Observer> observers;
    private SearchStrategy searchStrategy;
    private final Validador validatorChain;
    
    public BibliotecaService() {
        this.libroDAO = new LibroDAOImpl();
        this.observers = new ArrayList<>();
        
        // Configurar cadena de validadores (Chain of Responsibility)
        this.validatorChain = new ValidadorTitulo();
        validatorChain.setSiguiente(new ValidadorAutor())
                     .setSiguiente(new ValidadorTipoFormato());
    }
    
    /**
     * Agrega un libro a la biblioteca con validaciones.
     */
    public Libro agregarLibro(Libro libro) throws ValidationException {
        // Validar usando Chain of Responsibility
        validatorChain.validar(libro);
        
        // Guardar en base de datos
        Libro libroGuardado = libroDAO.save(libro);
        
        // Notificar a observadores
        notifyObservers(libroGuardado, "agregado");
        
        return libroGuardado;
    }
    
    /**
     * Lista todos los libros de la biblioteca.
     */
    public List<Libro> listarLibros() {
        return libroDAO.findAll();
    }
    
    /**
     * Busca libros usando la estrategia configurada.
     */
    public List<Libro> buscarLibros(String searchTerm) {
        if (searchStrategy == null) {
            throw new IllegalStateException("No se ha configurado una estrategia de búsqueda");
        }
        
        List<Libro> todosLosLibros = libroDAO.findAll();
        return searchStrategy.search(todosLosLibros, searchTerm);
    }
    
    /**
     * Presta un libro usando Decorator pattern.
     */
    public void prestarLibro(Long libroId) {
        Libro libro = libroDAO.findById(libroId);
        if (libro == null) {
            throw new IllegalArgumentException("Libro no encontrado con ID: " + libroId);
        }
        
        // Usar Decorator para añadir funcionalidad de préstamo
        ILibro libroBasico = new LibroBasico(libro);
        ILibro libroConPrestamo = new PrestamoDecorator(libroBasico);
        
        try {
            libroConPrestamo.prestar();
            
            // Actualizar en base de datos
            libroDAO.update(libro);
            
            // Notificar a observadores
            notifyObservers(libro, "prestamo");
            
        } catch (IllegalStateException e) {
            throw new RuntimeException("Error al prestar el libro: " + e.getMessage(), e);
        }
    }
    
    /**
     * Devuelve un libro prestado.
     */
    public void devolverLibro(Long libroId) {
        Libro libro = libroDAO.findById(libroId);
        if (libro == null) {
            throw new IllegalArgumentException("Libro no encontrado con ID: " + libroId);
        }
        
        // Usar Decorator para manejar la devolución
        ILibro libroBasico = new LibroBasico(libro);
        ILibro libroConPrestamo = new PrestamoDecorator(libroBasico);
        
        try {
            libroConPrestamo.devolver();
            
            // Actualizar en base de datos
            libroDAO.update(libro);
            
            // Notificar a observadores
            notifyObservers(libro, "devolucion");
            
        } catch (IllegalStateException e) {
            throw new RuntimeException("Error al devolver el libro: " + e.getMessage(), e);
        }
    }
    
    /**
     * Busca un libro por ID.
     */
    public Libro buscarLibroPorId(Long id) {
        return libroDAO.findById(id);
    }
    
    /**
     * Obtiene libros por estado.
     */
    public List<Libro> obtenerLibrosPorEstado(String estado) {
        return libroDAO.findByEstado(estado);
    }
    
    /**
     * Configura la estrategia de búsqueda (Strategy Pattern).
     */
    public void setSearchStrategy(SearchStrategy strategy) {
        this.searchStrategy = strategy;
    }
    
    /**
     * Agrega un observador (Observer Pattern).
     */
    public void addObserver(Observer observer) {
        observers.add(observer);
    }
    
    /**
     * Remueve un observador.
     */
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }
    
    /**
     * Notifica a todos los observadores.
     */
    private void notifyObservers(Libro libro, String evento) {
        for (Observer observer : observers) {
            observer.update(libro, evento);
        }
    }
    
    /**
     * Obtiene estadísticas de la biblioteca.
     */
    public BibliotecaStats getEstadisticas() {
        List<Libro> todosLosLibros = libroDAO.findAll();
        
        long totalLibros = todosLosLibros.size();
        long librosDisponibles = todosLosLibros.stream()
                .filter(libro -> "Disponible".equals(libro.getEstado()))
                .count();
        long librosPrestados = todosLosLibros.stream()
                .filter(libro -> "Prestado".equals(libro.getEstado()))
                .count();
        long librosFiccion = todosLosLibros.stream()
                .filter(libro -> "Ficción".equals(libro.getTipo()))
                .count();
        long librosNoFiccion = todosLosLibros.stream()
                .filter(libro -> "No Ficción".equals(libro.getTipo()))
                .count();
        long librosFisicos = todosLosLibros.stream()
                .filter(libro -> "Físico".equals(libro.getFormato()))
                .count();
        long librosDigitales = todosLosLibros.stream()
                .filter(libro -> "Digital".equals(libro.getFormato()))
                .count();
        
        return new BibliotecaStats(totalLibros, librosDisponibles, librosPrestados,
                                  librosFiccion, librosNoFiccion, librosFisicos, librosDigitales);
    }
    
    /**
     * Clase interna para estadísticas de la biblioteca.
     */
    public static class BibliotecaStats {
        private final long totalLibros;
        private final long librosDisponibles;
        private final long librosPrestados;
        private final long librosFiccion;
        private final long librosNoFiccion;
        private final long librosFisicos;
        private final long librosDigitales;
        
        public BibliotecaStats(long totalLibros, long librosDisponibles, long librosPrestados,
                              long librosFiccion, long librosNoFiccion, long librosFisicos, 
                              long librosDigitales) {
            this.totalLibros = totalLibros;
            this.librosDisponibles = librosDisponibles;
            this.librosPrestados = librosPrestados;
            this.librosFiccion = librosFiccion;
            this.librosNoFiccion = librosNoFiccion;
            this.librosFisicos = librosFisicos;
            this.librosDigitales = librosDigitales;
        }
        
        @Override
        public String toString() {
            return String.format("""
                === ESTADÍSTICAS DE LA BIBLIOTECA ===
                Total de libros: %d
                Libros disponibles: %d
                Libros prestados: %d
                Libros de ficción: %d
                Libros de no ficción: %d
                Libros físicos: %d
                Libros digitales: %d
                """, totalLibros, librosDisponibles, librosPrestados,
                     librosFiccion, librosNoFiccion, librosFisicos, librosDigitales);
        }
        
        // Getters
        public long getTotalLibros() { return totalLibros; }
        public long getLibrosDisponibles() { return librosDisponibles; }
        public long getLibrosPrestados() { return librosPrestados; }
        public long getLibrosFiccion() { return librosFiccion; }
        public long getLibrosNoFiccion() { return librosNoFiccion; }
        public long getLibrosFisicos() { return librosFisicos; }
        public long getLibrosDigitales() { return librosDigitales; }
    }
}