package edu.gt.rodrigocardenas.umg.models;

/**
 * Modelo de DetalleCompra para representar artículos individuales en una compra
 * @author Rodrigo Gerardo Cárdenas Monroy
 */
public class DetalleCompra {
    private Articulo articulo;
    private int cantidad;
    
    /**
     * Constructor por defecto
     */
    public DetalleCompra() {
        this.articulo = null;
        this.cantidad = 0;
    }
    
    /**
     * Constructor con parámetros
     * @param articulo Artículo del detalle
     * @param cantidad Cantidad del artículo
     */
    public DetalleCompra(Articulo articulo, int cantidad) {
        if (articulo == null) {
            throw new IllegalArgumentException("El artículo no puede ser null");
        }
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a 0");
        }
        
        this.articulo = articulo;
        this.cantidad = cantidad;
    }
    
    // Getters y Setters
    public Articulo getArticulo() {
        return articulo;
    }
    
    public void setArticulo(Articulo articulo) {
        if (articulo == null) {
            throw new IllegalArgumentException("El artículo no puede ser null");
        }
        this.articulo = articulo;
    }
    
    public int getCantidad() {
        return cantidad;
    }
    
    public void setCantidad(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a 0");
        }
        this.cantidad = cantidad;
    }
    
    /**
     * Calcula el subtotal del detalle
     * @return Subtotal (precio * cantidad)
     */
    public float getSubtotal() {
        return articulo.getPrecio() * cantidad;
    }
    
    /**
     * Obtiene el subtotal formateado como moneda
     * @return Subtotal formateado
     */
    public String getSubtotalFormateado() {
        return "Q" + String.format("%,.2f", getSubtotal());
    }
    
    /**
     * Obtiene el precio unitario formateado
     * @return Precio unitario formateado
     */
    public String getPrecioUnitarioFormateado() {
        return "Q" + String.format("%,.2f", articulo.getPrecio());
    }
    
    @Override
    public String toString() {
        return "DetalleCompra{" +
                "articulo=" + articulo.getNombreArticulo() +
                ", cantidad=" + cantidad +
                ", subtotal=" + getSubtotalFormateado() +
                '}';
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        DetalleCompra that = (DetalleCompra) obj;
        return cantidad == that.cantidad && articulo.equals(that.articulo);
    }
    
    @Override
    public int hashCode() {
        int result = articulo.hashCode();
        result = 31 * result + Integer.hashCode(cantidad);
        return result;
    }
}

