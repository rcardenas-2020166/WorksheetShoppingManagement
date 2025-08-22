package edu.gt.rodrigocardenas.umg.utils;

import edu.gt.rodrigocardenas.umg.models.Articulo;
import java.util.ArrayList;
import java.util.List;

/**
 * Gestor de artículos para el sistema de compras
 * @author Rodrigo Gerardo Cárdenas Monroy
 */
public class ArticuloManager {
    private static final List<Articulo> articulos = new ArrayList<>();
    
    // Inicializar con algunos artículos de ejemplo
    static {
        articulos.add(new Articulo(1, "Laptop HP Pavilion", 8500.00f));
        articulos.add(new Articulo(2, "Mouse Inalámbrico", 150.00f));
        articulos.add(new Articulo(3, "Teclado Mecánico", 450.00f));
        articulos.add(new Articulo(4, "Monitor 24\" Full HD", 1200.00f));
        articulos.add(new Articulo(5, "Impresora Multifuncional", 800.00f));
        articulos.add(new Articulo(6, "Webcam HD", 300.00f));
        articulos.add(new Articulo(7, "Auriculares Bluetooth", 250.00f));
        articulos.add(new Articulo(8, "Disco Duro Externo 1TB", 600.00f));
        articulos.add(new Articulo(9, "Memoria USB 32GB", 80.00f));
        articulos.add(new Articulo(10, "Cable HDMI 2m", 45.00f));
    }
    
    /**
     * Obtiene todos los artículos disponibles
     * @return Lista de artículos
     */
    public static List<Articulo> obtenerTodosLosArticulos() {
        return new ArrayList<>(articulos);
    }
    
    /**
     * Busca un artículo por ID
     * @param id ID del artículo
     * @return Artículo encontrado o null
     */
    public static Articulo obtenerArticuloPorId(int id) {
        for (Articulo articulo : articulos) {
            if (articulo.getIdArticulo() == id) {
                return articulo;
            }
        }
        return null;
    }
    
    /**
     * Busca artículos por nombre
     * @param nombre Nombre a buscar
     * @return Lista de artículos que coinciden
     */
    public static List<Articulo> buscarArticulosPorNombre(String nombre) {
        List<Articulo> resultados = new ArrayList<>();
        if (nombre == null || nombre.trim().isEmpty()) {
            return resultados;
        }
        
        String busquedaLower = nombre.toLowerCase().trim();
        for (Articulo articulo : articulos) {
            if (articulo.getNombreArticulo().toLowerCase().contains(busquedaLower)) {
                resultados.add(articulo);
            }
        }
        
        return resultados;
    }
    
    /**
     * Agrega un nuevo artículo
     * @param articulo Artículo a agregar
     * @return true si se agregó exitosamente
     */
    public static boolean agregarArticulo(Articulo articulo) {
        if (articulo == null) {
            return false;
        }
        
        // Verificar si ya existe un artículo con el mismo ID
        for (Articulo a : articulos) {
            if (a.getIdArticulo() == articulo.getIdArticulo()) {
                return false;
            }
        }
        
        articulos.add(articulo);
        return true;
    }
    
    /**
     * Obtiene el número total de artículos
     * @return Número de artículos
     */
    public static int obtenerNumeroArticulos() {
        return articulos.size();
    }
    
    /**
     * Verifica si la lista está vacía
     * @return true si está vacía
     */
    public static boolean estaVacia() {
        return articulos.isEmpty();
    }
}

