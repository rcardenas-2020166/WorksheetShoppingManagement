package edu.gt.rodrigocardenas.umg.models;

import java.util.ArrayList;
import java.util.List;

/**
 * Modelo principal de Compra que agrupa todos los elementos
 * @author Rodrigo Gerardo Cárdenas Monroy
 */
public class Compra {
    private Direccion direccion;
    private List<Pago> pagos;
    private List<DetalleCompra> detallesCompra;
    private int numeroCompra;
    private static int contadorCompras = 1;
    
    /**
     * Constructor por defecto
     */
    public Compra() {
        this.direccion = new Direccion();
        this.pagos = new ArrayList<>();
        this.detallesCompra = new ArrayList<>();
        this.numeroCompra = contadorCompras++;
    }
    
    /**
     * Constructor con parámetros
     * @param direccion Dirección de entrega
     * @param pago Información de pago inicial
     */
    public Compra(Direccion direccion, Pago pago) {
        if (direccion == null) {
            throw new IllegalArgumentException("La dirección no puede ser null");
        }
        if (pago == null) {
            throw new IllegalArgumentException("El pago no puede ser null");
        }
        
        this.direccion = direccion;
        this.pagos = new ArrayList<>();
        this.pagos.add(pago);
        this.detallesCompra = new ArrayList<>();
        this.numeroCompra = contadorCompras++;
    }
    
    // Getters y Setters
    public Direccion getDireccion() {
        return direccion;
    }
    
    public void setDireccion(Direccion direccion) {
        if (direccion == null) {
            throw new IllegalArgumentException("La dirección no puede ser null");
        }
        this.direccion = direccion;
    }
    
    public List<Pago> getPagos() {
        return new ArrayList<>(pagos);
    }
    
    public void setPagos(List<Pago> pagos) {
        if (pagos == null) {
            throw new IllegalArgumentException("Los pagos no pueden ser null");
        }
        this.pagos = new ArrayList<>(pagos);
    }
    
    public void agregarPago(Pago pago) {
        if (pago == null) {
            throw new IllegalArgumentException("El pago no puede ser null");
        }
        this.pagos.add(pago);
    }
    
    public float getTotalPagado() {
        float total = 0.0f;
        for (Pago pago : pagos) {
            total += pago.getMontoPago();
        }
        return total;
    }
    
    public float getSaldoPendiente() {
        float total = getTotal();
        float pagado = getTotalPagado();
        return Math.max(0, total - pagado);
    }
    
    public List<DetalleCompra> getDetallesCompra() {
        return new ArrayList<>(detallesCompra);
    }
    
    public void setDetallesCompra(List<DetalleCompra> detallesCompra) {
        if (detallesCompra == null) {
            throw new IllegalArgumentException("Los detalles de compra no pueden ser null");
        }
        this.detallesCompra = new ArrayList<>(detallesCompra);
    }
    
    public int getNumeroCompra() {
        return numeroCompra;
    }
    
    /**
     * Agrega un detalle de compra
     * @param detalle Detalle a agregar
     */
    public void agregarDetalle(DetalleCompra detalle) {
        if (detalle == null) {
            throw new IllegalArgumentException("El detalle no puede ser null");
        }
        detallesCompra.add(detalle);
    }
    
    /**
     * Elimina un detalle de compra por índice
     * @param index Índice del detalle a eliminar
     * @return true si se eliminó exitosamente
     */
    public boolean eliminarDetalle(int index) {
        if (index >= 0 && index < detallesCompra.size()) {
            detallesCompra.remove(index);
            return true;
        }
        return false;
    }
    
    /**
     * Calcula el total de la compra
     * @return Total de la compra
     */
    public float getTotal() {
        float total = 0.0f;
        for (DetalleCompra detalle : detallesCompra) {
            total += detalle.getSubtotal();
        }
        return total;
    }
    
    /**
     * Obtiene el total formateado como moneda
     * @return Total formateado
     */
    public String getTotalFormateado() {
        return "Q" + String.format("%,.2f", getTotal());
    }
    
    /**
     * Obtiene el total pagado formateado como moneda
     * @return Total pagado formateado
     */
    public String getTotalPagadoFormateado() {
        return "Q" + String.format("%,.2f", getTotalPagado());
    }
    
    /**
     * Obtiene el saldo pendiente formateado como moneda
     * @return Saldo pendiente formateado
     */
    public String getSaldoPendienteFormateado() {
        return "Q" + String.format("%,.2f", getSaldoPendiente());
    }
    
    /**
     * Obtiene el resumen completo de pagos
     * @return Resumen de pagos
     */
    public String getResumenPagos() {
        if (pagos.isEmpty()) {
            return "Sin pagos registrados";
        }
        
        StringBuilder resumen = new StringBuilder();
        resumen.append("Pagos: ").append(pagos.size()).append("\n");
        resumen.append("Total Pagado: ").append(getTotalPagadoFormateado()).append("\n");
        resumen.append("Saldo Pendiente: ").append(getSaldoPendienteFormateado());
        
        return resumen.toString();
    }
    
    /**
     * Obtiene el número total de artículos
     * @return Total de artículos
     */
    public int getTotalArticulos() {
        int total = 0;
        for (DetalleCompra detalle : detallesCompra) {
            total += detalle.getCantidad();
        }
        return total;
    }
    
    /**
     * Verifica si la compra tiene detalles
     * @return true si tiene detalles, false en caso contrario
     */
    public boolean tieneDetalles() {
        return !detallesCompra.isEmpty();
    }
    
    /**
     * Limpia todos los detalles de la compra
     */
    public void limpiarDetalles() {
        detallesCompra.clear();
    }
    
    /**
     * Obtiene el número de detalles
     * @return Número de detalles
     */
    public int getNumeroDetalles() {
        return detallesCompra.size();
    }
    
    @Override
    public String toString() {
        return "Compra #" + numeroCompra + " - Total: " + getTotalFormateado() + 
               " - Artículos: " + getTotalArticulos();
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Compra compra = (Compra) obj;
        return numeroCompra == compra.numeroCompra;
    }
    
    @Override
    public int hashCode() {
        return Integer.hashCode(numeroCompra);
    }
}

