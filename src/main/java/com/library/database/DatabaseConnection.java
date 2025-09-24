package com.library.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Patrón Singleton para gestionar la conexión a la base de datos H2.
 * Asegura una única instancia de conexión durante toda la aplicación.
 * 
 * IMPLEMENTACIÓN DEL PATRÓN SINGLETON:
 * - Constructor privado: Evita instanciación externa
 * - Variable estática: Almacena la única instancia 
 * - Double-checked locking: Thread-safe y eficiente
 * - Lazy initialization: Se crea solo cuando se necesita
 * 
 * Para una explicación detallada paso a paso del patrón Singleton,
 * consultar: docs/singleton-pattern-explanation.md
 */
public class DatabaseConnection {
    private static DatabaseConnection instance;
    private Connection connection;
    private static final String URL = "jdbc:h2:mem:biblioteca;DB_CLOSE_DELAY=-1";
    private static final String USERNAME = "sa";
    private static final String PASSWORD = "";
    
    // Constructor privado para evitar instanciación externa
    private DatabaseConnection() {}
    
    /**
     * Obtiene la única instancia de DatabaseConnection (Singleton).
     * Thread-safe usando double-checked locking.
     * 
     * PATRÓN IMPLEMENTADO:
     * 1. Primera verificación: Evita sincronización innecesaria
     * 2. Sincronización: Solo un hilo puede entrar
     * 3. Segunda verificación: Evita creación múltiple por concurrencia
     * 4. Creación única: Solo si realmente es necesario
     * 
     * @return La única instancia de DatabaseConnection
     */
    public static DatabaseConnection getInstance() {
        if (instance == null) {
            synchronized (DatabaseConnection.class) {
                if (instance == null) {
                    instance = new DatabaseConnection();
                }
            }
        }
        return instance;
    }
    
    /**
     * Obtiene la conexión a la base de datos.
     * Crea una nueva conexión si no existe o está cerrada.
     */
    public Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
        }
        return connection;
    }
    
    /**
     * Inicializa la base de datos creando las tablas necesarias.
     */
    public void initializeDatabase() throws SQLException {
        try (Statement stmt = getConnection().createStatement()) {
            String createTableSQL = """
                CREATE TABLE IF NOT EXISTS libros (
                    id BIGINT AUTO_INCREMENT PRIMARY KEY,
                    titulo VARCHAR(255) NOT NULL,
                    autor VARCHAR(255) NOT NULL,
                    tipo VARCHAR(50) NOT NULL,
                    formato VARCHAR(50) NOT NULL,
                    estado VARCHAR(50) NOT NULL DEFAULT 'Disponible'
                )
                """;
            
            stmt.execute(createTableSQL);
            System.out.println("Base de datos inicializada correctamente.");
        }
    }
    
    /**
     * Cierra la conexión a la base de datos.
     */
    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Conexión a la base de datos cerrada.");
            }
        } catch (SQLException e) {
            System.err.println("Error al cerrar la conexión: " + e.getMessage());
        }
    }
}