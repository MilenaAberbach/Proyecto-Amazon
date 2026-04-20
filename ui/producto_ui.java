package ui;

import DAOs.ProductoDAO;
import model.Producto;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.List;

public class ProductoUI extends JFrame {
    private ProductoDAO productoDAO;
    private JPanel mainPanel;
    private JTable table;
    private DefaultTableModel tableModel;
    
    private JTextField txtSku, txtNombre, txtPrecio, txtStock, txtDescripcion;
    
    public ProductoUI() {
        productoDAO = new ProductoDAO();
        setTitle("Gestión de Productos");
        setSize(950, 700);
        setLocationRelativeTo(null);
        
        initComponents();
        cargarProductos();
    }
    
    private void initComponents() {
        mainPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        mainPanel.setBackground(new Color(236, 240, 241));
        
        JLabel titleLabel = new JLabel("GESTIÓN DE PRODUCTOS");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setPreferredSize(new Dimension(900, 40));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(titleLabel);
        
        // Panel de formulario
        JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        formPanel.setPreferredSize(new Dimension(900, 130));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createTitledBorder("Datos del Producto"));
        
        txtSku = new JTextField(15);
        txtNombre = new JTextField(25);
        txtPrecio = new JTextField(10);
        txtStock = new JTextField(10);
        txtDescripcion = new JTextField(40);
        
        formPanel.add(new JLabel("SKU:"));
        formPanel.add(txtSku);
        formPanel.add(new JLabel("Nombre:"));
        formPanel.add(txtNombre);
        formPanel.add(new JLabel("Precio:"));
        formPanel.add(txtPrecio);
        formPanel.add(new JLabel("Stock:"));
        formPanel.add(txtStock);
        formPanel.add(new JLabel("Descripción:"));
        formPanel.add(txtDescripcion);
        
        mainPanel.add(formPanel);
        
        // Botones
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        buttonPanel.setPreferredSize(new Dimension(900, 60));
        
        JButton btnAgregar = createButton("Agregar", new Color(46, 204, 113));
        JButton btnActualizar = createButton("Actualizar", new Color(52, 152, 219));
        JButton btnEliminar = createButton("Eliminar", new Color(231, 76, 60));
        JButton btnLimpiar = createButton("Limpiar", new Color(149, 165, 166));
        JButton btnBuscarSku = createButton("Buscar por SKU", new Color(241, 196, 15));
        JButton btnBuscarNombre = createButton("Buscar por Nombre", new Color(230, 126, 34));
        
        btnAgregar.addActionListener(e -> agregarProducto());
        btnActualizar.addActionListener(e -> actualizarProducto());
        btnEliminar.addActionListener(e -> eliminarProducto());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnBuscarSku.addActionListener(e -> buscarPorSku());
        btnBuscarNombre.addActionListener(e -> buscarPorNombre());
        
        buttonPanel.add(btnAgregar);
        buttonPanel.add(btnActualizar);
        buttonPanel.add(btnEliminar);
        buttonPanel.add(btnLimpiar);
        buttonPanel.add(btnBuscarSku);
        buttonPanel.add(btnBuscarNombre);
        
        mainPanel.add(buttonPanel);
        
        // Tabla
        String[] columns = {"SKU", "Nombre", "Precio", "Stock", "Descripción"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getTableHeader().setReorderingAllowed(false);
        
        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cargarDatosTabla();
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(900, 370));
        mainPanel.add(scrollPane);
        
