package com.library.observer;

import com.library.model.Libro;

/**
 * Observer concreto que maneja notificaciones de préstamos.
 * Implementa el patrón Observer.
 */
public class PrestamoObserver implements Observer {
    
    @Override
    public void update(Libro libro, String evento) {
        switch (evento.toLowerCase()) {
            case "prestamo":
                System.out.println("🔔 NOTIFICACIÓN: El libro '" + libro.getTitulo() + 
                                 "' ha sido prestado a un usuario.");
                break;
            case "devolucion":
                System.out.println("🔔 NOTIFICACIÓN: El libro '" + libro.getTitulo() + 
                                 "' ha sido devuelto y está disponible nuevamente.");
                break;
            case "agregado":
                System.out.println("🔔 NOTIFICACIÓN: Nuevo libro agregado: '" + libro.getTitulo() + 
                                 "' por " + libro.getAutor());
                break;
            default:
                System.out.println("🔔 NOTIFICACIÓN: Evento '" + evento + "' para el libro '" + 
                                 libro.getTitulo() + "'");
        }
    }
}