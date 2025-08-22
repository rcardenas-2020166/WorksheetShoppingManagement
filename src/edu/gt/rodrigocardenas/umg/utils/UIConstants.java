package edu.gt.rodrigocardenas.umg.utils;

import java.awt.Color;
import java.awt.Font;

/**
 * Constantes de interfaz para el sistema de gestión de compras
 * @author Rodrigo Gerardo Cárdenas Monroy
 */
public class UIConstants {
    
    // Colores principales
    public static final Color PRIMARY_COLOR = new Color(30, 136, 229);      // Azul principal
    public static final Color SUCCESS_COLOR = new Color(40, 180, 99);       // Verde éxito
    public static final Color WARNING_COLOR = new Color(255, 152, 0);       // Naranja advertencia
    public static final Color DANGER_COLOR = new Color(244, 67, 54);        // Rojo peligro
    public static final Color SECONDARY_COLOR = new Color(108, 117, 125);   // Gris secundario
    public static final Color BACKGROUND_COLOR = new Color(248, 249, 250);  // Fondo suave
    public static final Color BORDER_COLOR = new Color(222, 226, 230);      // Color de borde
    public static final Color INFO_COLOR = new Color(23, 162, 184);         // Azul información
    
    // Fuentes
    public static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 28);
    public static final Font SUBTITLE_FONT = new Font("Segoe UI", Font.BOLD, 20);
    public static final Font HEADER_FONT = new Font("Segoe UI", Font.BOLD, 16);
    public static final Font BODY_FONT = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font SMALL_FONT = new Font("Segoe UI", Font.PLAIN, 12);
    
    // Tamaños
    public static final int BUTTON_HEIGHT = 65;
    public static final int BUTTON_WIDTH = 120;
    public static final int FIELD_HEIGHT = 60;
    public static final int FIELD_WIDTH = 250;
    public static final int PADDING = 15;
    public static final int SMALL_PADDING = 10;
    
    // Bordes
    public static final int BORDER_RADIUS = 8;
    public static final int BORDER_THICKNESS = 1;
    
    // Dimensiones del frame
    public static final int FRAME_WIDTH = 1000;
    public static final int FRAME_HEIGHT = 700;
    public static final int MIN_FRAME_WIDTH = 800;
    public static final int MIN_FRAME_HEIGHT = 600;
    
    // Mensajes
    public static final String APP_TITLE = "Sistema de Gestión de Compras - UMG";
    public static final String SUCCESS_MESSAGE = "Operación realizada exitosamente";
    public static final String ERROR_MESSAGE = "Ha ocurrido un error";
    public static final String VALIDATION_ERROR = "Por favor, complete todos los campos correctamente";
    public static final String DELETE_CONFIRMATION = "¿Está seguro de que desea eliminar este artículo?";
    public static final String COMPRA_SUCCESS = "Compra registrada exitosamente";
    public static final String NO_ARTICULOS = "Debe agregar al menos un artículo a la compra";
    
    // Textos de botones
    public static final String ADD_ARTICLE_BUTTON_TEXT = "Agregar a Lista";
    public static final String CLEAR_BUTTON_TEXT = "Limpiar";
    public static final String SAVE_PURCHASE_BUTTON_TEXT = "Guardar Compra";
    public static final String DELETE_BUTTON_TEXT = "Eliminar";
    public static final String REFRESH_BUTTON_TEXT = "Refrescar";
    public static final String NEW_PURCHASE_BUTTON_TEXT = "Nueva Compra";
    
    // Textos de etiquetas
    public static final String ARTICLE_LABEL = "Artículo:";
    public static final String QUANTITY_LABEL = "Cantidad:";
    public static final String MUNICIPALITY_LABEL = "Municipio:";
    public static final String DEPARTMENT_LABEL = "Departamento:";
    public static final String ADDRESS_LABEL = "Dirección:";
    public static final String PAYMENT_AMOUNT_LABEL = "Monto de Pago:";
    public static final String PAYMENT_ID_LABEL = "ID de Pago:";
    public static final String PURCHASE_DETAILS_LABEL = "Detalles de la Compra";
    public static final String TOTAL_LABEL = "Total:";
    public static final String ARTICLES_COUNT_LABEL = "Artículos:";
    
    // Placeholders
    public static final String QUANTITY_PLACEHOLDER = "Ingrese la cantidad";
    public static final String MUNICIPALITY_PLACEHOLDER = "Código del municipio";
    public static final String DEPARTMENT_PLACEHOLDER = "Código del departamento";
    public static final String ADDRESS_PLACEHOLDER = "Ingrese la dirección completa";
    public static final String PAYMENT_AMOUNT_PLACEHOLDER = "Monto a pagar";
    public static final String PAYMENT_ID_PLACEHOLDER = "ID de transacción";

}

