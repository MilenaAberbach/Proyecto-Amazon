package ui;

import DAOs.*;
import model.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginUI extends JFrame {
    private JPanel mainPanel;
    private JTextField txtEmail;
    private JPasswordField txtPassword;
    private JComboBox<String> cboTipoUsuario;
    
    private UsuarioDAO usuarioDAO;
    private AdminDAO adminDAO;
    private VendedorDAO vendedorDAO;
    
    public LoginUI() {
        usuarioDAO = new UsuarioDAO();
        adminDAO = new AdminDAO();
        vendedorDAO = new VendedorDAO();
        
        setTitle("Amazon - Inicio de Sesión");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        initComponents();
    }
    
    private void initComponents() {
        mainPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 15));
        mainPanel.setBackground(new Color(35, 47, 62));
        
        // Logo/Título
        JLabel lblLogo = new JLabel("AMAZON");
        lblLogo.setFont(new Font("Arial", Font.BOLD, 48));
        lblLogo.setForeground(new Color(255, 153, 0));
        lblLogo.setPreferredSize(new Dimension(450, 70));
        lblLogo.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(lblLogo);
        
        JLabel lblSubtitle = new JLabel("Sistema de Gestión");
        lblSubtitle.setFont(new Font("Arial", Font.PLAIN, 18));
        lblSubtitle.setForeground(Color.WHITE);
        lblSubtitle.setPreferredSize(new Dimension(450, 30));
        lblSubtitle.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(lblSubtitle);
        
        // Panel de login
        JPanel loginPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        loginPanel.setPreferredSize(new Dimension(400, 220));
        loginPanel.setBackground(Color.WHITE);
        loginPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(52, 152, 219), 2),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        
        JLabel lblTipoUsuario = new JLabel("Tipo de Usuario:");
        lblTipoUsuario.setFont(new Font("Arial", Font.BOLD, 13));
        lblTipoUsuario.setPreferredSize(new Dimension(350, 25));
        loginPanel.add(lblTipoUsuario);
        
        cboTipoUsuario = new JComboBox<>(new String[]{"Usuario", "Administrador", "Vendedor"});
        cboTipoUsuario.setPreferredSize(new Dimension(350, 30));
        cboTipoUsuario.setFont(new Font("Arial", Font.PLAIN, 13));
        loginPanel.add(cboTipoUsuario);
        
        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setFont(new Font("Arial", Font.BOLD, 13));
        lblEmail.setPreferredSize(new Dimension(350, 25));
        loginPanel.add(lblEmail);
        
        txtEmail = new JTextField();
        txtEmail.setPreferredSize(new Dimension(350, 30));
        txtEmail.setFont(new Font("Arial", Font.PLAIN, 13));
        loginPanel.add(txtEmail);
        
        JLabel lblPassword = new JLabel("Contraseña:");
        lblPassword.setFont(new Font("Arial", Font.BOLD, 13));
        lblPassword.setPreferredSize(new Dimension(350, 25));
        loginPanel.add(lblPassword);
        
        txtPassword = new JPasswordField();
        txtPassword.setPreferredSize(new Dimension(350, 30));
        txtPassword.setFont(new Font("Arial", Font.PLAIN, 13));
        loginPanel.add(txtPassword);
        
        // Enter key listener para el password
        txtPassword.addActionListener(e -> iniciarSesion());
        
        mainPanel.add(loginPanel);
        
        // Botones
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        buttonPanel.setPreferredSize(new Dimension(450, 60));
        buttonPanel.setBackground(new Color(35, 47, 62));
        
        JButton btnLogin = new JButton("Iniciar Sesión");
        btnLogin.setPreferredSize(new Dimension(150, 40));
        btnLogin.setBackground(new Color(46, 204, 113));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFont(new Font("Arial", Font.BOLD, 14));
        btnLogin.setFocusPainted(false);
        btnLogin.setBorder(BorderFactory.createLineBorder(new Color(39, 174, 96), 2));
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogin.addActionListener(e -> iniciarSesion());
        
        JButton btnRegistrar = new JButton("Registrarse");
        btnRegistrar.setPreferredSize(new Dimension(150, 40));
        btnRegistrar.setBackground(new Color(52, 152, 219));
        btnRegistrar.setForeground(Color.WHITE);
        btnRegistrar.setFont(new Font("Arial", Font.BOLD, 14));
        btnRegistrar.setFocusPainted(false);
        btnRegistrar.setBorder(BorderFactory.createLineBorder(new Color(41, 128, 185), 2));
        btnRegistrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnRegistrar.addActionListener(e -> registrarUsuario());
        
        // Efectos hover
        btnLogin.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btnLogin.setBackground(new Color(39, 174, 96));
            }
            public void mouseExited(MouseEvent e) {
                btnLogin.setBackground(new Color(46, 204, 113));
            }
        });
        
        btnRegistrar.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btnRegistrar.setBackground(new Color(41, 128, 185));
            }
            public void mouseExited(MouseEvent e) {
                btnRegistrar.setBackground(new Color(52, 152, 219));
            }
        });
        
        buttonPanel.add(btnLogin);
        buttonPanel.add(btnRegistrar);
        
        mainPanel.add(buttonPanel);
        
        add(mainPanel);
    }
    
    private void iniciarSesion() {
        String email = txtEmail.getText();
        String password = new String(txtPassword.getPassword());
        String tipoUsuario = cboTipoUsuario.getSelectedItem().toString();
        
        if (email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        boolean loginExitoso = false;
        
        try {
            switch (tipoUsuario) {
                case "Usuario":
                    Usuario usuario = usuarioDAO.buscarPorEmail(email);
                    if (usuario != null && usuario.getPassword().equals(password)) {
                        loginExitoso = true;
                        JOptionPane.showMessageDialog(this, "Bienvenido " + usuario.getNombre());
                    }
                    break;
                    
                case "Administrador":
                    Admin admin = adminDAO.buscarPorEmail(email);
                    if (admin != null && admin.getPassword().equals(password)) {
                        loginExitoso = true;
                        JOptionPane.showMessageDialog(this, "Bienvenido Admin " + admin.getNombre());
                    }
                    break;
                    
                case "Vendedor":
                    // Para vendedor necesitamos buscar por email pero el DAO solo tiene buscarPorId
                    // En un caso real, deberías agregar buscarPorEmail al VendedorDAO
                    JOptionPane.showMessageDialog(this, "Función de login de vendedor en desarrollo");
                    return;
            }
            
            if (loginExitoso) {
                this.dispose();
                new MainMenuUI().setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Email o contraseña incorrectos", "Error", JOptionPane.ERROR_MESSAGE);
            }
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al iniciar sesión: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void registrarUsuario() {
        new RegistroUI().setVisible(true);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LoginUI().setVisible(true);
        });
    }
}
