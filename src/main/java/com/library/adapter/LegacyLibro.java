package com.library.adapter;

/**
 * Clase legacy que representa un libro del sistema antiguo.
 * Esta clase tiene una interfaz incompatible con nuestro sistema actual.
 */
public class LegacyLibro {
    private String bookTitle;
    private String bookAuthor;
    private String bookCategory;
    private boolean isPhysical;
    private boolean isAvailable;
    
    public LegacyLibro(String bookTitle, String bookAuthor, String bookCategory, 
                      boolean isPhysical, boolean isAvailable) {
        this.bookTitle = bookTitle;
        this.bookAuthor = bookAuthor;
        this.bookCategory = bookCategory;
        this.isPhysical = isPhysical;
        this.isAvailable = isAvailable;
    }
    
    // Métodos del sistema legacy con nombres diferentes
    public String getBookTitle() {
        return bookTitle;
    }
    
    public String getBookAuthor() {
        return bookAuthor;
    }
    
    public String getBookCategory() {
        return bookCategory;
    }
    
    public boolean isPhysicalFormat() {
        return isPhysical;
    }
    
    public boolean isCurrentlyAvailable() {
        return isAvailable;
    }
    
    public void setAvailabilityStatus(boolean available) {
        this.isAvailable = available;
    }
    
    @Override
    public String toString() {
        return String.format("LegacyLibro{title='%s', author='%s', category='%s', physical=%b, available=%b}", 
                           bookTitle, bookAuthor, bookCategory, isPhysical, isAvailable);
    }
}