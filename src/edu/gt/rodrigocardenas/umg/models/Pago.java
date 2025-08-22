package edu.gt.rodrigocardenas.umg.models;

/**
 * Modelo de Pago para el sistema de gestión de compras
 * @author Rodrigo Gerardo Cárdenas Monroy
 */
public class Pago {
    private int montoPago;
    private String idPago;
    
    /**
     * Constructor por defecto
     */
    public Pago() {
        this.montoPago = 0;
        this.idPago = "";
    }
    
    /**
     * Constructor con parámetros
     * @param montoPago Monto del pago
     * @param idPago Identificador del pago
     */
    public Pago(int montoPago, String idPago) {
        if (montoPago <= 0) {
            throw new IllegalArgumentException("El monto del pago debe ser mayor a 0");
        }
        if (idPago == null || idPago.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID del pago no puede estar vacío");
        }
        
        this.montoPago = montoPago;
        this.idPago = idPago.trim();
    }
    
    // Getters y Setters
    public int getMontoPago() {
        return montoPago;
    }
    
    public void setMontoPago(int montoPago) {
        if (montoPago <= 0) {
            throw new IllegalArgumentException("El monto del pago debe ser mayor a 0");
        }
        this.montoPago = montoPago;
    }
    
    public String getIdPago() {
        return idPago;
    }
    
    public void setIdPago(String idPago) {
        if (idPago == null || idPago.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID del pago no puede estar vacío");
        }
        this.idPago = idPago.trim();
    }
    
    /**
     * Obtiene el monto formateado como moneda
     * @return Monto formateado
     */
    public String getMontoFormateado() {
        return "Q" + String.format("%,d", montoPago);
    }
    
    @Override
    public String toString() {
        return "Pago{" +
                "montoPago=" + montoPago +
                ", idPago='" + idPago + '\'' +
                '}';
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Pago pago = (Pago) obj;
        return montoPago == pago.montoPago && idPago.equals(pago.idPago);
    }
    
    @Override
    public int hashCode() {
        int result = Integer.hashCode(montoPago);
        result = 31 * result + idPago.hashCode();
        return result;
    }
}

