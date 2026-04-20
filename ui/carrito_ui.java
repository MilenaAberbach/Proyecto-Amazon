package ui;

import DAOs.ProductoDAO;
import model.*;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.*;
import java.util.List;

public class CarritoComprasUI extends JFrame {
    private JPanel mainPanel;
    private JTable tableProductos, tableCarrito;
    private DefaultTableModel tableModelProductos, tableModelCarrito;
    private ProductoDAO productoDAO;
    private List<ItemCarrito> itemsCarrito;
    
    private JTextField txtBuscar, txtCantidad;
    private JLabel lblSubtotal, lblImpuesto, lblTotal;
    
    public CarritoComprasUI() {
        productoDAO = new ProductoDAO();
        itemsCarrito = new ArrayList<>();
        
        setTitle("Carrito de Compras");
        setSize(1000, 750);
        setLocationRelativeTo(null);
        
        initComponents();
        cargarProductos();
    }
    
    private void initComponents() {
        mainPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        mainPanel.setBackground(new Color(236, 240, 241));
        
        JLabel titleLabel = new JLabel("🛒 CARRITO DE COMPRAS");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setPreferredSize(new Dimension(950, 40));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(titleLabel);
        
        // Panel de búsqueda
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        searchPanel.setPreferredSize(new Dimension(950, 50));
        searchPanel.setBackground(Color.WHITE);
        
        searchPanel.add(new JLabel("Buscar Producto:"));
        txtBuscar = new JTextField(30);
        searchPanel.add(txtBuscar);
        
        JButton btnBuscar = new JButton("Buscar");
        btnBuscar.setBackground(new Color(52, 152, 219));
        btnBuscar.setForeground(Color.WHITE);
        btnBuscar.setFocusPainted(false);
        btnBuscar.addActionListener(e -> buscarProducto());
        searchPanel.add(btnBuscar);
        
        JButton btnMostrarTodos = new JButton("Mostrar Todos");
        btnMostrarTodos.setBackground(new Color(149, 165, 166));
        btnMostrarTodos.setForeground(Color.WHITE);
        btnMostrarTodos.setFocusPainted(false);
        btnMostrarTodos.addActionListener(e -> cargarProductos());
        searchPanel.add(btnMostrarTodos);
        
        mainPanel.add(searchPanel);
        
        // Tabla de productos disponibles
        String[] columnsProductos = {"SKU", "Nombre", "Precio", "Stock Disponible"};
        tableModelProductos = new DefaultTableModel(columnsProductos, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tableProductos = new JTable(tableModelProductos);
        tableProductos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane scrollProductos = new JScrollPane(tableProductos);
        scrollProductos.setPreferredSize(new Dimension(950, 200));
        scrollProductos.setBorder(BorderFactory.createTitledBorder("Productos Disponibles"));
        mainPanel.add(scrollProductos);
        
        // Panel de agregar al carrito
        JPanel addPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        addPanel.setPreferredSize(new Dimension(950, 50));
        addPanel.setBackground(Color.WHITE);
        
        addPanel.add(new JLabel("Cantidad:"));
        txtCantidad = new JTextField(5);
        txtCantidad.setText("1");
        addPanel.add(txtCantidad);
        
        JButton btnAgregarCarrito = new JButton("Agregar al Carrito 🛒");
        btnAgregarCarrito.setPreferredSize(new Dimension(180, 35));
        btnAgregarCarrito.setBackground(new Color(46, 204, 113));
        btnAgregarCarrito.setForeground(Color.WHITE);
        btnAgregarCarrito.setFont(new Font("Arial", Font.BOLD, 12));
        btnAgregarCarrito.setFocusPainted(false);
        btnAgregarCarrito.addActionListener(e -> agregarAlCarrito());
        addPanel.add(btnAgregarCarrito);
        
        mainPanel.add(addPanel);
        
        // Tabla del carrito
        String[] columnsCarrito = {"Producto", "Precio Unit.", "Cantidad", "Subtotal"};
        tableModelCarrito = new DefaultTableModel(columnsCarrito, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        tableCarrito = new JTable(tableModelCarrito);
        tableCarrito.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane scrollCarrito = new JScrollPane(tableCarrito);
        scrollCarrito.setPreferredSize(new Dimension(950, 180));
        scrollCarrito.setBorder(BorderFactory.createTitledBorder("Mi Carrito"));
        mainPanel.add(scrollCarrito);
        
        // Panel de botones del carrito
        JPanel carritoButtonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        carritoButtonPanel.setPreferredSize(new Dimension(950, 50));
        
        JButton btnEliminarItem = new JButton("Eliminar Item");
        btnEliminarItem.setBackground(new Color(231, 76, 60));
        btnEliminarItem.setForeground(Color.WHITE);
        btnEliminarItem.setFocusPainted(false);
        btnEliminarItem.addActionListener(e -> eliminarDelCarrito());
        
        JButton btnVaciarCarrito = new JButton("Vaciar Carrito");
        btnVaciarCarrito.setBackground(new Color(149, 165, 166));
        btnVaciarCarrito.setForeground(Color.WHITE);
        btnVaciarCarrito.setFocusPainted(false);
        btnVaciarCarrito.addActionListener(e -> vaciarCarrito());
        
        JButton btnFinalizarCompra = new JButton("Finalizar Compra 💳");
        btnFinalizarCompra.setPreferredSize(new Dimension(180, 35));
        btnFinalizarCompra.setBackground(new Color(241, 196, 15));
        btnFinalizarCompra.setForeground(Color.WHITE);
        btnFinalizarCompra.setFont(new Font("Arial", Font.BOLD, 12));
        btnFinalizarCompra.setFocusPainted(false);
        btnFinalizarCompra.addActionListener(e -> finalizarCompra());
        
        carritoButtonPanel.add(btnEliminarItem);
        carritoButtonPanel.add(btnVaciarCarrito);
        carritoButtonPanel.add(btnFinalizarCompra);
        
        mainPanel.add(carritoButtonPanel);
        
        // Panel de totales
        JPanel totalesPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 10));
        totalesPanel.setPreferredSize(new Dimension(950, 80));
        totalesPanel.setBackground(Color.WHITE);
        totalesPanel.setBorder(BorderFactory.createLineBorder(new Color(52, 152, 219), 2));
        
        JPanel labelPanel = new JPanel(new GridLayout(3, 2, 10, 5));
        labelPanel.setBackground(Color.WHITE);
        
        labelPanel.add(createLabelBold("Subtotal:"));
        lblSubtotal = new JLabel("$0.00");
        lblSubtotal.setFont(new Font("Arial", Font.PLAIN, 14));
        labelPanel.add(lblSubtotal);
        
        labelPanel.add(createLabelBold("Impuesto (21%):"));
        lblImpuesto = new JLabel("$0.00");
        lblImpuesto.setFont(new Font("Arial", Font.PLAIN, 14));
        labelPanel.add(lblImpuesto);
        
        labelPanel.add(createLabelBold("TOTAL:"));
        lblTotal = new JLabel("$0.00");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 16));
        lblTotal.setForeground(new Color(46, 204, 113));
        labelPanel.add(lblTotal);
        
        totalesPanel.add(labelPanel);
        mainPanel.add(totalesPanel);
        
        add(mainPanel);
    }
    
    private JLabel createLabelBold(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        return label;
    }
    
    private void cargarProductos() {
        tableModelProductos.setRowCount(0);
        List<Producto> productos = productoDAO.listarTodos();
        for (Producto p : productos) {
            tableModelProductos.addRow(new Object[]{
                p.getSku(),
                p.getNombre(),
                "$" + p.getPrecio(),
                p.getStock()
            });
        }
    }
    
    private void buscarProducto() {
        String nombre = txtBuscar.getText();
        if (nombre.isEmpty()) {
            cargarProductos();
            return;
        }
        
        tableModelProductos.setRowCount(0);
        List<Producto> productos = productoDAO.buscarPorNombre(nombre);
        for (Producto p : productos) {
            tableModelProductos.addRow(new Object[]{
                p.getSku(),
                p.getNombre(),
                "$" + p.getPrecio(),
                p.getStock()
            });
        }
    }
    
    private void agregarAlCarrito() {
        int row = tableProductos.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            int cantidad = Integer.parseInt(txtCantidad.getText());
            if (cantidad <= 0) {
                JOptionPane.showMessageDialog(this, "La cantidad debe ser mayor a 0", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            String sku = tableProductos.getValueAt(row, 0).toString();
            Producto producto = productoDAO.buscarPorSku(sku);
            
            if (producto == null) {
                JOptionPane.showMessageDialog(this, "Producto no encontrado", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (cantidad > producto.getStock()) {
                JOptionPane.showMessageDialog(this, "Stock insuficiente. Disponible: " + producto.getStock(), "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Verificar si ya está en el carrito
            boolean encontrado = false;
            for (ItemCarrito item : itemsCarrito) {
                if (item.getProducto().getSku().equals(sku)) {
                    item.setCantidad(item.getCantidad() + cantidad);
                    encontrado = true;
                    break;
                }
            }
            
            if (!encontrado) {
                ItemCarrito nuevoItem = new ItemCarrito(producto, cantidad);
                itemsCarrito.add(nuevoItem);
            }
            
            actualizarCarrito();
            txtCantidad.setText("1");
            JOptionPane.showMessageDialog(this, "Producto agregado al carrito");
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Cantidad inválida", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void eliminarDelCarrito() {
        int row = tableCarrito.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un item del carrito", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        itemsCarrito.remove(row);
        actualizarCarrito();
    }
    
    private void vaciarCarrito() {
        if (itemsCarrito.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El carrito ya está vacío", "Información", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, "¿Está seguro de vaciar el carrito?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            itemsCarrito.clear();
            actualizarCarrito();
        }
    }
    
    private void actualizarCarrito() {
        tableModelCarrito.setRowCount(0);
        double subtotal = 0.0;
        
        for (ItemCarrito item : itemsCarrito) {
            double itemSubtotal = item.calcularSubtotal();
            subtotal += itemSubtotal;
            
            tableModelCarrito.addRow(new Object[]{
                item.getProducto().getNombre(),
                "$" + item.getPrecioUnitario(),
                item.getCantidad(),
                "$" + itemSubtotal
            });
        }
        
        double impuesto = subtotal * 0.21;
        double total = subtotal + impuesto;
        
        lblSubtotal.setText("$" + String.format("%.2f", subtotal));
        lblImpuesto.setText("$" + String.format("%.2f", impuesto));
        lblTotal.setText("$" + String.format("%.2f", total));
    }
    
    private void finalizarCompra() {
        if (itemsCarrito.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El carrito está vacío", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Crear dirección de ejemplo
        Direccion direccion = new Direccion("Av. Corrientes", 1234, "Buenos Aires", "CABA", "Argentina", "C1043");
        
        // Crear pedido
        Pedido pedido = new Pedido(new Date(), direccion);
        for (ItemCarrito item : itemsCarrito) {
            pedido.agregarItem(item);
        }
        pedido.calcularTotalPedido();
        
        JOptionPane.showMessageDialog(this, 
            "Compra finalizada exitosamente!\n\n" +
            "Total: $" + String.format("%.2f", pedido.getTotal()) + "\n" +
            "Estado: " + pedido.getEstado(),
            "Compra Exitosa", 
            JOptionPane.INFORMATION_MESSAGE);
        
        itemsCarrito.clear();
        actualizarCarrito();
    }
}
