# 🛒 Sistema de Gestión de Compras - UMG

![Java](https://img.shields.io/badge/Java-17+-orange?style=for-the-badge&logo=java)
![Swing](https://img.shields.io/badge/GUI-Swing-blue?style=for-the-badge&logo=java)
![NetBeans](https://img.shields.io/badge/IDE-NetBeans-green?style=for-the-badge&logo=apachenetbeanside)
![Status](https://img.shields.io/badge/Status-Completado-success?style=for-the-badge)

## 📋 Descripción del Proyecto

Sistema de gestión de compras desarrollado en Java con interfaz gráfica Swing que permite registrar artículos, cantidades, direcciones de entrega y datos de pago bancario. El proyecto implementa conceptos de programación orientada a objetos con una interfaz moderna y profesional, siguiendo el patrón de diseño MVC.

## 👨‍💻 Información del Desarrollador

**Desarrollado por:** Rodrigo Gerardo Cárdenas Monroy  
**Carné:** 9490-23-25128  
**Clase:** Programación II  
**Proyecto:** Sistema de Gestión de Compras  
**Universidad:** Mariano Gálvez de Guatemala  
**GitHub:** [@rcardenas-2020166](https://github.com/rcardenas-2020166)

## ✨ Características Principales

### 🎯 Funcionalidades Core
- **Selección de Artículos**: Dropdown con artículos disponibles y precios
- **Gestión de Cantidades**: Control de cantidades por artículo
- **Dirección de Entrega**: Campos para departamento, municipio y dirección específica
- **Información de Pago**: Monto y ID de transacción bancaria
- **Lista de Compras**: Tabla con detalles, precios unitarios y subtotales
- **Cálculo Automático**: Total de la compra y conteo de artículos

### 🎨 Experiencia de Usuario
- **Interfaz Intuitiva**: Flujo lógico de selección → agregar → completar → guardar
- **Validaciones en Tiempo Real**: Verificación de campos obligatorios y formatos
- **Feedback Visual**: Mensajes de confirmación y resumen de compra
- **Diseño Responsivo**: Adaptación automática a diferentes tamaños de pantalla

### 🔄 Gestión de Estados
- **Flujo de Compra**: Seleccionar → Agregar a Lista → Completar Datos → Guardar
- **Persistencia de Datos**: Compras mantenidas en memoria durante la sesión
- **Manejo de Errores**: Validaciones robustas y mensajes informativos

## 🛠️ Tecnologías Utilizadas

| Tecnología | Versión | Propósito |
|------------|---------|-----------|
| **Java** | 17+ | Lenguaje de programación principal |
| **Swing** | Built-in | Framework de interfaz gráfica |
| **GridBagLayout** | Built-in | Sistema de layout responsivo |
| **BorderLayout** | Built-in | Organización de paneles principales |
| **JTable** | Built-in | Tabla de detalles de compra |
| **JComboBox** | Built-in | Selección de artículos y códigos |
| **NetBeans** | 12+ | Entorno de desarrollo integrado |

## 🏗️ Arquitectura del Proyecto

```
GestionCompras/
├── src/
│   └── edu/gt/rodrigocardenas/umg/
│       ├── models/
│       │   ├── Articulo.java           # Modelo de artículo con precio
│       │   ├── Compra.java             # Modelo principal de compra
│       │   ├── DetalleCompra.java      # Artículo individual en compra
│       │   ├── Direccion.java          # Información de dirección
│       │   └── Pago.java               # Información de pago bancario
│       ├── gui/frames/
│       │   └── PurchaseFrame.java      # Interfaz gráfica principal
│       ├── utils/
│       │   ├── ArticuloManager.java    # Gestor de artículos disponibles
│       │   ├── CompraManager.java      # Gestor de compras realizadas
│       │   ├── DetalleCompraTableModel.java # Modelo de tabla personalizado
│       │   └── UIConstants.java        # Constantes de interfaz
│       └── Main.java                   # Punto de entrada
├── nbproject/                           # Configuración NetBeans
└── README.md                            # Este archivo
```

## 🚀 Instalación y Ejecución

### Prerrequisitos
- **Java JDK 17 o superior**
- **NetBeans IDE 12+ (recomendado)**
- **Sistema operativo**: Windows, macOS, o Linux

### Pasos de Instalación

1. **Clonar el repositorio**
   ```bash
   git clone https://github.com/rcardenas-2020166/GestionCompras.git
   cd GestionCompras
   ```

2. **Abrir en NetBeans**
   - Abrir NetBeans IDE
   - File → Open Project
   - Seleccionar la carpeta `GestionCompras`

3. **Compilar y ejecutar**
   ```bash
   # Desde línea de comandos
   javac -d build src/edu/gt/rodrigocardenas/umg/**/*.java
   java -cp build edu.gt.rodrigocardenas.umg.Main
   ```

   O usar el botón **Run** en NetBeans

## 📱 Guía de Uso

### 1. Seleccionar y Agregar Artículos
- **Seleccionar Artículo**: Use el dropdown para elegir el artículo deseado
- **Ingresar Cantidad**: Escriba la cantidad en el campo correspondiente
- **Agregar a Lista**: Haga clic en **"Agregar a Lista"**
- El artículo aparecerá en la tabla de detalles con precio unitario y subtotal

### 2. Completar Información de Entrega
- **Departamento**: Seleccione el código del departamento (1-22)
- **Municipio**: Seleccione el código del municipio (1-22)
- **Dirección**: Escriba la dirección completa de entrega

### 3. Información de Pago
- **Monto de Pago**: Ingrese el monto total a pagar
- **ID de Pago**: Ingrese el identificador de la transacción bancaria

### 4. Guardar la Compra
- **Verificar Detalles**: Revise la tabla de artículos y total
- **Guardar Compra**: Haga clic en **"Guardar Compra"**
- **Confirmación**: La compra se registrará exitosamente

### 5. Gestión de la Lista
- **Eliminar Artículos**: Haga clic en **"Eliminar"** en la fila deseada
- **Limpiar Formulario**: Use **"Limpiar"** para vaciar todos los campos
- **Nueva Compra**: Use **"Nueva Compra"** para iniciar una nueva transacción

## 🎨 Características de Diseño

### Paleta de Colores
- **Azul Principal**: `#1E88E5` - Títulos y encabezados
- **Verde Éxito**: `#28B463` - Botón agregar artículo
- **Azul Información**: `#17A2B8` - Botón nueva compra
- **Naranja Advertencia**: `#FF9800` - Botones de acción
- **Rojo Peligro**: `#F44336` - Botón eliminar
- **Gris Secundario**: `#6C757D` - Botón limpiar
- **Fondo Suave**: `#F8F9FA` - Área de contenido

### Tipografía
- **Fuente Principal**: Segoe UI
- **Títulos**: Bold 28px
- **Subtítulos**: Bold 20px
- **Encabezados**: Bold 16px
- **Cuerpo**: Regular 14px
- **Resumen**: Bold 16px

## 🔧 Funcionalidades Técnicas

### Validaciones Implementadas
```java
// Validación de campos obligatorios
if (articulo == null) {
    throw new IllegalArgumentException("Debe seleccionar un artículo");
}

// Validación de cantidad
if (cantidad <= 0) {
    throw new IllegalArgumentException("La cantidad debe ser mayor a 0");
}

// Validación de códigos numéricos
if (departamento <= 0 || municipio <= 0) {
    throw new IllegalArgumentException("Los códigos deben ser mayores a 0");
}
```

### Patrones de Diseño Implementados
- **MVC (Model-View-Controller)**: Separación clara de responsabilidades
- **Singleton**: Gestores como instancias únicas
- **Observer**: Actualización automática de la tabla y resumen
- **Factory**: Creación de componentes de interfaz

### Responsive Design
```java
// Adaptación automática del layout
if (width < 900) {
    contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
} else {
    contentPanel.setLayout(new BorderLayout(PADDING, PADDING));
}
```

## 🧪 Testing

El proyecto incluye validaciones automáticas:
- Selección obligatoria de artículo
- Cantidad válida (mayor a 0)
- Códigos de departamento y municipio válidos
- Dirección obligatoria
- Monto de pago válido
- ID de pago obligatorio
- Al menos un artículo en la compra

## 📊 Estadísticas del Proyecto

- **Líneas de código**: ~900
- **Clases principales**: 8
- **Componentes Swing**: 25+
- **Tiempo de desarrollo**: 1 semana
- **Patrones implementados**: MVC, Observer, Singleton

## 🔮 Funcionalidades Futuras

- **Persistencia de datos**: Guardar compras en archivo o base de datos
- **Historial de compras**: Visualizar compras anteriores
- **Reportes**: Generar reportes de ventas y estadísticas
- **Gestión de inventario**: Control de stock de artículos
- **Múltiples métodos de pago**: Tarjeta, efectivo, transferencia
- **Descuentos y promociones**: Sistema de cupones y ofertas

## 📝 Licencia

Este proyecto es desarrollado con fines educativos para la Universidad Mariano Gálvez de Guatemala.

## 🤝 Contribuciones

Las contribuciones son bienvenidas. Para cambios importantes:
1. Fork el proyecto
2. Cree una rama para su feature (`git checkout -b feature/AmazingFeature`)
3. Commit sus cambios (`git commit -m 'Add some AmazingFeature'`)
4. Push a la rama (`git push origin feature/AmazingFeature`)
5. Abra un Pull Request

## 📞 Contacto

**Desarrollador:** Rodrigo Gerardo Cárdenas Monroy  
**Correo:** rodrigo.cardenas@umg.edu.gt  
**GitHub:** [@rcardenas-2020166](https://github.com/rcardenas-2020166)

---

⭐ **¿Te gustó el proyecto? ¡Dale una estrella en GitHub!**

---