        add(mainPanel);
    }
    
    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(150, 35));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 11));
        return button;
    }
    
    private void agregarProducto() {
        if (validarCampos()) {
            try {
                Producto producto = new Producto(
                    txtSku.getText(),
                    Double.parseDouble(txtPrecio.getText()),
                    Integer.parseInt(txtStock.getText()),
                    txtDescripcion.getText(),
                    txtNombre.getText()
                );
                
                if (productoDAO.insertar(producto)) {
                    JOptionPane.showMessageDialog(this, "Producto agregado exitosamente");
                    cargarProductos();
                    limpiarCampos();
                } else {
                    JOptionPane.showMessageDialog(this, "Error al agregar producto", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Precio y Stock deben ser números válidos", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void actualizarProducto() {
        if (validarCampos()) {
            try {
                Producto producto = new Producto(
                    txtSku.getText(),
                    Double.parseDouble(txtPrecio.getText()),
                    Integer.parseInt(txtStock.getText()),
                    txtDescripcion.getText(),
                    txtNombre.getText()
                );
                
                if (productoDAO.actualizar(producto)) {
                    JOptionPane.showMessageDialog(this, "Producto actualizado exitosamente");
                    cargarProductos();
                    limpiarCampos();
                } else {
                    JOptionPane.showMessageDialog(this, "Error al actualizar producto", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Precio y Stock deben ser números válidos", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void eliminarProducto() {
        if (txtSku.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, "¿Está seguro de eliminar este producto?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (productoDAO.eliminar(txtSku.getText())) {
                JOptionPane.showMessageDialog(this, "Producto eliminado exitosamente");
                cargarProductos();
                limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(this, "Error al eliminar producto", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void buscarPorSku() {
        String sku = JOptionPane.showInputDialog(this, "Ingrese el SKU:");
        if (sku != null && !sku.isEmpty()) {
            Producto producto = productoDAO.buscarPorSku(sku);
            if (producto != null) {
                txtSku.setText(producto.getSku());
                txtNombre.setText(producto.getNombre());
                txtPrecio.setText(String.valueOf(producto.getPrecio()));
                txtStock.setText(String.valueOf(producto.getStock()));
                txtDescripcion.setText(producto.getDescripcion());
            } else {
                JOptionPane.showMessageDialog(this, "Producto no encontrado", "Información", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }
    
    private void buscarPorNombre() {
        String nombre = JOptionPane.showInputDialog(this, "Ingrese el nombre del producto:");
        if (nombre != null && !nombre.isEmpty()) {
            List<Producto> productos = productoDAO.buscarPorNombre(nombre);
            tableModel.setRowCount(0);
            if (!productos.isEmpty()) {
                for (Producto p : productos) {
                    tableModel.addRow(new Object[]{
                        p.getSku(),
                        p.getNombre(),
                        p.getPrecio(),
                        p.getStock(),
                        p.getDescripcion()
                    });
                }
            } else {
                JOptionPane.showMessageDialog(this, "No se encontraron productos", "Información", JOptionPane.INFORMATION_MESSAGE);
                cargarProductos();
            }
        }
    }
    
    private void cargarProductos() {
        tableModel.setRowCount(0);
        List<Producto> productos = productoDAO.listarTodos();
        for (Producto p : productos) {
            tableModel.addRow(new Object[]{
                p.getSku(),
                p.getNombre(),
                p.getPrecio(),
                p.getStock(),
                p.getDescripcion()
            });
        }
    }
    
    private void cargarDatosTabla() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            txtSku.setText(table.getValueAt(row, 0).toString());
            txtNombre.setText(table.getValueAt(row, 1).toString());
            txtPrecio.setText(table.getValueAt(row, 2).toString());
            txtStock.setText(table.getValueAt(row, 3).toString());
            txtDescripcion.setText(table.getValueAt(row, 4).toString());
        }
    }
    
    private void limpiarCampos() {
        txtSku.setText("");
        txtNombre.setText("");
        txtPrecio.setText("");
        txtStock.setText("");
        txtDescripcion.setText("");
    }
    
    private boolean validarCampos() {
        if (txtSku.getText().isEmpty() || txtNombre.getText().isEmpty() || 
            txtPrecio.getText().isEmpty() || txtStock.getText().isEmpty() ||
            txtDescripcion.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }
}
