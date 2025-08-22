package edu.gt.rodrigocardenas.umg.utils;

import edu.gt.rodrigocardenas.umg.models.DetalleCompra;
import javax.swing.table.AbstractTableModel;
import java.util.List;
import java.util.ArrayList;

/**
 * Modelo de tabla para mostrar detalles de compra
 * @author Rodrigo Gerardo Cárdenas Monroy
 */
public class DetalleCompraTableModel extends AbstractTableModel {
    private static final String[] COLUMN_NAMES = {"Artículo", "Precio Unit.", "Cantidad", "Subtotal", "Acciones"};
    private static final Class<?>[] COLUMN_CLASSES = {String.class, String.class, Integer.class, String.class, String.class};
    
    private List<DetalleCompra> detalles;
    
    /**
     * Constructor por defecto
     */
    public DetalleCompraTableModel() {
        this.detalles = new ArrayList<>();
    }
    
    /**
     * Constructor con lista de detalles
     * @param detalles Lista de detalles a mostrar
     */
    public DetalleCompraTableModel(List<DetalleCompra> detalles) {
        this.detalles = detalles;
    }
    
    /**
     * Actualiza la lista de detalles y refresca la tabla
     * @param detalles Nueva lista de detalles
     */
    public void setDetalles(List<DetalleCompra> detalles) {
        this.detalles = detalles;
        fireTableDataChanged();
    }
    
    /**
     * Refresca la tabla con los datos actuales
     */
    public void refrescarTabla() {
        fireTableDataChanged();
    }
    
    @Override
    public int getRowCount() {
        return detalles.size();
    }
    
    @Override
    public int getColumnCount() {
        return COLUMN_NAMES.length;
    }
    
    @Override
    public String getColumnName(int column) {
        return COLUMN_NAMES[column];
    }
    
    @Override
    public Class<?> getColumnClass(int columnIndex) {
        return COLUMN_CLASSES[columnIndex];
    }
    
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        if (rowIndex >= 0 && rowIndex < detalles.size()) {
            DetalleCompra detalle = detalles.get(rowIndex);
            
            switch (columnIndex) {
                case 0: return detalle.getArticulo().getNombreArticulo();
                case 1: return detalle.getPrecioUnitarioFormateado();
                case 2: return detalle.getCantidad();
                case 3: return detalle.getSubtotalFormateado();
                case 4: return "Eliminar";
                default: return null;
            }
        }
        return null;
    }
    
    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        // Solo la columna de acciones es editable
        return columnIndex == 4;
    }
    
    @Override
    public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
        // No implementamos edición directa en la tabla
    }
    
    /**
     * Obtiene el detalle en la fila especificada
     * @param rowIndex Índice de la fila
     * @return El detalle en la fila especificada, o null si no existe
     */
    public DetalleCompra getDetalleAt(int rowIndex) {
        if (rowIndex >= 0 && rowIndex < detalles.size()) {
            return detalles.get(rowIndex);
        }
        return null;
    }
    
    /**
     * Obtiene el índice del detalle en la lista
     * @param detalle El detalle a buscar
     * @return El índice del detalle, o -1 si no se encuentra
     */
    public int getIndexOfDetalle(DetalleCompra detalle) {
        return detalles.indexOf(detalle);
    }
    
    /**
     * Agrega un detalle a la tabla
     * @param detalle Detalle a agregar
     */
    public void agregarDetalle(DetalleCompra detalle) {
        if (detalle != null) {
            detalles.add(detalle);
            fireTableRowsInserted(detalles.size() - 1, detalles.size() - 1);
        }
    }
    
    /**
     * Elimina un detalle de la tabla por índice
     * @param rowIndex Índice de la fila a eliminar
     */
    public void eliminarDetalle(int rowIndex) {
        if (rowIndex >= 0 && rowIndex < detalles.size()) {
            detalles.remove(rowIndex);
            fireTableRowsDeleted(rowIndex, rowIndex);
        }
    }
    
    /**
     * Limpia todos los detalles de la tabla
     */
    public void limpiarDetalles() {
        int size = detalles.size();
        if (size > 0) {
            detalles.clear();
            fireTableRowsDeleted(0, size - 1);
        } else {
            detalles.clear();
            fireTableDataChanged();
        }
    }
    
    /**
     * Obtiene el total de todos los detalles
     * @return Total de los detalles
     */
    public float getTotal() {
        float total = 0.0f;
        for (DetalleCompra detalle : detalles) {
            total += detalle.getSubtotal();
        }
        return total;
    }
    
    /**
     * Obtiene el total formateado
     * @return Total formateado
     */
    public String getTotalFormateado() {
        return "Q" + String.format("%,.2f", getTotal());
    }
}

