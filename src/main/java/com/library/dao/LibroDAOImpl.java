package com.library.dao;

import com.library.database.DatabaseConnection;
import com.library.model.Libro;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación concreta del DAO para libros usando H2.
 * Maneja toda la persistencia de datos con adecuado manejo de recursos.
 */
public class LibroDAOImpl implements LibroDAO {
    
    @Override
    public Libro save(Libro libro) {
        String sql = "INSERT INTO libros (titulo, autor, tipo, formato, estado) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, libro.getTitulo());
            stmt.setString(2, libro.getAutor());
            stmt.setString(3, libro.getTipo());
            stmt.setString(4, libro.getFormato());
            stmt.setString(5, libro.getEstado());
            
            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Error al insertar el libro, ninguna fila afectada.");
            }
            
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    libro.setId(generatedKeys.getLong(1));
                } else {
                    throw new SQLException("Error al insertar el libro, no se obtuvo el ID.");
                }
            }
            
            return libro;
            
        } catch (SQLException e) {
            throw new RuntimeException("Error al guardar el libro: " + e.getMessage(), e);
        }
    }
    
    @Override
    public Libro findById(Long id) {
        String sql = "SELECT * FROM libros WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToLibro(rs);
                }
            }
            
            return null;
            
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar el libro por ID: " + e.getMessage(), e);
        }
    }
    
    @Override
    public List<Libro> findAll() {
        String sql = "SELECT * FROM libros ORDER BY titulo";
        List<Libro> libros = new ArrayList<>();
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                libros.add(mapResultSetToLibro(rs));
            }
            
            return libros;
            
        } catch (SQLException e) {
            throw new RuntimeException("Error al obtener todos los libros: " + e.getMessage(), e);
        }
    }
    
    @Override
    public Libro update(Libro libro) {
        String sql = "UPDATE libros SET titulo = ?, autor = ?, tipo = ?, formato = ?, estado = ? WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, libro.getTitulo());
            stmt.setString(2, libro.getAutor());
            stmt.setString(3, libro.getTipo());
            stmt.setString(4, libro.getFormato());
            stmt.setString(5, libro.getEstado());
            stmt.setLong(6, libro.getId());
            
            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Error al actualizar el libro, ninguna fila afectada.");
            }
            
            return libro;
            
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar el libro: " + e.getMessage(), e);
        }
    }
    
    @Override
    public boolean deleteById(Long id) {
        String sql = "DELETE FROM libros WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, id);
            
            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar el libro: " + e.getMessage(), e);
        }
    }
    
    @Override
    public List<Libro> findByTitulo(String titulo) {
        String sql = "SELECT * FROM libros WHERE LOWER(titulo) LIKE LOWER(?) ORDER BY titulo";
        List<Libro> libros = new ArrayList<>();
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, "%" + titulo + "%");
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    libros.add(mapResultSetToLibro(rs));
                }
            }
            
            return libros;
            
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar libros por título: " + e.getMessage(), e);
        }
    }
    
    @Override
    public List<Libro> findByAutor(String autor) {
        String sql = "SELECT * FROM libros WHERE LOWER(autor) LIKE LOWER(?) ORDER BY titulo";
        List<Libro> libros = new ArrayList<>();
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, "%" + autor + "%");
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    libros.add(mapResultSetToLibro(rs));
                }
            }
            
            return libros;
            
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar libros por autor: " + e.getMessage(), e);
        }
    }
    
    @Override
    public List<Libro> findByEstado(String estado) {
        String sql = "SELECT * FROM libros WHERE estado = ? ORDER BY titulo";
        List<Libro> libros = new ArrayList<>();
        
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, estado);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    libros.add(mapResultSetToLibro(rs));
                }
            }
            
            return libros;
            
        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar libros por estado: " + e.getMessage(), e);
        }
    }
    
    /**
     * Mapea un ResultSet a un objeto Libro.
     */
    private Libro mapResultSetToLibro(ResultSet rs) throws SQLException {
        return new Libro(
            rs.getLong("id"),
            rs.getString("titulo"),
            rs.getString("autor"),
            rs.getString("tipo"),
            rs.getString("formato"),
            rs.getString("estado")
        );
    }
}