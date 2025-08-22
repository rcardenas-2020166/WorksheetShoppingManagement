package edu.gt.rodrigocardenas.umg.utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Utilidad para manejar los datos de departamentos y municipios de Guatemala
 * Lee automáticamente desde el archivo JSON
 * @author Rodrigo Gerardo Cárdenas Monroy
 */
public class GuatemalaData {
    
    private static Map<String, List<String>> departamentosYMunicipios = new HashMap<>();
    private static List<String> departamentos = new ArrayList<>();
    private static boolean datosInicializados = false;
    
    /**
     * Inicializa los datos desde el archivo JSON
     */
    public static void inicializarDatos() {
        if (datosInicializados) return;
        
        try {
            // Intentar cargar desde el archivo JSON
            cargarDesdeJSON();
            datosInicializados = true;
            System.out.println("Datos de Guatemala cargados exitosamente: " + departamentos.size() + " departamentos");
            
        } catch (Exception e) {
            System.err.println("Error al cargar datos de Guatemala desde JSON: " + e.getMessage());
            // Fallback: cargar datos por defecto
        }
    }
    
    /**
     * Carga los datos desde el archivo JSON usando un parser simple
     */
    private static void cargarDesdeJSON() throws IOException {
        departamentos.clear();
        departamentosYMunicipios.clear();
        
        // Leer el archivo JSON
        String jsonContent = leerArchivoJSON();
        
        // Parsear el JSON de forma simple
        parsearJSON(jsonContent);
    }
    
    /**
     * Lee el contenido del archivo JSON
     */
    private static String leerArchivoJSON() throws IOException {
        StringBuilder content = new StringBuilder();
        
        // Intentar leer desde el directorio de assets
        try (InputStream is = GuatemalaData.class.getClassLoader().getResourceAsStream("assets/guatemala.json")) {
            if (is != null) {
                try (BufferedReader reader = new BufferedReader(new InputStreamReader(is, "UTF-8"))) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        content.append(line).append("\n");
                    }
                }
            } else {
                // Fallback: intentar leer desde el directorio del proyecto
                try (BufferedReader reader = new BufferedReader(new FileReader("assets/guatemala.json"))) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        content.append(line).append("\n");
                    }
                }
            }
        }
        
        return content.toString();
    }
    
    /**
     * Parsear el JSON de forma simple (sin librerías externas)
     */
    private static void parsearJSON(String jsonContent) {
        // Limpiar el contenido del JSON
        String cleanContent = jsonContent.replaceAll("\\s+", " ").trim();
        
        // Buscar cada departamento usando el patrón "title": "Nombre"
        int pos = 0;
        while (true) {
            // Buscar el siguiente título
            int titleStart = cleanContent.indexOf("\"title\": \"", pos);
            if (titleStart == -1) break;
            
            titleStart += 10; // Saltar "title": "
            int titleEnd = cleanContent.indexOf("\"", titleStart);
            if (titleEnd == -1) break;
            
            String departamento = cleanContent.substring(titleStart, titleEnd);
            
            // Buscar la lista de municipios para este departamento
            int munStart = cleanContent.indexOf("\"mun\": [", titleEnd);
            if (munStart == -1) break;
            
            munStart += 7; // Saltar "mun": [
            int munEnd = cleanContent.indexOf("]", munStart);
            if (munEnd == -1) break;
            
            // Extraer la lista de municipios
            String municipiosStr = cleanContent.substring(munStart, munEnd);
            List<String> municipios = extraerMunicipios(municipiosStr);
            
            // Agregar el departamento y sus municipios
            if (!departamento.isEmpty() && !municipios.isEmpty()) {
                departamentos.add(departamento);
                departamentosYMunicipios.put(departamento, municipios);
            }
            
            // Continuar desde el final de este departamento
            pos = munEnd + 1;
        }
    }
    
    /**
     * Extrae la lista de municipios de una cadena JSON
     */
    private static List<String> extraerMunicipios(String municipiosStr) {
        List<String> municipios = new ArrayList<>();
        
        // Buscar cada municipio entre comillas
        int pos = 0;
        while (true) {
            int start = municipiosStr.indexOf("\"", pos);
            if (start == -1) break;
            
            start += 1;
            int end = municipiosStr.indexOf("\"", start);
            if (end == -1) break;
            
            String municipio = municipiosStr.substring(start, end).trim();
            if (!municipio.isEmpty()) {
                municipios.add(municipio);
            }
            
            pos = end + 1;
        }
        
        return municipios;
    }
    

    /**
     * Obtiene la lista de todos los departamentos
     */
    public static List<String> getDepartamentos() {
        if (!datosInicializados) {
            inicializarDatos();
        }
        return new ArrayList<>(departamentos);
    }
    
    /**
     * Obtiene la lista de municipios para un departamento específico
     */
    public static List<String> getMunicipios(String departamento) {
        if (!datosInicializados) {
            inicializarDatos();
        }
        
        List<String> municipios = departamentosYMunicipios.get(departamento);
        return municipios != null ? new ArrayList<>(municipios) : new ArrayList<>();
    }
    
    /**
     * Obtiene un array de departamentos con opción "Seleccione departamento..."
     */
    public static String[] getDepartamentosArray() {
        List<String> deptos = getDepartamentos();
        String[] array = new String[deptos.size() + 1];
        array[0] = "Seleccione departamento...";
        for (int i = 0; i < deptos.size(); i++) {
            array[i + 1] = deptos.get(i);
        }
        return array;
    }
    
    /**
     * Obtiene un array de municipios con opción "Seleccione municipio..."
     */
    public static String[] getMunicipiosArray(String departamento) {
        if (departamento == null || departamento.equals("Seleccione departamento...")) {
            return new String[]{"Seleccione municipio..."};
        }
        
        List<String> municipios = getMunicipios(departamento);
        String[] array = new String[municipios.size() + 1];
        array[0] = "Seleccione municipio...";
        for (int i = 0; i < municipios.size(); i++) {
            array[i + 1] = municipios.get(i);
        }
        return array;
    }
    
    /**
     * Método de prueba para verificar que se cargaron todos los departamentos
     */
    public static void imprimirEstadisticas() {
        if (!datosInicializados) {
            inicializarDatos();
        }
        
        System.out.println("=== ESTADÍSTICAS DE GUATEMALA ===");
        System.out.println("Total de departamentos: " + departamentos.size());
        System.out.println("Departamentos cargados:");
        
        for (String depto : departamentos) {
            List<String> municipios = departamentosYMunicipios.get(depto);
            System.out.println("  - " + depto + ": " + municipios.size() + " municipios");
        }
        System.out.println("================================");
    }
}
