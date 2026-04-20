package ui;

import DAOs.*;
import model.*;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class DashboardUI extends JFrame {
    private JPanel mainPanel;
    private UsuarioDAO usuarioDAO;
    private ProductoDAO productoDAO;
    private VendedorDAO vendedorDAO;
    private AdminDAO adminDAO;
    
    public DashboardUI() {
        usuarioDAO = new UsuarioDAO();
        productoDAO = new ProductoDAO();
        vendedorDAO = new VendedorDAO();
        adminDAO = new AdminDAO();
        
        setTitle("Dashboard - Panel de Control");
        setSize(1000, 700);
        setLocationRelativeTo(null);
        
        initComponents();
        cargarEstadisticas();
    }
    
    private void initComponents() {
        mainPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        mainPanel.setBackground(new Color(44, 62, 80));
        
        JLabel titleLabel = new JLabel("📊 DASHBOARD - PANEL DE CONTROL");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setPreferredSize(new Dimension(950, 50));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(titleLabel);
        
        // Panel de estadísticas principales
        JPanel statsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        statsPanel.setPreferredSize(new Dimension(950, 180));
        statsPanel.setBackground(new Color(52, 73, 94));
        statsPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(52, 152, 219), 2),
            "Estadísticas Generales",
            0, 0,
            new Font("Arial", Font.BOLD, 16),
            Color.WHITE
        ));
        
        // Cards de estadísticas
        statsPanel.add(createStatCard("👥 Usuarios", "0", new Color(52, 152, 219)));
        statsPanel.add(createStatCard("📦 Productos", "0", new Color(46, 204, 113)));
        statsPanel.add(createStatCard("🏪 Vendedores", "0", new Color(155, 89, 182)));
        statsPanel.add(createStatCard("👨‍💼 Administradores", "0", new Color(241, 196, 15)));
        
        mainPanel.add(statsPanel);
        
        // Panel de acciones rápidas
        JPanel accionesPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        accionesPanel.setPreferredSize(new Dimension(950, 220));
        accionesPanel.setBackground(new Color(52, 73, 94));
        accionesPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(52, 152, 219), 2),
            "Acciones Rápidas",
            0, 0,
            new Font("Arial", Font.BOLD, 16),
            Color.WHITE
        ));
        
        accionesPanel.add(createActionButton("➕ Nuevo Usuario", new Color(52, 152, 219), e -> new UsuarioUI().setVisible(true)));
        accionesPanel.add(createActionButton("➕ Nuevo Producto", new Color(46, 204, 113), e -> new ProductoUI().setVisible(true)));
        accionesPanel.add(createActionButton("➕ Nuevo Vendedor", new Color(155, 89, 182), e -> new VendedorUI().setVisible(true)));
        accionesPanel.add(createActionButton("📊 Ver Reportes", new Color(241, 196, 15), e -> new ReporteUI().setVisible(true)));
        accionesPanel.add(createActionButton("🛒 Carrito de Compras", new Color(230, 126, 34), e -> new CarritoComprasUI().setVisible(true)));
        accionesPanel.add(createActionButton("📋 Gestionar Pedidos", new Color(231, 76, 60), e -> new PedidoUI().setVisible(true)));
        
        mainPanel.add(accionesPanel);
        
        // Panel de información del sistema
        JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        infoPanel.setPreferredSize(new Dimension(950, 150));
        infoPanel.setBackground(Color.WHITE);
        infoPanel.setBorder(BorderFactory.createTitledBorder("Información del Sistema"));
        
        JTextArea txtInfo = new JTextArea();
        txtInfo.setEditable(false);
        txtInfo.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txtInfo.setBackground(Color.WHITE);
        txtInfo.setPreferredSize(new Dimension(920, 120));
        
        StringBuilder info = new StringBuilder();
        info.append("╔══════════════════════════════════════════════════════════════════╗\n");
        info.append("║  SISTEMA DE GESTIÓN AMAZON                                       ║\n");
        info.append("║  Versión: 1.0.0                                                  ║\n");
        info.append("║  Desarrollado con Java Swing + JDBC                              ║\n");
        info.append("║  Base de Datos: MySQL/PostgreSQL                                 ║\n");
        info.append("╚══════════════════════════════════════════════════════════════════╝\n");
        
        txtInfo.setText(info.toString());
        infoPanel.add(txtInfo);
        
        mainPanel.add(infoPanel);
        
        // Panel de botones inferiores
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        bottomPanel.setPreferredSize(new Dimension(950, 60));
        bottomPanel.setBackground(new Color(44, 62, 80));
        
        JButton btnRefrescar = createBottomButton("🔄 Refrescar", new Color(52, 152, 219));
        btnRefrescar.addActionListener(e -> {
            cargarEstadisticas();
            JOptionPane.showMessageDialog(this, "Estadísticas actualizadas");
        });
        
        JButton btnMenuPrincipal = createBottomButton("🏠 Menú Principal", new Color(46, 204, 113));
        btnMenuPrincipal.addActionListener(e -> {
            new MainMenuUI().setVisible(true);
            dispose();
        });
        
        JButton btnSalir = createBottomButton("🚪 Salir", new Color(231, 76, 60));
        btnSalir.addActionListener(e -> dispose());
        
        bottomPanel.add(btnRefrescar);
        bottomPanel.add(btnMenuPrincipal);
        bottomPanel.add(btnSalir);
        
        mainPanel.add(bottomPanel);
        
        add(mainPanel);
    }
    
    private JPanel createStatCard(String titulo, String valor, Color color) {
        JPanel card = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 10));
        card.setPreferredSize(new Dimension(200, 120));
        card.setBackground(color);
        card.setBorder(BorderFactory.createLineBorder(color.darker(), 2));
        
        JLabel lblTitulo = new JLabel("<html><center>" + titulo + "</center></html>");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setPreferredSize(new Dimension(180, 40));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        
        JLabel lblValor = new JLabel(valor);
        lblValor.setFont(new Font("Arial", Font.BOLD, 36));
        lblValor.setForeground(Color.WHITE);
        lblValor.setPreferredSize(new Dimension(180, 50));
        lblValor.setHorizontalAlignment(SwingConstants.CENTER);
        lblValor.setName("valor_" + titulo); // Para poder actualizar después
        
        card.add(lblTitulo);
        card.add(lblValor);
        
        return card;
    }
    
    private JButton createActionButton(String text, Color color, java.awt.event.ActionListener listener) {
        JButton button = new JButton("<html><center>" + text + "</center></html>");
        button.setPreferredSize(new Dimension(280, 60));
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(color.darker(), 2));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.addActionListener(listener);
        
        // Efecto hover
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            Color originalColor = color;
            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(color.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(originalColor);
            }
        });
        
        return button;
    }
    
    private JButton createBottomButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(180, 40));
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }
    
    private void cargarEstadisticas() {
        try {
            // Cargar y actualizar estadísticas
            List<Usuario> usuarios = usuarioDAO.listarTodos();
            List<Producto> productos = productoDAO.listarTodos();
            List<Vendedor> vendedores = vendedorDAO.listarTodos();
            List<Admin> admins = adminDAO.listarTodos();
            
            // Buscar y actualizar los labels de valores
            Component[] components = mainPanel.getComponents();
            for (Component comp : components) {
                if (comp instanceof JPanel) {
                    JPanel panel = (JPanel) comp;
                    Component[] subComponents = panel.getComponents();
                    for (Component subComp : subComponents) {
                        if (subComp instanceof JPanel) {
                            JPanel card = (JPanel) subComp;
                            Component[] cardComponents = card.getComponents();
                            for (Component cardComp : cardComponents) {
                                if (cardComp instanceof JLabel) {
                                    JLabel label = (JLabel) cardComp;
                                    String name = label.getName();
                                    if (name != null) {
                                        if (name.contains("Usuarios")) {
                                            label.setText(String.valueOf(usuarios.size()));
                                        } else if (name.contains("Productos")) {
                                            label.setText(String.valueOf(productos.size()));
                                        } else if (name.contains("Vendedores")) {
                                            label.setText(String.valueOf(vendedores.size()));
                                        } else if (name.contains("Administradores")) {
                                            label.setText(String.valueOf(admins.size()));
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            
        } catch (Exception ex) {
            System.out.println("Error al cargar estadísticas: " + ex.getMessage());
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new DashboardUI().setVisible(true);
        });
    }
}
