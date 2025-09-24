package com.library.observer;

import com.library.model.Libro;

/**
 * Interfaz Observer para el patrón Observer.
 * Define el contrato para objetos que desean ser notificados de cambios.
 */
public interface Observer {
    
    /**
     * Método llamado cuando ocurre un cambio en el estado observado.
     * @param libro Libro que ha cambiado
     * @param evento Tipo de evento que ocurrió
     */
    void update(Libro libro, String evento);
}