package com.library.decorator;

import com.library.model.Libro;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Decorator que añade funcionalidad de préstamo con fecha.
 * Implementa el patrón Decorator.
 */
public class PrestamoDecorator implements ILibro {
    private ILibro libroWrapped;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;
    private static final int DIAS_PRESTAMO = 14; // 2 semanas
    
    public PrestamoDecorator(ILibro libro) {
        this.libroWrapped = libro;
    }
    
    @Override
    public String getInfo() {
        String info = libroWrapped.getInfo();
        if (fechaPrestamo != null) {
            info += String.format(" [PRESTADO desde: %s, devolver antes de: %s]", 
                    fechaPrestamo.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                    fechaDevolucion.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        }
        return info;
    }
    
    @Override
    public Libro getLibro() {
        return libroWrapped.getLibro();
    }
    
    @Override
    public void prestar() {
        libroWrapped.prestar();
        this.fechaPrestamo = LocalDate.now();
        this.fechaDevolucion = fechaPrestamo.plusDays(DIAS_PRESTAMO);
        
        System.out.println("📚 Libro prestado el: " + 
                fechaPrestamo.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        System.out.println("📅 Fecha de devolución: " + 
                fechaDevolucion.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        
        // Verificar si está cerca del vencimiento
        if (LocalDate.now().isAfter(fechaDevolucion.minusDays(3))) {
            System.out.println("⚠️ ATENCIÓN: Este préstamo vence pronto!");
        }
    }
    
    @Override
    public void devolver() {
        libroWrapped.devolver();
        
        if (fechaPrestamo != null) {
            LocalDate hoy = LocalDate.now();
            if (hoy.isAfter(fechaDevolucion)) {
                long diasRetraso = hoy.toEpochDay() - fechaDevolucion.toEpochDay();
                System.out.println("⚠️ RETRASO: El libro se devolvió " + diasRetraso + " días tarde.");
            } else {
                System.out.println("✅ Libro devuelto a tiempo.");
            }
        }
        
        this.fechaPrestamo = null;
        this.fechaDevolucion = null;
    }
    
    /**
     * Verifica si el préstamo está vencido.
     */
    public boolean isVencido() {
        return fechaPrestamo != null && LocalDate.now().isAfter(fechaDevolucion);
    }
    
    /**
     * Obtiene los días restantes para la devolución.
     */
    public long getDiasRestantes() {
        if (fechaDevolucion == null) {
            return 0;
        }
        return fechaDevolucion.toEpochDay() - LocalDate.now().toEpochDay();
    }
}