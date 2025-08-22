package edu.gt.rodrigocardenas.umg.models;

/**
 * Modelo de Dirección para el sistema de gestión de compras
 * @author Rodrigo Gerardo Cárdenas Monroy
 */
public class Direccion {
    private String municipio;
    private String departamento;
    private String direccion;
    
    /**
     * Constructor por defecto
     */
    public Direccion() {
        this.municipio = "";
        this.departamento = "";
        this.direccion = "";
    }
    
    /**
     * Constructor con parámetros
     * @param municipio Nombre del municipio
     * @param departamento Nombre del departamento
     * @param direccion Dirección específica
     */
    public Direccion(String municipio, String departamento, String direccion) {
        if (municipio == null || municipio.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del municipio no puede estar vacío");
        }
        if (departamento == null || departamento.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del departamento no puede estar vacío");
        }
        if (direccion == null || direccion.trim().isEmpty()) {
            throw new IllegalArgumentException("La dirección no puede estar vacía");
        }
        
        this.municipio = municipio.trim();
        this.departamento = departamento.trim();
        this.direccion = direccion.trim();
    }
    
    // Getters y Setters
    public String getMunicipio() {
        return municipio;
    }
    
    public void setMunicipio(String municipio) {
        if (municipio == null || municipio.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del municipio no puede estar vacío");
        }
        this.municipio = municipio.trim();
    }
    
    public String getDepartamento() {
        return departamento;
    }
    
    public void setDepartamento(String departamento) {
        if (departamento == null || departamento.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del departamento no puede estar vacío");
        }
        this.departamento = departamento.trim();
    }
    
    public String getDireccion() {
        return direccion;
    }
    
    public void setDireccion(String direccion) {
        if (direccion == null || direccion.trim().isEmpty()) {
            throw new IllegalArgumentException("La dirección no puede estar vacía");
        }
        this.direccion = direccion.trim();
    }
    
    /**
     * Obtiene la dirección completa formateada
     * @return Dirección completa
     */
    public String getDireccionCompleta() {
        return "Dept. " + departamento + ", Mun. " + municipio + " - " + direccion;
    }
    
    @Override
    public String toString() {
        return "Direccion{" +
                "municipio='" + municipio + '\'' +
                ", departamento='" + departamento + '\'' +
                ", direccion='" + direccion + '\'' +
                '}';
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Direccion direccion1 = (Direccion) obj;
        return municipio.equals(direccion1.municipio) && 
               departamento.equals(direccion1.departamento) && 
               direccion.equals(direccion1.direccion);
    }
    
    @Override
    public int hashCode() {
        int result = municipio.hashCode();
        result = 31 * result + departamento.hashCode();
        result = 31 * result + direccion.hashCode();
        return result;
    }
}

