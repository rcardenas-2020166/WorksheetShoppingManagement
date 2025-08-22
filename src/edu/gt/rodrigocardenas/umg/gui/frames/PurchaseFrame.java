package edu.gt.rodrigocardenas.umg.gui.frames;

import edu.gt.rodrigocardenas.umg.models.Articulo;
import edu.gt.rodrigocardenas.umg.models.Compra;
import edu.gt.rodrigocardenas.umg.models.DetalleCompra;
import edu.gt.rodrigocardenas.umg.models.Direccion;
import edu.gt.rodrigocardenas.umg.models.Pago;
import edu.gt.rodrigocardenas.umg.utils.ArticuloManager;
import edu.gt.rodrigocardenas.umg.utils.CompraManager;
import edu.gt.rodrigocardenas.umg.utils.DetalleCompraTableModel;
import edu.gt.rodrigocardenas.umg.utils.UIConstants;
import edu.gt.rodrigocardenas.umg.utils.GuatemalaData;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JList;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.UUID;
import java.util.ArrayList;

/**
 * Frame principal para el sistema de gestión de compras
 * @author Rodrigo Gerardo Cárdenas Monroy
 */
public class PurchaseFrame extends JFrame {

    // Componentes principales
    private JPanel mainPanel;
    private JPanel headerPanel;
    private JPanel contentPanel;
    private JPanel leftPanel;
    private JPanel rightPanel;
    
    // Panel de selección de artículos
    private JPanel articleSelectionPanel;
    private JComboBox<Articulo> articleComboBox;
    private JTextField quantityField;
    private JButton addArticleButton;
    
    // Panel de detalles de compra
    private JPanel purchaseDetailsPanel;
    private JTable detailsTable;
    private DetalleCompraTableModel tableModel;
    private JScrollPane tableScrollPane;
    private JLabel totalLabel;
    private JLabel articlesCountLabel;
    
    // Panel de resumen de pagos
    private JPanel paymentSummaryPanel;
    private JPanel addressSummaryPanel;
    private JLabel totalPagadoLabel;
    private JLabel saldoPendienteLabel;
    private JLabel pagosCountLabel;
    private JLabel addressLabel;
    private JLabel departmentLabel;
    private JLabel municipalityLabel;
    
    // Panel de dirección
    private JPanel addressPanel;
    private JComboBox<String> departmentComboBox;
    private JComboBox<String> municipalityComboBox;
    private JTextField addressField;
    
    // Panel de pago
    private JPanel paymentPanel;
    private JTextField paymentAmountField;
    
    // Panel de botones
    private JPanel buttonPanel;
    private JButton savePurchaseButton;
    private JButton clearButton;
    private JButton newPurchaseButton;
    
    // Botones de confirmación
    private JButton confirmAddressButton;
    private JButton confirmPaymentButton;
    
    // Estado de la aplicación
    private Compra compraActual;
    private boolean direccionConfirmada = false;

    /**
     * Constructor principal
     */
    public PurchaseFrame() {
        initComponents();
        setupModernInterface();
    }

