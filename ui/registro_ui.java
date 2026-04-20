package ui;

import DAOs.*;
import model.*;
import javax.swing.*;
import java.awt.*;
import java.util.Date;

public class RegistroUI extends JFrame {
    private JPanel mainPanel;
    private JTextField txtId, txtNombre, txtEmail;
    private JPasswordField txtPassword, txtConfirmPassword;
    private JComboBox<String> cboTipoUsuario;
    private JTextField txtRazonSocial; // Solo para vendedores
    private JTextField txtNivel; // Solo para admins
    
    private UsuarioDAO usuarioDAO;
    private AdminDAO adminDAO;
    private VendedorDAO vendedorDAO;
    
    public RegistroUI() {
        usuarioDAO = new UsuarioDAO();
        adminDAO = new AdminDAO();
        vendedorDAO = new VendedorDAO();
        
        setTitle("Amazon - Registro de Usuario");
        setSize(550, 600);
        setLocationRelativeTo(null);
        
        initComponents();
    }
    
    private void initComponents() {
        mainPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 12));
        mainPanel.setBackground(new Color(236, 240, 241));
        
        JLabel titleLabel = new JLabel("REGISTRO DE USUARIO");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 26));
        titleLabel.setForeground(new Color(52, 73, 94));
        titleLabel.setPreferredSize(new Dimension(500, 40));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(titleLabel);
        
        // Panel de formulario
        JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        formPanel.setPreferredSize(new Dimension(500, 400));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199), 2),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        // Tipo de usuario
        formPanel.add(createLabel("Tipo de Usuario:"));
        cboTipoUsuario = new JComboBox<>(new String[]{"Usuario", "Administrador", "Vendedor"});
        cboTipoUsuario.setPreferredSize(new Dimension(440, 30));
        cboTipoUsuario.setFont(new Font("Arial", Font.PLAIN, 13));
        cboTipoUsuario.addActionListener(e -> actualizarCamposSegunTipo());
        formPanel.add(cboTipoUsuario);
        
        // ID
        formPanel.add(createLabel("ID:"));
        txtId = new JTextField();
        txtId.setPreferredSize(new Dimension(440, 30));
        txtId.setFont(new Font("Arial", Font.PLAIN, 13));
        formPanel.add(txtId);
        
        // Nombre
        formPanel.add(createLabel("Nombre Completo:"));
        txtNombre = new JTextField();
        txtNombre.setPreferredSize(new Dimension(440, 30));
        txtNombre.setFont(new Font("Arial", Font.PLAIN, 13));
        formPanel.add(txtNombre);
        
        // Email
        formPanel.add(createLabel("Email:"));
        txtEmail = new JTextField();
        txtEmail.setPreferredSize(new Dimension(440, 30));
        txtEmail.setFont(new Font("Arial", Font.PLAIN, 13));
        formPanel.add(txtEmail);
        
        // Password
        formPanel.add(createLabel("Contraseña:"));
        txtPassword = new JPasswordField();
        txtPassword.setPreferredSize(new Dimension(440, 30));
        txtPassword.setFont(new Font("Arial", Font.PLAIN, 13));
        formPanel.add(txtPassword);
        
        // Confirmar Password
        formPanel.add(createLabel("Confirmar Contraseña:"));
        txtConfirmPassword = new JPasswordField();
        txtConfirmPassword.setPreferredSize(new Dimension(440, 30));
        txtConfirmPassword.setFont(new Font("Arial", Font.PLAIN, 13));
        formPanel.add(txtConfirmPassword);
        
        // Campos específicos
        formPanel.add(createLabel("Razón Social / Nivel:"));
        txtRazonSocial = new JTextField();
        txtRazonSocial.setPreferredSize(new Dimension(440, 30));
        txtRazonSocial.setFont(new Font("Arial", Font.PLAIN, 13));
        txtRazonSocial.setVisible(false);
        formPanel.add(txtRazonSocial);
        
        txtNivel = new JTextField();
        txtNivel.setPreferredSize(new Dimension(440, 30));
        txtNivel.setFont(new Font("Arial", Font.PLAIN, 13));
        txtNivel.setVisible(false);
        formPanel.add(txtNivel);
        
        mainPanel.add(formPanel);
        
        // Botones
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        buttonPanel.setPreferredSize(new Dimension(500, 60));
        buttonPanel.setBackground(new Color(236, 240, 241));
        
        JButton btnRegistrar = new JButton("Registrarse");
        btnRegistrar.setPreferredSize(new Dimension(150, 40));
        btnRegistrar.setBackground(new Color(46, 204, 113));
        btnRegistrar.setForeground(Color.WHITE);
        btnRegistrar.setFont(new Font("Arial", Font.BOLD, 14));
        btnRegistrar.setFocusPainted(false);
        btnRegistrar.addActionListener(e -> registrar());
        
        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setPreferredSize(new Dimension(150, 40));
        btnCancelar.setBackground(new Color(231, 76, 60));
        btnCancelar.setForeground(Color.WHITE);
        btnCancelar.setFont(new Font("Arial", Font.BOLD, 14));
        btnCancelar.setFocusPainted(false);
        btnCancelar.addActionListener(e -> dispose());
        
        buttonPanel.add(btnRegistrar);
        buttonPanel.add(btnCancelar);
        
        mainPanel.add(buttonPanel);
        
        add(mainPanel);
    }
    
    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 13));
        label.setPreferredSize(new Dimension(440, 20));
        return label;
    }
    
    private void actualizarCamposSegunTipo() {
        String tipo = cboTipoUsuario.getSelectedItem().toString();
        
        txtRazonSocial.setVisible(false);
        txtNivel.setVisible(false);
        
        switch (tipo) {
            case "Vendedor":
                txtRazonSocial.setVisible(true);
                break;
            case "Administrador":
                txtNivel.setVisible(true);
                txtNivel.setText("Junior"); // valor por defecto
                break;
        }
        
        revalidate();
        repaint();
    }
    
    private void registrar() {
        if (!validarCampos()) {
            return;
        }
        
        String password = new String(txtPassword.getPassword());
        String confirmPassword = new String(txtConfirmPassword.getPassword());
        
        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this, "Las contraseñas no coinciden", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String tipoUsuario = cboTipoUsuario.getSelectedItem().toString();
        boolean exito = false;
        
        try {
            switch (tipoUsuario) {
                case "Usuario":
                    Usuario usuario = new Usuario(
                        txtId.getText(),
                        txtNombre.getText(),
                        new Date(),
                        txtEmail.getText(),
                        password
                    );
                    exito = usuarioDAO.insertar(usuario);
                    break;
                    
                case "Administrador":
                    Admin admin = new Admin(
                        txtId.getText(),
                        txtNombre.getText(),
                        new Date(),
                        txtEmail.getText(),
                        password,
                        txtNivel.getText().isEmpty() ? "Junior" : txtNivel.getText()
                    );
                    exito = adminDAO.insertar(admin);
                    break;
                    
                case "Vendedor":
                    if (txtRazonSocial.getText().isEmpty()) {
                        JOptionPane.showMessageDialog(this, "La Razón Social es obligatoria para vendedores", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    Vendedor vendedor = new Vendedor(
                        txtId.getText(),
                        txtNombre.getText(),
                        new Date(),
                        txtEmail.getText(),
                        password,
                        txtRazonSocial.getText()
                    );
                    exito = vendedorDAO.insertar(vendedor);
                    break;
            }
            
            if (exito) {
                JOptionPane.showMessageDialog(this, "Registro exitoso!\nYa puede iniciar sesión");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Error al registrar usuario", "Error", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private boolean validarCampos() {
        if (txtId.getText().isEmpty() || txtNombre.getText().isEmpty() ||
            txtEmail.getText().isEmpty() || txtPassword.getPassword().length == 0 ||
            txtConfirmPassword.getPassword().length == 0) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos obligatorios", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        
        if (!txtEmail.getText().contains("@")) {
            JOptionPane.showMessageDialog(this, "Email inválido", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        
        if (txtPassword.getPassword().length < 6) {
            JOptionPane.showMessageDialog(this, "La contraseña debe tener al menos 6 caracteres", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        
        return true;
    }
}
