package edu.gt.rodrigocardenas.umg.utils;

import edu.gt.rodrigocardenas.umg.models.Compra;
import java.util.ArrayList;
import java.util.List;

/**
 * Gestor de compras para el sistema
 * @author Rodrigo Gerardo Cárdenas Monroy
 */
public class CompraManager {
    private static final List<Compra> compras = new ArrayList<>();
    
    /**
     * Agrega una nueva compra
     * @param compra Compra a agregar
     * @return true si se agregó exitosamente
     */
    public static boolean agregarCompra(Compra compra) {
        if (compra == null) {
            return false;
        }
        
        if (!compra.tieneDetalles()) {
            return false; // No se puede agregar una compra sin detalles
        }
        
        compras.add(compra);
        return true;
    }
    
    /**
     * Obtiene todas las compras
     * @return Lista de compras
     */
    public static List<Compra> obtenerTodasLasCompras() {
        return new ArrayList<>(compras);
    }
    
    /**
     * Obtiene una compra por número
     * @param numeroCompra Número de compra
     * @return Compra encontrada o null
     */
    public static Compra obtenerCompraPorNumero(int numeroCompra) {
        for (Compra compra : compras) {
            if (compra.getNumeroCompra() == numeroCompra) {
                return compra;
            }
        }
        return null;
    }
    
    /**
     * Elimina una compra por número
     * @param numeroCompra Número de compra a eliminar
     * @return true si se eliminó exitosamente
     */
    public static boolean eliminarCompra(int numeroCompra) {
        for (int i = 0; i < compras.size(); i++) {
            if (compras.get(i).getNumeroCompra() == numeroCompra) {
                compras.remove(i);
                return true;
            }
        }
        return false;
    }
    
    /**
     * Obtiene el número total de compras
     * @return Número de compras
     */
    public static int obtenerNumeroCompras() {
        return compras.size();
    }
    
    /**
     * Verifica si la lista está vacía
     * @return true si está vacía
     */
    public static boolean estaVacia() {
        return compras.isEmpty();
    }
    
    /**
     * Limpia todas las compras
     */
    public static void limpiarCompras() {
        compras.clear();
    }
    
    /**
     * Obtiene el total general de todas las compras
     * @return Total general
     */
    public static float obtenerTotalGeneral() {
        float total = 0.0f;
        for (Compra compra : compras) {
            total += compra.getTotal();
        }
        return total;
    }
    
    /**
     * Obtiene el total general formateado
     * @return Total general formateado
     */
    public static String obtenerTotalGeneralFormateado() {
        return "Q" + String.format("%.2f", obtenerTotalGeneral());
    }
}

