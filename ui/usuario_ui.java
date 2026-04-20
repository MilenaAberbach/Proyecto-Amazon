package ui;

import DAOs.UsuarioDAO;
import model.Usuario;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.Date;
import java.util.List;

public class UsuarioUI extends JFrame {
    private UsuarioDAO usuarioDAO;
    private JPanel mainPanel;
    private JTable table;
    private DefaultTableModel tableModel;
    
    // Campos del formulario
    private JTextField txtId, txtNombre, txtEmail, txtPassword;
    
    public UsuarioUI() {
        usuarioDAO = new UsuarioDAO();
        setTitle("Gestión de Usuarios");
        setSize(900, 700);
        setLocationRelativeTo(null);
        
        initComponents();
        cargarUsuarios();
    }
    
    private void initComponents() {
        mainPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        mainPanel.setBackground(new Color(236, 240, 241));
        
        // Título
        JLabel titleLabel = new JLabel("GESTIÓN DE USUARIOS");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setPreferredSize(new Dimension(850, 40));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(titleLabel);
        
        // Panel de formulario
        JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        formPanel.setPreferredSize(new Dimension(850, 120));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createTitledBorder("Datos del Usuario"));
        
        txtId = new JTextField(15);
        txtNombre = new JTextField(20);
        txtEmail = new JTextField(25);
        txtPassword = new JPasswordField(15);
        
        formPanel.add(new JLabel("ID:"));
        formPanel.add(txtId);
        formPanel.add(new JLabel("Nombre:"));
        formPanel.add(txtNombre);
        formPanel.add(new JLabel("Email:"));
        formPanel.add(txtEmail);
        formPanel.add(new JLabel("Password:"));
        formPanel.add(txtPassword);
        
        mainPanel.add(formPanel);
        
        // Panel de botones
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        buttonPanel.setPreferredSize(new Dimension(850, 60));
        
        JButton btnAgregar = createButton("Agregar", new Color(46, 204, 113));
        JButton btnActualizar = createButton("Actualizar", new Color(52, 152, 219));
        JButton btnEliminar = createButton("Eliminar", new Color(231, 76, 60));
        JButton btnLimpiar = createButton("Limpiar", new Color(149, 165, 166));
        JButton btnBuscar = createButton("Buscar por Email", new Color(241, 196, 15));
        
        btnAgregar.addActionListener(e -> agregarUsuario());
        btnActualizar.addActionListener(e -> actualizarUsuario());
        btnEliminar.addActionListener(e -> eliminarUsuario());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnBuscar.addActionListener(e -> buscarPorEmail());
        
        buttonPanel.add(btnAgregar);
        buttonPanel.add(btnActualizar);
        buttonPanel.add(btnEliminar);
        buttonPanel.add(btnLimpiar);
        buttonPanel.add(btnBuscar);
        
        mainPanel.add(buttonPanel);
        
        // Tabla
        String[] columns = {"ID", "Nombre", "Email", "Fecha Creación"};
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
    
    private void agregarUsuario() {
        if (validarCampos()) {
            Usuario usuario = new Usuario(
                txtId.getText(),
                txtNombre.getText(),
                new Date(),
                txtEmail.getText(),
                txtPassword.getText()
            );
            
            if (usuarioDAO.insertar(usuario)) {
                JOptionPane.showMessageDialog(this, "Usuario agregado exitosamente");
                cargarUsuarios();
                limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(this, "Error al agregar usuario", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void actualizarUsuario() {
        if (validarCampos()) {
            Usuario usuario = new Usuario(
                txtId.getText(),
                txtNombre.getText(),
                new Date(),
                txtEmail.getText(),
                txtPassword.getText()
            );
            
            if (usuarioDAO.actualizar(usuario)) {
                JOptionPane.showMessageDialog(this, "Usuario actualizado exitosamente");
                cargarUsuarios();
                limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(this, "Error al actualizar usuario", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void eliminarUsuario() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione un usuario", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, "¿Está seguro de eliminar este usuario?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (usuarioDAO.eliminar(txtId.getText())) {
                JOptionPane.showMessageDialog(this, "Usuario eliminado exitosamente");
                cargarUsuarios();
                limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(this, "Error al eliminar usuario", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void buscarPorEmail() {
        String email = JOptionPane.showInputDialog(this, "Ingrese el email:");
        if (email != null && !email.isEmpty()) {
            Usuario usuario = usuarioDAO.buscarPorEmail(email);
            if (usuario != null) {
                txtId.setText(usuario.getId());
                txtNombre.setText(usuario.getNombre());
                txtEmail.setText(usuario.getEmail());
                txtPassword.setText(usuario.getPassword());
            } else {
                JOptionPane.showMessageDialog(this, "Usuario no encontrado", "Información", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }
    
    private void cargarUsuarios() {
        tableModel.setRowCount(0);
        List<Usuario> usuarios = usuarioDAO.listarTodos();
        for (Usuario u : usuarios) {
            tableModel.addRow(new Object[]{
                u.getId(),
                u.getNombre(),
                u.getEmail(),
                u.getFechaCreacion()
            });
        }
    }
    
    private void cargarDatosTabla() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            txtId.setText(table.getValueAt(row, 0).toString());
            txtNombre.setText(table.getValueAt(row, 1).toString());
            txtEmail.setText(table.getValueAt(row, 2).toString());
        }
    }
    
    private void limpiarCampos() {
        txtId.setText("");
        txtNombre.setText("");
        txtEmail.setText("");
        txtPassword.setText("");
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
