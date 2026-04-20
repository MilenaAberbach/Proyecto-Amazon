package ui;

import DAOs.AdminDAO;
import model.Admin;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.Date;
import java.util.List;

public class AdminUI extends JFrame {
    private AdminDAO adminDAO;
    private JPanel mainPanel;
    private JTable table;
    private DefaultTableModel tableModel;
    
    private JTextField txtId, txtNombre, txtEmail, txtPassword;
    private JComboBox<String> cboNivel;
    
    public AdminUI() {
        adminDAO = new AdminDAO();
        setTitle("Gestión de Administradores");
        setSize(900, 700);
        setLocationRelativeTo(null);
        
        initComponents();
        cargarAdmins();
    }
    
    private void initComponents() {
        mainPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        mainPanel.setBackground(new Color(236, 240, 241));
        
        JLabel titleLabel = new JLabel("GESTIÓN DE ADMINISTRADORES");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setPreferredSize(new Dimension(850, 40));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(titleLabel);
        
        // Panel de formulario
        JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        formPanel.setPreferredSize(new Dimension(850, 120));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createTitledBorder("Datos del Administrador"));
        
        txtId = new JTextField(12);
        txtNombre = new JTextField(18);
        txtEmail = new JTextField(22);
        txtPassword = new JPasswordField(12);
        cboNivel = new JComboBox<>(new String[]{"Junior", "Senior", "Master"});
        
        formPanel.add(new JLabel("ID:"));
        formPanel.add(txtId);
        formPanel.add(new JLabel("Nombre:"));
        formPanel.add(txtNombre);
        formPanel.add(new JLabel("Email:"));
        formPanel.add(txtEmail);
        formPanel.add(new JLabel("Password:"));
        formPanel.add(txtPassword);
        formPanel.add(new JLabel("Nivel:"));
        formPanel.add(cboNivel);
        
        mainPanel.add(formPanel);
        
        // Botones
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        buttonPanel.setPreferredSize(new Dimension(850, 60));
        
        JButton btnAgregar = createButton("Agregar", new Color(46, 204, 113));
        JButton btnActualizar = createButton("Actualizar", new Color(52, 152, 219));
        JButton btnEliminar = createButton("Eliminar", new Color(231, 76, 60));
        JButton btnLimpiar = createButton("Limpiar", new Color(149, 165, 166));
        JButton btnBuscar = createButton("Buscar por Email", new Color(241, 196, 15));
        
        btnAgregar.addActionListener(e -> agregarAdmin());
        btnActualizar.addActionListener(e -> actualizarAdmin());
        btnEliminar.addActionListener(e -> eliminarAdmin());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnBuscar.addActionListener(e -> buscarPorEmail());
        
        buttonPanel.add(btnAgregar);
        buttonPanel.add(btnActualizar);
        buttonPanel.add(btnEliminar);
        buttonPanel.add(btnLimpiar);
        buttonPanel.add(btnBuscar);
        
        mainPanel.add(buttonPanel);
        
        // Tabla
        String[] columns = {"ID", "Nombre", "Email", "Nivel", "Fecha Creación"};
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
        scrollPane.setPreferredSize(new Dimension(850, 400));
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
    
    private void agregarAdmin() {
        if (validarCampos()) {
            Admin admin = new Admin(
                txtId.getText(),
                txtNombre.getText(),
                new Date(),
                txtEmail.getText(),
                txtPassword.getText(),
                cboNivel.getSelectedItem().toString()
            );
            
            if (adminDAO.insertar(admin)) {
                JOptionPane.showMessageDialog(this, "Administrador agregado exitosamente");
                cargarAdmins();
                limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(this, "Error al agregar administrador", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void actualizarAdmin() {
        if (validarCampos()) {
            Admin admin = new Admin(
                txtId.getText(),
                txtNombre.getText(),
                new Date(),
                txtEmail.getText(),
                txtPassword.getText(),
                cboNivel.getSelectedItem().toString()
            );
            
            if (adminDAO.actualizar(admin)) {
                JOptionPane.showMessageDialog(this, "Administrador actualizado exitosamente");
                cargarAdmins();
                limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(this, "Error al actualizar administrador", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void eliminarAdmin() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione un administrador", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, "¿Está seguro de eliminar este administrador?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (adminDAO.eliminar(txtId.getText())) {
                JOptionPane.showMessageDialog(this, "Administrador eliminado exitosamente");
                cargarAdmins();
                limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(this, "Error al eliminar administrador", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void buscarPorEmail() {
        String email = JOptionPane.showInputDialog(this, "Ingrese el email:");
        if (email != null && !email.isEmpty()) {
            Admin admin = adminDAO.buscarPorEmail(email);
            if (admin != null) {
                txtId.setText(admin.getId());
                txtNombre.setText(admin.getNombre());
                txtEmail.setText(admin.getEmail());
                txtPassword.setText(admin.getPassword());
                cboNivel.setSelectedItem(admin.getNivel());
            } else {
                JOptionPane.showMessageDialog(this, "Administrador no encontrado", "Información", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }
    
    private void cargarAdmins() {
        tableModel.setRowCount(0);
        List<Admin> admins = adminDAO.listarTodos();
        for (Admin a : admins) {
            tableModel.addRow(new Object[]{
                a.getId(),
                a.getNombre(),
                a.getEmail(),
                a.getNivel(),
                a.getFechaCreacion()
            });
        }
    }
    
    private void cargarDatosTabla() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            txtId.setText(table.getValueAt(row, 0).toString());
            txtNombre.setText(table.getValueAt(row, 1).toString());
            txtEmail.setText(table.getValueAt(row, 2).toString());
            cboNivel.setSelectedItem(table.getValueAt(row, 3).toString());
        }
    }
    
    private void limpiarCampos() {
        txtId.setText("");
        txtNombre.setText("");
        txtEmail.setText("");
        txtPassword.setText("");
        cboNivel.setSelectedIndex(0);
    }
    
    private boolean validarCampos() {
        if (txtId.getText().isEmpty() || txtNombre.getText().isEmpty() || 
            txtEmail.getText().isEmpty() || txtPassword.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }
}
