package com.library.dao;

import com.library.model.Libro;
import java.util.List;

/**
 * Interfaz DAO para operaciones de persistencia de libros.
 * Implementa el principio de inversión de dependencias (SOLID).
 */
public interface LibroDAO {
    
    /**
     * Guarda un libro en la base de datos.
     * @param libro Libro a guardar
     * @return Libro guardado con ID asignado
     */
    Libro save(Libro libro);
    
    /**
     * Busca un libro por su ID.
     * @param id ID del libro
     * @return Libro encontrado o null si no existe
     */
    Libro findById(Long id);
    
    /**
     * Obtiene todos los libros.
     * @return Lista de todos los libros
     */
    List<Libro> findAll();
    
    /**
     * Actualiza un libro existente.
     * @param libro Libro a actualizar
     * @return Libro actualizado
     */
    Libro update(Libro libro);
    
    /**
     * Elimina un libro por su ID.
     * @param id ID del libro a eliminar
     * @return true si se eliminó, false si no existía
     */
    boolean deleteById(Long id);
    
    /**
     * Busca libros por título (búsqueda parcial).
     * @param titulo Título o parte del título a buscar
     * @return Lista de libros que coinciden
     */
    List<Libro> findByTitulo(String titulo);
    
    /**
     * Busca libros por autor (búsqueda parcial).
     * @param autor Autor o parte del autor a buscar
     * @return Lista de libros que coinciden
     */
    List<Libro> findByAutor(String autor);
    
    /**
     * Busca libros por estado.
     * @param estado Estado del libro (Disponible/Prestado)
     * @return Lista de libros con el estado especificado
     */
    List<Libro> findByEstado(String estado);
}