    /**
     * Inicializa los componentes básicos
     */
    private void initComponents() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle(UIConstants.APP_TITLE);
        setSize(UIConstants.FRAME_WIDTH, UIConstants.FRAME_HEIGHT);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(UIConstants.MIN_FRAME_WIDTH, UIConstants.MIN_FRAME_HEIGHT));
    }

    /**
     * Configura la interfaz moderna
     */
    private void setupModernInterface() {
        // Crear componentes modernos
        createModernComponents();
        layoutModernComponents();
        setupEventHandlers();
        setupTable();
        
        // Inicializar compra
        compraActual = new Compra();
        
        // Resetear estado de dirección
        direccionConfirmada = false;
        
        // Validar estado inicial del botón de guardar
        validarBotonGuardar();
        
        // Hacer el frame visible
        setVisible(true);
    }
    
    /**
     * Crea todos los componentes de la interfaz
     */
    private void createModernComponents() {
        // Panel principal
        mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(UIConstants.BACKGROUND_COLOR);
        mainPanel.setBorder(new EmptyBorder(UIConstants.PADDING, UIConstants.PADDING, 
                                          UIConstants.PADDING, UIConstants.PADDING));
        
        // Panel del encabezado
        headerPanel = createHeaderPanel();
        
        // Panel de contenido - Layout flexible que se ajustará según el tamaño
        contentPanel = new JPanel();
        contentPanel.setLayout(new BorderLayout(UIConstants.PADDING, UIConstants.PADDING));
        contentPanel.setBackground(UIConstants.BACKGROUND_COLOR);
        
        // Panel izquierdo - Layout flexible
        leftPanel = createLeftPanel();
        
        // Panel derecho - Layout flexible
        rightPanel = createRightPanel();
        
        // Hacer que los paneles sean flexibles
        leftPanel.setPreferredSize(new Dimension(350, 600));
        rightPanel.setPreferredSize(new Dimension(600, 600));
    }
    
    /**
     * Crea el panel del encabezado
     */
    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));
        panel.setBackground(UIConstants.PRIMARY_COLOR);
        panel.setBorder(new EmptyBorder(UIConstants.PADDING, UIConstants.PADDING, 
                                      UIConstants.PADDING, UIConstants.PADDING));
        
        // Cargar y mostrar el logo de la UMG
        try {
            ImageIcon logoIcon = new ImageIcon("assets/logo_umg.png");
            // Redimensionar el logo para que se vea bien en el header
            Image logoImage = logoIcon.getImage();
            Image resizedLogo = logoImage.getScaledInstance(40, 40, Image.SCALE_SMOOTH);
            ImageIcon resizedIcon = new ImageIcon(resizedLogo);
            
            JLabel logoLabel = new JLabel(resizedIcon);
            panel.add(logoLabel);
            
            // Agregar un pequeño espacio entre el logo y el título
            panel.add(Box.createHorizontalStrut(15));
        } catch (Exception e) {
            System.err.println("No se pudo cargar el logo: " + e.getMessage());
        }
        
        JLabel titleLabel = new JLabel("Sistema de Gestión de Compras");
        titleLabel.setFont(UIConstants.TITLE_FONT);
        titleLabel.setForeground(Color.WHITE);
        
        panel.add(titleLabel);
        return panel;
    }
    
    /**
     * Crea el panel izquierdo
     */
    private JPanel createLeftPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(UIConstants.BACKGROUND_COLOR);
        
        // Panel de selección de artículos
        articleSelectionPanel = createArticleSelectionPanel();
        
        // Panel de dirección
        addressPanel = createAddressPanel();
        
        // Panel de pago
        paymentPanel = createPaymentPanel();
        
        // Panel de botones
        buttonPanel = createButtonPanel();
        
        // Establecer tamaños preferidos para cada panel
        articleSelectionPanel.setPreferredSize(new Dimension(350, 220));
        addressPanel.setPreferredSize(new Dimension(350, 220));
        paymentPanel.setPreferredSize(new Dimension(350, 180));
        buttonPanel.setPreferredSize(new Dimension(350, 100));
        
        // Establecer tamaños mínimos para asegurar que se vea todo el contenido
        articleSelectionPanel.setMinimumSize(new Dimension(350, 220));
        addressPanel.setMinimumSize(new Dimension(350, 220));
        paymentPanel.setMinimumSize(new Dimension(350, 180));
        buttonPanel.setMinimumSize(new Dimension(350, 100));
        
        // Agregar componentes con espaciado
        panel.add(articleSelectionPanel);
        panel.add(Box.createVerticalStrut(10)); // Espaciado más compacto
        panel.add(addressPanel);
        panel.add(Box.createVerticalStrut(10)); // Espaciado más compacto
        panel.add(paymentPanel);
        panel.add(Box.createVerticalStrut(10)); // Espaciado más compacto
        panel.add(buttonPanel);
        
        return panel;
    }
    
    /**
     * Crea el panel de selección de artículos
     */
    private JPanel createArticleSelectionPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIConstants.BORDER_COLOR),
            new EmptyBorder(UIConstants.PADDING, UIConstants.PADDING, 
                          UIConstants.PADDING, UIConstants.PADDING)
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        
        // Título
        JLabel titleLabel = new JLabel("Selección de Artículos");
        titleLabel.setFont(UIConstants.SUBTITLE_FONT);
        titleLabel.setForeground(UIConstants.PRIMARY_COLOR);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 3;
        panel.add(titleLabel, gbc);
        
        // Artículo
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 1;
        gbc.weightx = 0.0;
        JLabel articleLabel = new JLabel(UIConstants.ARTICLE_LABEL);
        articleLabel.setFont(UIConstants.BODY_FONT);
        panel.add(articleLabel, gbc);
        
        gbc.gridx = 1; gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        articleComboBox = new JComboBox<>(ArticuloManager.obtenerTodosLosArticulos().toArray(new Articulo[0]));
        articleComboBox.setFont(UIConstants.BODY_FONT);
        articleComboBox.setPreferredSize(new Dimension(300, UIConstants.FIELD_HEIGHT));
        panel.add(articleComboBox, gbc);
        
        // Cantidad
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 1;
        gbc.weightx = 0.0;
        JLabel quantityLabel = new JLabel(UIConstants.QUANTITY_LABEL);
        quantityLabel.setFont(UIConstants.BODY_FONT);
        panel.add(quantityLabel, gbc);
        
        gbc.gridx = 1; gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        quantityField = createNumericTextField(UIConstants.QUANTITY_PLACEHOLDER);
        panel.add(quantityField, gbc);
        
        // Botón Agregar (en fila separada)
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 3;
        gbc.weightx = 1.0;
        addArticleButton = createStyledButton(UIConstants.ADD_ARTICLE_BUTTON_TEXT, UIConstants.SUCCESS_COLOR);
        panel.add(addArticleButton, gbc);
        
        return panel;
    }
    
    /**
     * Crea el panel de dirección
     */
    private JPanel createAddressPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIConstants.BORDER_COLOR),
            new EmptyBorder(UIConstants.PADDING, UIConstants.PADDING, 
                          UIConstants.PADDING, UIConstants.PADDING)
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        
        // Título
        JLabel titleLabel = new JLabel("Dirección de Entrega");
        titleLabel.setFont(UIConstants.SUBTITLE_FONT);
        titleLabel.setForeground(UIConstants.PRIMARY_COLOR);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 3;
        panel.add(titleLabel, gbc);
        
        // Departamento
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 1;
        gbc.weightx = 0.0;
        JLabel deptLabel = new JLabel(UIConstants.DEPARTMENT_LABEL);
        deptLabel.setFont(UIConstants.BODY_FONT);
        panel.add(deptLabel, gbc);
        
        gbc.gridx = 1; gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        // Inicializar datos de Guatemala y crear ComboBox con departamentos reales
        GuatemalaData.inicializarDatos();
        departmentComboBox = new JComboBox<>(GuatemalaData.getDepartamentosArray());
        departmentComboBox.setFont(UIConstants.BODY_FONT);
        departmentComboBox.setPreferredSize(new Dimension(300, UIConstants.FIELD_HEIGHT));
        
        // Configurar renderer personalizado para evitar elementos deshabilitados
        configurarRendererCombo(departmentComboBox);
        
        // Agregar listener para cargar municipios dinámicamente
        departmentComboBox.addActionListener(e -> {
            String departamentoSeleccionado = (String) departmentComboBox.getSelectedItem();
            actualizarMunicipios(departamentoSeleccionado);
            // NO actualizar el resumen automáticamente - solo cuando se confirme la dirección
        });
        
        panel.add(departmentComboBox, gbc);
        
        // Municipio
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 1;
        gbc.weightx = 0.0;
        JLabel munLabel = new JLabel(UIConstants.MUNICIPALITY_LABEL);
        munLabel.setFont(UIConstants.BODY_FONT);
        panel.add(munLabel, gbc);
        
        gbc.gridx = 1; gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        // Inicializar municipios con opción por defecto
        municipalityComboBox = new JComboBox<>(new String[]{"Seleccione municipio..."});
        municipalityComboBox.setFont(UIConstants.BODY_FONT);
        municipalityComboBox.setPreferredSize(new Dimension(300, UIConstants.FIELD_HEIGHT));
        
        // Configurar renderer personalizado para evitar elementos deshabilitados
        configurarRendererCombo(municipalityComboBox);
        panel.add(municipalityComboBox, gbc);
        
        // Dirección
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 1;
        gbc.weightx = 0.0;
        JLabel addrLabel = new JLabel(UIConstants.ADDRESS_LABEL);
        addrLabel.setFont(UIConstants.BODY_FONT);
        panel.add(addrLabel, gbc);
        
        gbc.gridx = 1; gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        addressField = createStyledTextField(UIConstants.ADDRESS_PLACEHOLDER);
        panel.add(addressField, gbc);
        
        // Botón de confirmar dirección (en fila separada para consistencia)
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 3;
        gbc.weightx = 1.0;
        confirmAddressButton = createStyledButton("Confirmar Dirección", UIConstants.INFO_COLOR);
        panel.add(confirmAddressButton, gbc);
        
        return panel;
    }
    
    /**
     * Crea el panel de pago
     */
    private JPanel createPaymentPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIConstants.BORDER_COLOR),
            new EmptyBorder(UIConstants.PADDING, UIConstants.PADDING, 
                          UIConstants.PADDING, UIConstants.PADDING)
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        
        // Título
        JLabel titleLabel = new JLabel("Información de Pago");
        titleLabel.setFont(UIConstants.SUBTITLE_FONT);
        titleLabel.setForeground(UIConstants.PRIMARY_COLOR);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 3;
        panel.add(titleLabel, gbc);
        
        // Monto de pago
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 1;
        gbc.weightx = 0.0;
        JLabel amountLabel = new JLabel(UIConstants.PAYMENT_AMOUNT_LABEL);
        amountLabel.setFont(UIConstants.BODY_FONT);
        panel.add(amountLabel, gbc);
        
        gbc.gridx = 1; gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        paymentAmountField = createNumericTextField(UIConstants.PAYMENT_AMOUNT_PLACEHOLDER);
        panel.add(paymentAmountField, gbc);
        
        // Botón de confirmar pago (en fila separada para consistencia)
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 3;
        gbc.weightx = 1.0;
        confirmPaymentButton = createStyledButton("Confirmar Pago", UIConstants.INFO_COLOR);
        panel.add(confirmPaymentButton, gbc);
        
        return panel;
    }
    
    /**
     * Crea el panel de botones
     */
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIConstants.BORDER_COLOR),
            new EmptyBorder(15, 20, 15, 20)
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        
        // Primera fila: Guardar y Limpiar
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 1;
        savePurchaseButton = createStyledButton(UIConstants.SAVE_PURCHASE_BUTTON_TEXT, UIConstants.SUCCESS_COLOR);
        savePurchaseButton.setPreferredSize(new Dimension(140, 35));
        
        // Personalizar apariencia del botón deshabilitado
        savePurchaseButton.addPropertyChangeListener("enabled", evt -> {
            if (!(Boolean) evt.getNewValue()) {
                // Botón deshabilitado: verde más claro, texto más suave
                savePurchaseButton.setBackground(new Color(144, 238, 144)); // Verde claro
                savePurchaseButton.setForeground(new Color(100, 100, 100)); // Gris suave
                savePurchaseButton.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
            } else {
                // Botón habilitado: verde normal, texto blanco
                savePurchaseButton.setBackground(UIConstants.SUCCESS_COLOR);
                savePurchaseButton.setForeground(Color.WHITE);
                savePurchaseButton.setBorder(BorderFactory.createLineBorder(UIConstants.SUCCESS_COLOR, 1));
            }
        });
        
        // Aplicar estilo inicial deshabilitado
        savePurchaseButton.setEnabled(false); // Deshabilitado por defecto
        
        panel.add(savePurchaseButton, gbc);
        
        gbc.gridx = 1; gbc.gridwidth = 1;
        clearButton = createStyledButton(UIConstants.CLEAR_BUTTON_TEXT, UIConstants.SECONDARY_COLOR);
        clearButton.setPreferredSize(new Dimension(140, 35));
        panel.add(clearButton, gbc);
        
        // Segunda fila: Nueva Compra (centrado)
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2;
        newPurchaseButton = createStyledButton(UIConstants.NEW_PURCHASE_BUTTON_TEXT, UIConstants.INFO_COLOR);
        newPurchaseButton.setPreferredSize(new Dimension(160, 35));
        panel.add(newPurchaseButton, gbc);
        
        return panel;
    }
    
    /**
     * Crea el panel derecho
     */
    private JPanel createRightPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(UIConstants.PADDING, UIConstants.PADDING));
        panel.setBackground(UIConstants.BACKGROUND_COLOR);
        
        // Panel de detalles de compra
        purchaseDetailsPanel = createPurchaseDetailsPanel();
        
        // Panel de resumen de pagos
        paymentSummaryPanel = createPaymentSummaryPanel();
        
        // Panel de resumen de dirección
        addressSummaryPanel = createAddressSummaryPanel();
        
        // Panel principal del lado derecho
        JPanel rightContentPanel = new JPanel();
        rightContentPanel.setLayout(new BorderLayout(UIConstants.PADDING, UIConstants.PADDING));
        rightContentPanel.setBackground(UIConstants.BACKGROUND_COLOR);
        
        // Panel inferior con ambos resúmenes
        JPanel summaryPanel = new JPanel();
        summaryPanel.setLayout(new GridBagLayout());
        summaryPanel.setBackground(UIConstants.BACKGROUND_COLOR);
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(UIConstants.PADDING, 0, 0, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Panel de resumen de pagos (izquierda)
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.5;
        summaryPanel.add(paymentSummaryPanel, gbc);
        
        // Panel de resumen de dirección (derecha)
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 0.5;
        summaryPanel.add(addressSummaryPanel, gbc);
        
        rightContentPanel.add(purchaseDetailsPanel, BorderLayout.CENTER);
        rightContentPanel.add(summaryPanel, BorderLayout.SOUTH);
        
        panel.add(rightContentPanel, BorderLayout.CENTER);
        
        return panel;
    }
    
    /**
     * Crea el panel de resumen de pagos
     */
    private JPanel createPaymentSummaryPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIConstants.BORDER_COLOR, 2),
            new EmptyBorder(15, 20, 15, 20)
        ));
        // El tamaño se ajustará automáticamente
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        
        // Título
        JLabel titleLabel = new JLabel("Resumen de Pagos");
        titleLabel.setFont(UIConstants.SUBTITLE_FONT);
        titleLabel.setForeground(UIConstants.PRIMARY_COLOR);
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);
        
        // Cantidad de pagos
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2;
        pagosCountLabel = new JLabel("Pagos realizados: 0");
        pagosCountLabel.setFont(UIConstants.BODY_FONT);
        pagosCountLabel.setForeground(Color.BLACK);
        pagosCountLabel.setHorizontalAlignment(JLabel.CENTER);
        panel.add(pagosCountLabel, gbc);
        
        // Total pagado
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        totalPagadoLabel = new JLabel("Total Pagado: Q0.00");
        totalPagadoLabel.setFont(UIConstants.BODY_FONT);
        totalPagadoLabel.setForeground(new Color(34, 139, 34)); // Verde
        totalPagadoLabel.setHorizontalAlignment(JLabel.CENTER);
        panel.add(totalPagadoLabel, gbc);
        
        // Saldo pendiente
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        saldoPendienteLabel = new JLabel("Saldo Pendiente: Q0.00");
        saldoPendienteLabel.setFont(UIConstants.BODY_FONT);
        saldoPendienteLabel.setForeground(new Color(220, 20, 60)); // Rojo
        saldoPendienteLabel.setHorizontalAlignment(JLabel.CENTER);
        panel.add(saldoPendienteLabel, gbc);
        
        return panel;
    }
    
    /**
     * Crea el panel de resumen de dirección
     */
    private JPanel createAddressSummaryPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIConstants.BORDER_COLOR, 2),
            new EmptyBorder(15, 20, 15, 20)
        ));
        // El tamaño se ajustará automáticamente
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        
        // Título
        JLabel titleLabel = new JLabel("Resumen de Dirección");
        titleLabel.setFont(UIConstants.SUBTITLE_FONT);
        titleLabel.setForeground(UIConstants.PRIMARY_COLOR);
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);
        
        // Departamento
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2;
        departmentLabel = new JLabel("Departamento: No seleccionado");
        departmentLabel.setFont(UIConstants.BODY_FONT);
        departmentLabel.setForeground(UIConstants.SECONDARY_COLOR);
        departmentLabel.setHorizontalAlignment(JLabel.CENTER);
        panel.add(departmentLabel, gbc);
        
        // Municipio
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        municipalityLabel = new JLabel("Municipio: No seleccionado");
        municipalityLabel.setFont(UIConstants.BODY_FONT);
        municipalityLabel.setForeground(UIConstants.SECONDARY_COLOR);
        municipalityLabel.setHorizontalAlignment(JLabel.CENTER);
        panel.add(municipalityLabel, gbc);
        
        // Dirección
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        addressLabel = new JLabel("Dirección: No ingresada");
        addressLabel.setFont(UIConstants.BODY_FONT);
        addressLabel.setForeground(UIConstants.SECONDARY_COLOR);
        addressLabel.setHorizontalAlignment(JLabel.CENTER);
        panel.add(addressLabel, gbc);
        
        return panel;
    }
    
    /**
     * Crea el panel de detalles de compra
     */
    private JPanel createPurchaseDetailsPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIConstants.BORDER_COLOR),
            new EmptyBorder(UIConstants.PADDING, UIConstants.PADDING, 
                          UIConstants.PADDING, UIConstants.PADDING)
        ));
        
        // Título
        JLabel titleLabel = new JLabel(UIConstants.PURCHASE_DETAILS_LABEL);
        titleLabel.setFont(UIConstants.HEADER_FONT);
        titleLabel.setForeground(UIConstants.PRIMARY_COLOR);
        panel.add(titleLabel, BorderLayout.NORTH);
        
        // Tabla
        tableModel = new DetalleCompraTableModel();
        detailsTable = new JTable(tableModel);
        detailsTable.setFont(UIConstants.BODY_FONT);
        detailsTable.setRowHeight(35);
        detailsTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        // Configurar renderer para la columna de acciones
        detailsTable.getColumnModel().getColumn(4).setCellRenderer(new ActionButtonRenderer());
        
        // Renderer personalizado para el header de la columna de acciones
        detailsTable.getColumnModel().getColumn(4).setHeaderRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, 
                                                         boolean hasFocus, int row, int column) {
                JLabel label = new JLabel("ACCIONES");
                label.setHorizontalAlignment(JLabel.CENTER);
                label.setFont(UIConstants.BODY_FONT.deriveFont(Font.BOLD, UIConstants.BODY_FONT.getSize() - 2)); // Fuente en negrita y más pequeña
                label.setForeground(UIConstants.PRIMARY_COLOR);
                label.setBackground(UIConstants.BACKGROUND_COLOR);
                label.setOpaque(true);
                label.setBorder(BorderFactory.createEmptyBorder(3, 3, 3, 3)); // Padding más pequeño
                return label;
            }
        });
        
        // FORZAR que la tabla use nuestro renderer personalizado
        detailsTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer());
        detailsTable.getColumnModel().getColumn(4).setCellRenderer(new ActionButtonRenderer());
        
        // Agregar MouseListener directo para detectar clics en la columna de acciones
        detailsTable.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                int row = detailsTable.rowAtPoint(e.getPoint());
                int col = detailsTable.columnAtPoint(e.getPoint());
                
                // Si se hace clic en la columna de acciones (columna 4)
                if (col == 4 && row >= 0) {
                    eliminarArticulo(row);
                }
            }
        });
        
        // Forzar la actualización del renderer y deshabilitar selección visual
        detailsTable.setShowGrid(true);
        detailsTable.setGridColor(UIConstants.BORDER_COLOR);
        
        // FORZAR que se aplique nuestro renderer personalizado
        detailsTable.revalidate();
        detailsTable.repaint();
        
        // Asegurar que la columna de acciones use nuestro renderer
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                detailsTable.getColumnModel().getColumn(4).setCellRenderer(new ActionButtonRenderer());
                detailsTable.getColumnModel().getColumn(4).setHeaderRenderer(new DefaultTableCellRenderer() {
                    @Override
                    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, 
                                                                 boolean hasFocus, int row, int column) {
                        JLabel label = new JLabel("ACCIONES");
                        label.setHorizontalAlignment(JLabel.CENTER);
                        label.setFont(UIConstants.BODY_FONT.deriveFont(Font.BOLD, UIConstants.BODY_FONT.getSize() - 2)); // Fuente en negrita y más pequeña
                        label.setForeground(UIConstants.PRIMARY_COLOR);
                        label.setBackground(UIConstants.BACKGROUND_COLOR);
                        label.setOpaque(true);
                        label.setBorder(BorderFactory.createEmptyBorder(3, 3, 3, 3)); // Padding más pequeño
                        return label;
                    }
                });
                detailsTable.repaint();
            }
        });
        
        tableScrollPane = new JScrollPane(detailsTable);
        tableScrollPane.setPreferredSize(new Dimension(600, 300));
        panel.add(tableScrollPane, BorderLayout.CENTER);
        
        // Panel de resumen
        JPanel summaryPanel = new JPanel();
        summaryPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));
        summaryPanel.setBackground(Color.WHITE);
        
        articlesCountLabel = new JLabel("Artículos: 0");
        articlesCountLabel.setFont(UIConstants.BODY_FONT);
        articlesCountLabel.setForeground(UIConstants.SECONDARY_COLOR);
        
        totalLabel = new JLabel("Total: Q0.00");
        totalLabel.setFont(UIConstants.HEADER_FONT);
        totalLabel.setForeground(UIConstants.PRIMARY_COLOR);
        
        summaryPanel.add(articlesCountLabel);
        summaryPanel.add(Box.createHorizontalStrut(20));
        summaryPanel.add(totalLabel);
        
        panel.add(summaryPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    /**
     * Organiza los componentes en el layout
     */
    private void layoutModernComponents() {
        // Agregar componentes al panel principal
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Agregar scroll al panel izquierdo
        JScrollPane leftScrollPane = new JScrollPane(leftPanel);
        leftScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        leftScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        leftScrollPane.setPreferredSize(new Dimension(380, 1000));
        leftScrollPane.setMinimumSize(new Dimension(380, 800));
        leftScrollPane.getVerticalScrollBar().setUnitIncrement(16);
        
        // Configurar el viewport para que se ajuste correctamente
        leftScrollPane.getViewport().setScrollMode(JViewport.BLIT_SCROLL_MODE);
        leftScrollPane.setBorder(BorderFactory.createEmptyBorder());
        
        // Agregar paneles al contenido
        contentPanel.add(leftScrollPane, BorderLayout.WEST);
        contentPanel.add(rightPanel, BorderLayout.CENTER);
        
        mainPanel.add(contentPanel, BorderLayout.CENTER);
        
        // Agregar el panel principal al frame
        setContentPane(mainPanel);
        
        // Forzar la actualización del layout para asegurar que se vea todo el contenido
        SwingUtilities.invokeLater(() -> {
            leftPanel.revalidate();
            leftPanel.repaint();
            leftScrollPane.revalidate();
            leftScrollPane.repaint();
            
            // Forzar que se muestre todo el contenido
            leftScrollPane.getViewport().setViewPosition(new Point(0, 0));
            leftScrollPane.getVerticalScrollBar().setValue(0);
            
            // Asegurar que se vea todo el contenido
            leftPanel.setPreferredSize(new Dimension(350, 1000));
            leftPanel.revalidate();
        });
        
        // Layout fijo - siempre muestra las tres secciones
        
        // Agregar un listener para asegurar que se vea todo el contenido
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                SwingUtilities.invokeLater(() -> {
                    // Forzar que se muestre todo el contenido
                    leftScrollPane.getViewport().setViewPosition(new Point(0, 0));
                    leftPanel.revalidate();
                    leftPanel.repaint();
                    
                    // FORZAR tamaños fijos para todos los campos
                    articleComboBox.setPreferredSize(new Dimension(300, UIConstants.FIELD_HEIGHT));
                    departmentComboBox.setPreferredSize(new Dimension(300, UIConstants.FIELD_HEIGHT));
                    municipalityComboBox.setPreferredSize(new Dimension(300, UIConstants.FIELD_HEIGHT));
                    
                    // Forzar actualización
                    articleSelectionPanel.revalidate();
                    addressPanel.revalidate();
                    paymentPanel.revalidate();
                });
            }
        });
    }
    
    /**
     * Configura los manejadores de eventos
     */
    private void setupEventHandlers() {
        // Botón agregar artículo
        addArticleButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                agregarArticulo();
            }
        });
        
        // Botón guardar compra
        savePurchaseButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                guardarCompra();
            }
        });
        
        // Botón limpiar
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                limpiarFormulario();
            }
        });
        
        // Botón nueva compra
        newPurchaseButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                nuevaCompra();
            }
        });
        
        // Botón confirmar dirección
        confirmAddressButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                confirmarDireccion();
            }
        });
        
        // Botón confirmar pago
        confirmPaymentButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                confirmarPago();
            }
        });
    }
    
    /**
     * Configura la tabla
     */
    private void setupTable() {
        // Configurar renderer para centrar el contenido
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        
        // Aplicar renderer centrado a todas las columnas excepto la de acciones
        for (int i = 0; i < detailsTable.getColumnCount() - 1; i++) {
            detailsTable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
        
        // Configurar ancho de columnas
        detailsTable.getColumnModel().getColumn(0).setPreferredWidth(200); // Artículo
        detailsTable.getColumnModel().getColumn(1).setPreferredWidth(100); // Precio Unit.
        detailsTable.getColumnModel().getColumn(2).setPreferredWidth(80);  // Cantidad
        detailsTable.getColumnModel().getColumn(3).setPreferredWidth(100); // Subtotal
        detailsTable.getColumnModel().getColumn(4).setPreferredWidth(80);  // Acciones
        
        // Configurar estilos de encabezados
        for (int i = 0; i < detailsTable.getColumnCount(); i++) {
            detailsTable.getColumnModel().getColumn(i).setHeaderRenderer(new DefaultTableCellRenderer() {
                @Override
                public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, 
                                                             boolean hasFocus, int row, int column) {
                    JLabel label = new JLabel(value != null ? value.toString() : "");
                    label.setHorizontalAlignment(JLabel.CENTER);
                    label.setFont(UIConstants.BODY_FONT);
                    label.setForeground(UIConstants.PRIMARY_COLOR);
                    label.setBackground(UIConstants.BACKGROUND_COLOR);
                    label.setOpaque(true);
                    label.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
                    return label;
                }
            });
        }
        
        // Configurar colores de la tabla
        detailsTable.setShowGrid(true);
        detailsTable.setGridColor(UIConstants.BORDER_COLOR);
        detailsTable.setSelectionBackground(UIConstants.PRIMARY_COLOR);
        detailsTable.setSelectionForeground(Color.WHITE);
        
        // Configurar encabezados
        detailsTable.getTableHeader().setBackground(UIConstants.BACKGROUND_COLOR);
        detailsTable.getTableHeader().setForeground(UIConstants.PRIMARY_COLOR);
        detailsTable.getTableHeader().setFont(UIConstants.BODY_FONT);
        detailsTable.getTableHeader().setBorder(BorderFactory.createLineBorder(UIConstants.BORDER_COLOR));
        
        // El MouseListener ya está configurado en createPurchaseDetailsPanel
    }
    
    /**
     * Agrega un artículo a la lista
     */
    private void agregarArticulo() {
        try {
            // Validar campos
            if (!validarCamposArticulo()) {
                return;
            }
            
            // Obtener artículo seleccionado
            Articulo articulo = (Articulo) articleComboBox.getSelectedItem();
            if (articulo == null) {
                mostrarMensaje("Debe seleccionar un artículo", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Obtener cantidad
            int cantidad = Integer.parseInt(quantityField.getText().trim());
            if (cantidad <= 0) {
                mostrarMensaje("La cantidad debe ser mayor a 0", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Crear detalle de compra
            DetalleCompra detalle = new DetalleCompra(articulo, cantidad);
            tableModel.agregarDetalle(detalle);
            
            // Limpiar campo de cantidad
            quantityField.setText("");
            
            // Actualizar resumen
            actualizarResumen();
            
            mostrarMensaje("Artículo agregado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (NumberFormatException e) {
            mostrarMensaje("La cantidad debe ser un número válido", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            mostrarMensaje(UIConstants.ERROR_MESSAGE, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Valida los campos del artículo
     */
    private boolean validarCamposArticulo() {
        if (articleComboBox.getSelectedItem() == null) {
            mostrarMensaje("Debe seleccionar un artículo", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (quantityField.getText().trim().isEmpty()) {
            mostrarMensaje("Debe ingresar una cantidad", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        return true;
    }
    
    /**
     * Elimina un artículo de la lista
     */
    private void eliminarArticulo(int row) {
        int confirmacion = JOptionPane.showOptionDialog(
            this,
            UIConstants.DELETE_CONFIRMATION,
            "Confirmar eliminación",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            new String[]{"Sí", "No"},
            "No"
        );
        
        if (confirmacion == 0) {
            tableModel.eliminarDetalle(row);
            actualizarResumen();
            mostrarMensaje("Artículo eliminado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    /**
     * Guarda la compra
     */
    private void guardarCompra() {
        try {
            // Validar que haya artículos
            if (tableModel.getRowCount() <= 0) {
                mostrarMensaje(UIConstants.NO_ARTICULOS, "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Validar que hay pagos registrados
            if (compraActual.getPagos().isEmpty()) {
                mostrarMensaje("Debe registrar al menos un pago antes de guardar", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Validar campos de dirección confirmada
            if (!validarCamposCompra()) {
                return;
            }
            
            // Crear dirección con datos confirmados
            // Usar los nombres reales de departamento y municipio
            String departamento = (String) departmentComboBox.getSelectedItem();
            String municipio = (String) municipalityComboBox.getSelectedItem();
            String direccion = addressField.getText().trim();
            
            // Crear dirección usando los nombres reales
            Direccion dir = new Direccion(municipio, departamento, direccion);
            
            // Usar la compra actual con todos sus pagos registrados
            compraActual.setDireccion(dir);
            
            // Agregar detalles a la compra actual
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                DetalleCompra detalle = tableModel.getDetalleAt(i);
                compraActual.agregarDetalle(detalle);
            }
            
            // Guardar compra
            if (CompraManager.agregarCompra(compraActual)) {
                mostrarMensaje(UIConstants.COMPRA_SUCCESS, "Éxito", JOptionPane.INFORMATION_MESSAGE);
                nuevaCompra();
            } else {
                mostrarMensaje("Error al guardar la compra", "Error", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (NumberFormatException e) {
            mostrarMensaje("Los campos de monto y códigos deben ser números", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            mostrarMensaje(e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    /**
     * Valida los campos de la compra
     */
    private boolean validarCamposCompra() {
        if (departmentComboBox.getSelectedIndex() <= 0) {
            mostrarMensaje("Debe seleccionar un departamento", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (municipalityComboBox.getSelectedIndex() <= 0) {
            mostrarMensaje("Debe seleccionar un municipio", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (addressField.getText().trim().isEmpty()) {
            mostrarMensaje("Debe ingresar una dirección", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        return true;
    }
    
    /**
     * Limpia el formulario
     */
    private void limpiarFormulario() {
        quantityField.setText("");
        addressField.setText("");
        paymentAmountField.setText("");
        departmentComboBox.setSelectedIndex(0);
        municipalityComboBox.setSelectedIndex(0);
        articleComboBox.setSelectedIndex(0);
        
        // Limpiar pagos de la compra actual
        if (compraActual != null) {
            compraActual.setPagos(new ArrayList<>());
        }
        
        // Resetear resumen de dirección
        departmentLabel.setText("Departamento: No seleccionado");
        municipalityLabel.setText("Municipio: No seleccionado");
        addressLabel.setText("Dirección: No ingresada");
        
        // Actualizar resumen después de limpiar
        actualizarResumen();
    }
    
    /**
     * Inicia una nueva compra
     */
    private void nuevaCompra() {
        // Limpiar formulario
        limpiarFormulario();
        
        // Limpiar tabla
        tableModel.limpiarDetalles();
        
        // Crear nueva compra
        compraActual = new Compra();
        
        // Resetear estado de dirección
        direccionConfirmada = false;
        
        // Actualizar resumen
        actualizarResumen();
        
        mostrarMensaje("Nueva compra iniciada", "Información", JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Actualiza el resumen de la compra
     */
    private void actualizarResumen() {
        int articulos = tableModel.getRowCount();
        String total = tableModel.getTotalFormateado();
        
        articlesCountLabel.setText("Artículos: " + articulos);
        totalLabel.setText("Total: " + total);
        
        // Actualizar resumen de pagos cuando cambian los artículos
        actualizarResumenPagos();
        
        // Validar botón de guardar
        validarBotonGuardar();
    }
    
    /**
     * Actualiza el resumen de pagos
     */
    private void actualizarResumenPagos() {
        if (compraActual != null) {
            int cantidadPagos = compraActual.getPagos().size();
            float totalPagado = compraActual.getTotalPagado();
            
            // Calcular el saldo pendiente basado en el total actual de la tabla
            float totalCompra = tableModel.getTotal();
            float saldoPendiente = Math.max(0, totalCompra - totalPagado);
            
            pagosCountLabel.setText("Pagos realizados: " + cantidadPagos);
            totalPagadoLabel.setText("Total Pagado: Q" + String.format("%,.2f", totalPagado));
            saldoPendienteLabel.setText("Saldo Pendiente: Q" + String.format("%,.2f", saldoPendiente));
        } else {
            pagosCountLabel.setText("Pagos realizados: 0");
            totalPagadoLabel.setText("Total Pagado: Q0.00");
            saldoPendienteLabel.setText("Saldo Pendiente: Q0.00");
        }
        
        // Validar botón de guardar
        validarBotonGuardar();
    }
    
    /**
     * Actualiza los municipios basándose en el departamento seleccionado
     */
    private void actualizarMunicipios(String departamento) {
        // Limpiar selección actual
        municipalityComboBox.removeAllItems();
        
        // Cargar municipios del departamento seleccionado
        String[] municipios = GuatemalaData.getMunicipiosArray(departamento);
        for (String municipio : municipios) {
            municipalityComboBox.addItem(municipio);
        }
        
        // Asegurar que esté en el primer elemento (Seleccione municipio...)
        municipalityComboBox.setSelectedIndex(0);
    }
    
    /**
     * Actualiza el resumen de dirección
     */
    private void actualizarResumenDireccion() {
        // Verificar si se ha seleccionado algo diferente al primer elemento (índice 0)
        String departamento = "No seleccionado";
        if (departmentComboBox.getSelectedIndex() > 0) {
            departamento = departmentComboBox.getSelectedItem().toString();
        }
        
        String municipio = "No seleccionado";
        if (municipalityComboBox.getSelectedIndex() > 0) {
            municipio = municipalityComboBox.getSelectedItem().toString();
        }
        
        String direccion = addressField.getText().trim().isEmpty() ? 
            "No ingresada" : addressField.getText().trim();
        
        departmentLabel.setText("Departamento: " + departamento);
        municipalityLabel.setText("Municipio: " + municipio);
        addressLabel.setText("Dirección: " + direccion);
        
        // Validar si se puede guardar la compra
        validarBotonGuardar();
    }
    
    /**
     * Valida si se puede habilitar el botón de guardar compra
     */
    private void validarBotonGuardar() {
        boolean tieneArticulos = tableModel.getRowCount() > 0;
        boolean tieneDireccionConfirmada = direccionConfirmada;
        boolean tienePagos = compraActual != null && compraActual.getPagos().size() > 0;
        
        // Solo habilitar si el saldo pendiente es 0 (compra completamente pagada)
        float saldoPendiente = 0;
        if (tieneArticulos && tienePagos) {
            float totalCompra = tableModel.getTotal();
            float totalPagado = compraActual.getTotalPagado();
            saldoPendiente = Math.max(0, totalCompra - totalPagado);
        }
        
        boolean saldoCompletado = saldoPendiente <= 0.01; // Tolerancia para errores de punto flotante
        
        savePurchaseButton.setEnabled(tieneArticulos && tieneDireccionConfirmada && tienePagos && saldoCompletado);
    }
    
    /**
     * Muestra un mensaje al usuario
     */
    private void mostrarMensaje(String mensaje, String titulo, int tipo) {
        JOptionPane.showMessageDialog(this, mensaje, titulo, tipo);
    }
    
    /**
     * Confirma la dirección ingresada
     */
    private void confirmarDireccion() {
        if (validarCamposDireccion()) {
            // Marcar dirección como confirmada
            direccionConfirmada = true;
            // Actualizar el resumen de dirección
            actualizarResumenDireccion();
            // Validar botón de guardar
            validarBotonGuardar();
            mostrarMensaje("Dirección confirmada exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    /**
     * Confirma la información de pago
     */
    private void confirmarPago() {
        if (validarCamposPago()) {
            // Crear pago con UUID automático
            int montoPago = getAmountValue(paymentAmountField);
            String idPago = UUID.randomUUID().toString();
            
            // Validar que el monto no sea mayor al total de la compra
            float totalCompra = tableModel.getTotal();
            float totalPagado = compraActual.getTotalPagado();
            float saldoPendiente = totalCompra - totalPagado;
            
            if (montoPago > saldoPendiente) {
                mostrarMensaje("El monto no puede ser mayor al saldo pendiente: Q" + 
                              String.format("%,.2f", saldoPendiente), "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (montoPago <= 0) {
                mostrarMensaje("El monto debe ser mayor a 0", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Agregar pago a la compra actual
            Pago pago = new Pago(montoPago, idPago);
            compraActual.agregarPago(pago);
            
            // Limpiar campo de monto
            paymentAmountField.setText("");
            
            // Actualizar resumen
            actualizarResumen();
            
            mostrarMensaje("Pago de Q" + String.format("%,d", montoPago) + " registrado exitosamente.", 
                          "Éxito", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    /**
     * Valida los campos de dirección
     */
    private boolean validarCamposDireccion() {
        if (departmentComboBox.getSelectedIndex() <= 0) {
            mostrarMensaje("Debe seleccionar un departamento", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (municipalityComboBox.getSelectedIndex() <= 0) {
            mostrarMensaje("Debe seleccionar un municipio", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (addressField.getText().trim().isEmpty()) {
            mostrarMensaje("Debe ingresar una dirección", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        return true;
    }
    
    /**
     * Valida los campos de pago
     */
    private boolean validarCamposPago() {
        if (paymentAmountField.getText().trim().isEmpty()) {
            mostrarMensaje("Debe ingresar un monto de pago", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        try {
            double monto = getAmountValue(paymentAmountField);
            if (monto <= 0) {
                mostrarMensaje("El monto debe ser mayor a 0", "Error", JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (NumberFormatException e) {
            mostrarMensaje("El monto debe ser un número válido", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        return true;
    }
    
    /**
     * Crea un campo de texto estilizado
     */
    private JTextField createStyledTextField(String placeholder) {
        JTextField field = new JTextField();
        field.setPreferredSize(new Dimension(300, UIConstants.FIELD_HEIGHT));
        field.setFont(UIConstants.BODY_FONT);
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIConstants.BORDER_COLOR),
            new EmptyBorder(5, 10, 5, 10)
        ));
        return field;
    }
    
    /**
     * Crea un campo de texto que solo acepta números
     */
    private JTextField createNumericTextField(String placeholder) {
        JTextField field = new JTextField();
        field.setPreferredSize(new Dimension(300, UIConstants.FIELD_HEIGHT));
        field.setFont(UIConstants.BODY_FONT);
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UIConstants.BORDER_COLOR),
            new EmptyBorder(5, 10, 5, 10)
        ));
        
        // Aplicar filtro numérico
        ((AbstractDocument) field.getDocument()).setDocumentFilter(new NumericDocumentFilter());
        
        return field;
    }
    
    /**
     * Filtro para permitir solo números en campos de texto
     */
    private class NumericDocumentFilter extends DocumentFilter {
        @Override
        public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr)
                throws BadLocationException {
            if (string != null && string.matches("\\d*")) {
                super.insertString(fb, offset, string, attr);
            }
        }

        @Override
        public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs)
                throws BadLocationException {
            if (text != null && text.matches("\\d*")) {
                super.replace(fb, offset, length, text, attrs);
            }
        }
    }
    
    /**
     * Crea un botón estilizado
     */
    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(UIConstants.BUTTON_WIDTH, UIConstants.BUTTON_HEIGHT));
        button.setFont(UIConstants.BODY_FONT);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        
        // Permitir que los colores personalizados se apliquen correctamente
        button.setUI(new javax.swing.plaf.basic.BasicButtonUI());
        
        return button;
    }
    
    /**
     * Obtiene el valor numérico de un campo de monto (remueve comas)
     */
    private int getAmountValue(JTextField amountField) {
        String text = amountField.getText().trim();
        if (text.isEmpty()) return 0;
        try {
            return Integer.parseInt(text.replaceAll("[^0-9]", ""));
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    /**
     * Renderer personalizado para la columna de acciones
     */
    private class ActionButtonRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, 
                                                     boolean hasFocus, int row, int column) {
            JButton button = new JButton("Eliminar");
            
            // FORZAR AGRESIVAMENTE que SIEMPRE se vea rojo
            button.setBackground(UIConstants.DANGER_COLOR);
            button.setForeground(Color.WHITE);
            button.setFocusPainted(false);
            button.setBorderPainted(false);
            button.setOpaque(true);
            
            // Borde rojo oscuro para efecto 3D
            button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UIConstants.DANGER_COLOR.darker(), 1),
                BorderFactory.createEmptyBorder(4, 8, 4, 8)
            ));
            
            button.setPreferredSize(new Dimension(80, 30));
            button.setFont(UIConstants.BODY_FONT);
            
            // CRÍTICO: Deshabilitar TODOS los efectos visuales
            button.setSelected(false);
            button.setRolloverEnabled(false);
            button.setEnabled(true);
            button.setVisible(true);
            
            // FORZAR el color después de todo
            button.setBackground(UIConstants.DANGER_COLOR);
            button.setForeground(Color.WHITE);
            
            return button;
        }
    }

    /**
     * Configura el renderer personalizado para los combos para evitar elementos deshabilitados
     */
    private void configurarRendererCombo(JComboBox<String> combo) {
        combo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, 
                                                        boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                setEnabled(true); // Asegurar que todos los elementos estén habilitados
                return this;
            }
        });
    }
    
    /**
     * Método main para ejecutar la aplicación
     */
    public static void main(String args[]) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new PurchaseFrame().setVisible(true);
            }
        });
    }
}
