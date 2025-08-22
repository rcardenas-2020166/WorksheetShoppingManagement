package edu.gt.rodrigocardenas.umg.models;

/**
 * Modelo de Artículo para el sistema de gestión de compras
 * @author Rodrigo Gerardo Cárdenas Monroy
 */
public class Articulo {
    private int idArticulo;
    private String nombreArticulo;
    private float precio;
    
    /**
     * Constructor por defecto
     */
    public Articulo() {
        this.idArticulo = 0;
        this.nombreArticulo = "";
        this.precio = 0.0f;
    }
    
    /**
     * Constructor con parámetros
     * @param idArticulo ID único del artículo
     * @param nombreArticulo Nombre del artículo
     * @param precio Precio del artículo
     */
    public Articulo(int idArticulo, String nombreArticulo, float precio) {
        if (idArticulo <= 0) {
            throw new IllegalArgumentException("El ID del artículo debe ser mayor a 0");
        }
        if (nombreArticulo == null || nombreArticulo.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del artículo no puede estar vacío");
        }
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        
        this.idArticulo = idArticulo;
        this.nombreArticulo = nombreArticulo.trim();
        this.precio = precio;
    }
    
    // Getters y Setters
    public int getIdArticulo() {
        return idArticulo;
    }
    
    public void setIdArticulo(int idArticulo) {
        if (idArticulo <= 0) {
            throw new IllegalArgumentException("El ID del artículo debe ser mayor a 0");
        }
        this.idArticulo = idArticulo;
    }
    
    public String getNombreArticulo() {
        return nombreArticulo;
    }
    
    public void setNombreArticulo(String nombreArticulo) {
        if (nombreArticulo == null || nombreArticulo.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del artículo no puede estar vacío");
        }
        this.nombreArticulo = nombreArticulo.trim();
    }
    
    public float getPrecio() {
        return precio;
    }
    
    public void setPrecio(float precio) {
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        this.precio = precio;
    }
    
    @Override
    public String toString() {
        return nombreArticulo + " - Q" + String.format("%.2f", precio);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Articulo articulo = (Articulo) obj;
        return idArticulo == articulo.idArticulo;
    }
    
    @Override
    public int hashCode() {
        return Integer.hashCode(idArticulo);
    }
}

