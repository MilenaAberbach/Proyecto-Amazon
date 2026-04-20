package ui;

import DAOs.VendedorDAO;
import model.Vendedor;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.Date;
import java.util.List;

public class VendedorUI extends JFrame {
    private VendedorDAO vendedorDAO;
    private JPanel mainPanel;
    private JTable table;
    private DefaultTableModel tableModel;
    
    private JTextField txtId, txtNombre, txtEmail, txtPassword, txtRazonSocial, txtRating;
    
    public VendedorUI() {
        vendedorDAO = new VendedorDAO();
        setTitle("Gestión de Vendedores");
        setSize(900, 700);
        setLocationRelativeTo(null);
        
        initComponents();
        cargarVendedores();
    }
    
    private void initComponents() {
        mainPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        mainPanel.setBackground(new Color(236, 240, 241));
        
        JLabel titleLabel = new JLabel("GESTIÓN DE VENDEDORES");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setPreferredSize(new Dimension(850, 40));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(titleLabel);
        
        // Panel de formulario
        JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        formPanel.setPreferredSize(new Dimension(850, 140));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createTitledBorder("Datos del Vendedor"));
        
        txtId = new JTextField(12);
        txtNombre = new JTextField(18);
        txtEmail = new JTextField(22);
        txtPassword = new JPasswordField(12);
        txtRazonSocial = new JTextField(25);
        txtRating = new JTextField(8);
        txtRating.setText("0.0");
        
        formPanel.add(new JLabel("ID:"));
        formPanel.add(txtId);
        formPanel.add(new JLabel("Nombre:"));
        formPanel.add(txtNombre);
        formPanel.add(new JLabel("Email:"));
        formPanel.add(txtEmail);
        formPanel.add(new JLabel("Password:"));
        formPanel.add(txtPassword);
        formPanel.add(new JLabel("Razón Social:"));
        formPanel.add(txtRazonSocial);
        formPanel.add(new JLabel("Rating:"));
        formPanel.add(txtRating);
        
        mainPanel.add(formPanel);
        
        // Botones
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        buttonPanel.setPreferredSize(new Dimension(850, 60));
        
        JButton btnAgregar = createButton("Agregar", new Color(46, 204, 113));
        JButton btnActualizar = createButton("Actualizar", new Color(52, 152, 219));
        JButton btnEliminar = createButton("Eliminar", new Color(231, 76, 60));
        JButton btnLimpiar = createButton("Limpiar", new Color(149, 165, 166));
        JButton btnBuscar = createButton("Buscar por ID", new Color(241, 196, 15));
        
        btnAgregar.addActionListener(e -> agregarVendedor());
        btnActualizar.addActionListener(e -> actualizarVendedor());
        btnEliminar.addActionListener(e -> eliminarVendedor());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnBuscar.addActionListener(e -> buscarPorId());
        
        buttonPanel.add(btnAgregar);
        buttonPanel.add(btnActualizar);
        buttonPanel.add(btnEliminar);
        buttonPanel.add(btnLimpiar);
        buttonPanel.add(btnBuscar);
        
        mainPanel.add(buttonPanel);
        
        // Tabla
        String[] columns = {"ID", "Nombre", "Email", "Razón Social", "Rating", "Fecha Creación"};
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
        scrollPane.setPreferredSize(new Dimension(850, 370));
        mainPanel.add(scrollPane);
        
        add(mainPanel);
    }
    
    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(140, 35));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        return button;
    }
    
    private void agregarVendedor() {
        if (validarCampos()) {
            try {
                Vendedor vendedor = new Vendedor(
                    txtId.getText(),
                    txtNombre.getText(),
                    new Date(),
                    txtEmail.getText(),
                    txtPassword.getText(),
                    txtRazonSocial.getText()
                );
                vendedor.setRating(Double.parseDouble(txtRating.getText()));
                
                if (vendedorDAO.insertar(vendedor)) {
                    JOptionPane.showMessageDialog(this, "Vendedor agregado exitosamente");
                    cargarVendedores();
                    limpiarCampos();
                } else {
                    JOptionPane.showMessageDialog(this, "Error al agregar vendedor", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Rating debe ser un número válido", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void actualizarVendedor() {
        if (validarCampos()) {
            try {
                Vendedor vendedor = new Vendedor(
                    txtId.getText(),
                    txtNombre.getText(),
                    new Date(),
                    txtEmail.getText(),
                    txtPassword.getText(),
                    txtRazonSocial.getText()
                );
                vendedor.setRating(Double.parseDouble(txtRating.getText()));
                
                if (vendedorDAO.actualizar(vendedor)) {
                    JOptionPane.showMessageDialog(this, "Vendedor actualizado exitosamente");
                    cargarVendedores();
                    limpiarCampos();
                } else {
                    JOptionPane.showMessageDialog(this, "Error al actualizar vendedor", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Rating debe ser un número válido", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void eliminarVendedor() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione un vendedor", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, "¿Está seguro de eliminar este vendedor?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (vendedorDAO.eliminar(txtId.getText())) {
                JOptionPane.showMessageDialog(this, "Vendedor eliminado exitosamente");
                cargarVendedores();
                limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(this, "Error al eliminar vendedor", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void buscarPorId() {
        String id = JOptionPane.showInputDialog(this, "Ingrese el ID:");
        if (id != null && !id.isEmpty()) {
            Vendedor vendedor = vendedorDAO.buscarPorId(id);
            if (vendedor != null) {
                txtId.setText(vendedor.getId());
                txtNombre.setText(vendedor.getNombre());
                txtEmail.setText(vendedor.getEmail());
                txtPassword.setText(vendedor.getPassword());
                txtRazonSocial.setText(vendedor.getRazonSocial());
                txtRating.setText(String.valueOf(vendedor.getRating()));
            } else {
                JOptionPane.showMessageDialog(this, "Vendedor no encontrado", "Información", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }
    
    private void cargarVendedores() {
        tableModel.setRowCount(0);
        List<Vendedor> vendedores = vendedorDAO.listarTodos();
        for (Vendedor v : vendedores) {
            tableModel.addRow(new Object[]{
                v.getId(),
                v.getNombre(),
                v.getEmail(),
                v.getRazonSocial(),
                v.getRating(),
                v.getFechaCreacion()
            });
        }
    }
    
    private void cargarDatosTabla() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            txtId.setText(table.getValueAt(row, 0).toString());
            txtNombre.setText(table.getValueAt(row, 1).toString());
            txtEmail.setText(table.getValueAt(row, 2).toString());
            txtRazonSocial.setText(table.getValueAt(row, 3).toString());
            txtRating.setText(table.getValueAt(row, 4).toString());
        }
    }
    
    private void limpiarCampos() {
        txtId.setText("");
        txtNombre.setText("");
        txtEmail.setText("");
        txtPassword.setText("");
        txtRazonSocial.setText("");
        txtRating.setText("0.0");
    }
    
    private boolean validarCampos() {
        if (txtId.getText().isEmpty() || txtNombre.getText().isEmpty() || 
            txtEmail.getText().isEmpty() || txtPassword.getText().isEmpty() ||
            txtRazonSocial.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }
}
