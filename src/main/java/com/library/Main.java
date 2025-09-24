package com.library;

import com.library.database.DatabaseConnection;
import com.library.model.Libro;
import com.library.service.BibliotecaService;
import com.library.factory.abstract_factory.LibroFisicoFactory;
import com.library.factory.abstract_factory.LibroDigitalFactory;
import com.library.factory.method.FiccionFactory;
import com.library.factory.method.NoFiccionFactory;
import com.library.builder.LibroBuilder;
import com.library.strategy.SearchByTitle;
import com.library.strategy.SearchByAuthor;
import com.library.observer.PrestamoObserver;

/**
 * Clase principal que demuestra el uso del sistema de gestión de biblioteca
 * con todos los patrones de diseño implementados.
 */
public class Main {
    
    public static void main(String[] args) {
        System.out.println("=== Sistema de Gestión de Biblioteca ===");
        System.out.println("Iniciando aplicación...\n");
        
        try {
            // Inicializar la base de datos
            DatabaseConnection.getInstance().initializeDatabase();
            
            // Crear el servicio de biblioteca
            BibliotecaService biblioteca = new BibliotecaService();
            
            // Agregar un observador para notificaciones de préstamos
            biblioteca.addObserver(new PrestamoObserver());
            
            // Demostrar Factory Method y Abstract Factory
            demonstrateFactoryPatterns(biblioteca);
            
            // Demostrar Builder Pattern
            demonstrateBuilderPattern(biblioteca);
            
            // Demostrar Strategy Pattern
            demonstrateStrategyPattern(biblioteca);
            
            // Demostrar Observer y Decorator Pattern
            demonstrateObserverAndDecorator(biblioteca);
            
            // Demostrar Adapter Pattern
            demonstrateAdapterPattern(biblioteca);
            
            // Mostrar estadísticas
            System.out.println("\n=== Estadísticas de la Biblioteca ===");
            System.out.println(biblioteca.getEstadisticas());
            
            // Listar todos los libros
            System.out.println("\n=== Todos los libros en la biblioteca ===");
            biblioteca.listarLibros().forEach(System.out::println);
            
        } catch (Exception e) {
            System.err.println("Error en la aplicación: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Cerrar la conexión a la base de datos
            DatabaseConnection.getInstance().closeConnection();
            System.out.println("\nAplicación finalizada.");
        }
    }
    
    private static void demonstrateFactoryPatterns(BibliotecaService biblioteca) {
        System.out.println("=== Demostrando Factory Method y Abstract Factory ===");
        
        // Factory Method
        var ficcionFactory = new FiccionFactory();
        var noFiccionFactory = new NoFiccionFactory();
        
        // Abstract Factory
        var fisicoFactory = new LibroFisicoFactory();
        var digitalFactory = new LibroDigitalFactory();
        
        try {
            // Crear libros usando Factory Method
            biblioteca.agregarLibro(ficcionFactory.createLibro("El Señor de los Anillos", "J.R.R. Tolkien"));
            biblioteca.agregarLibro(noFiccionFactory.createLibro("Sapiens", "Yuval Noah Harari"));
            
            // Crear libros usando Abstract Factory
            biblioteca.agregarLibro(fisicoFactory.createFiccion("1984", "George Orwell"));
            biblioteca.agregarLibro(digitalFactory.createNoFiccion("Clean Code", "Robert C. Martin"));
            
            System.out.println("Libros creados usando Factory patterns agregados exitosamente.\n");
        } catch (Exception e) {
            System.err.println("Error al crear libros con Factory patterns: " + e.getMessage());
        }
    }
    
    private static void demonstrateBuilderPattern(BibliotecaService biblioteca) {
        System.out.println("=== Demostrando Builder Pattern ===");
        
        try {
            Libro libroComplejo = new LibroBuilder()
                .withTitulo("Design Patterns")
                .withAutor("Gang of Four")
                .withTipo("No Ficción")
                .withFormato("Físico")
                .build();
            
            biblioteca.agregarLibro(libroComplejo);
            System.out.println("Libro creado con Builder pattern agregado exitosamente.\n");
        } catch (Exception e) {
            System.err.println("Error al crear libro con Builder pattern: " + e.getMessage());
        }
    }
    
    private static void demonstrateStrategyPattern(BibliotecaService biblioteca) {
        System.out.println("=== Demostrando Strategy Pattern ===");
        
        // Buscar por título
        biblioteca.setSearchStrategy(new SearchByTitle());
        var resultadosTitulo = biblioteca.buscarLibros("Clean");
        System.out.println("Búsqueda por título 'Clean': " + resultadosTitulo.size() + " resultados");
        
        // Buscar por autor
        biblioteca.setSearchStrategy(new SearchByAuthor());
        var resultadosAutor = biblioteca.buscarLibros("Tolkien");
        System.out.println("Búsqueda por autor 'Tolkien': " + resultadosAutor.size() + " resultados\n");
    }
    
    private static void demonstrateObserverAndDecorator(BibliotecaService biblioteca) {
        System.out.println("=== Demostrando Observer y Decorator Pattern ===");
        
        try {
            // Obtener el primer libro disponible para prestar
            var libros = biblioteca.listarLibros();
            if (!libros.isEmpty()) {
                var libro = libros.get(0);
                if ("Disponible".equals(libro.getEstado())) {
                    // Esto activará el observer y el decorator
                    biblioteca.prestarLibro(libro.getId());
                    System.out.println("Libro prestado exitosamente.\n");
                } else {
                    System.out.println("El primer libro no está disponible para préstamo.\n");
                }
            }
        } catch (Exception e) {
            System.err.println("Error al prestar libro: " + e.getMessage());
        }
    }
    
    private static void demonstrateAdapterPattern(BibliotecaService biblioteca) {
        System.out.println("=== Demostrando Adapter Pattern ===");
        
        try {
            // Crear un libro del sistema legacy
            var legacyLibro = new com.library.adapter.LegacyLibro(
                "The Art of War", 
                "Sun Tzu", 
                "history", 
                true, // es físico
                true  // está disponible
            );
            
            // Adaptar el libro legacy para usarlo en nuestro sistema
            var adaptedLibro = new com.library.adapter.LegacyLibroAdapter(legacyLibro);
            
            // Agregar el libro adaptado a la biblioteca
            biblioteca.agregarLibro(adaptedLibro.getLibro());
            
            System.out.println("Libro legacy adaptado y agregado exitosamente:");
            System.out.println(adaptedLibro.getInfo());
            
            // Demostrar funcionalidad de préstamo con el libro adaptado
            adaptedLibro.prestar();
            System.out.println("Estado después del préstamo: " + adaptedLibro.getLibro().getEstado());
            
            adaptedLibro.devolver();
            System.out.println("Estado después de la devolución: " + adaptedLibro.getLibro().getEstado());
            System.out.println();
            
        } catch (Exception e) {
            System.err.println("Error al demostrar Adapter pattern: " + e.getMessage());
        }
    }
}