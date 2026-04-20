package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainMenuUI extends JFrame {
    private JPanel mainPanel;
    
    public MainMenuUI() {
        setTitle("Amazon - Sistema de Gestión");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        initComponents();
    }
    
    private void initComponents() {
        mainPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        mainPanel.setBackground(new Color(35, 47, 62));
        
        // Título
        JLabel titleLabel = new JLabel("AMAZON - Sistema de Gestión");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setPreferredSize(new Dimension(750, 50));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(titleLabel);
        
        // Panel de botones principales
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        buttonsPanel.setPreferredSize(new Dimension(750, 450));
        buttonsPanel.setBackground(new Color(44, 62, 80));
        
        // Botones de gestión
        JButton btnUsuarios = createMenuButton("Gestión de Usuarios", "👤");
        JButton btnAdmins = createMenuButton("Gestión de Admins", "👨‍💼");
        JButton btnVendedores = createMenuButton("Gestión de Vendedores", "🏪");
        JButton btnProductos = createMenuButton("Gestión de Productos", "📦");
        JButton btnPedidos = createMenuButton("Gestión de Pedidos", "🛒");
        JButton btnReportes = createMenuButton("Reportes", "📊");
        JButton btnMetodosPago = createMenuButton("Métodos de Pago", "💳");
        JButton btnCategorias = createMenuButton("Categorías", "🏷️");
        JButton btnSalir = createMenuButton("Salir", "🚪");
        
        // Action Listeners
        btnUsuarios.addActionListener(e -> new UsuarioUI().setVisible(true));
        btnAdmins.addActionListener(e -> new AdminUI().setVisible(true));
        btnVendedores.addActionListener(e -> new VendedorUI().setVisible(true));
        btnProductos.addActionListener(e -> new ProductoUI().setVisible(true));
        btnPedidos.addActionListener(e -> new PedidoUI().setVisible(true));
        btnReportes.addActionListener(e -> new ReporteUI().setVisible(true));
        btnMetodosPago.addActionListener(e -> new MetodoPagoUI().setVisible(true));
        btnCategorias.addActionListener(e -> new CategoriaUI().setVisible(true));
        btnSalir.addActionListener(e -> System.exit(0));
        
        // Agregar botones al panel
        buttonsPanel.add(btnUsuarios);
        buttonsPanel.add(btnAdmins);
        buttonsPanel.add(btnVendedores);
        buttonsPanel.add(btnProductos);
        buttonsPanel.add(btnPedidos);
        buttonsPanel.add(btnReportes);
        buttonsPanel.add(btnMetodosPago);
        buttonsPanel.add(btnCategorias);
        buttonsPanel.add(btnSalir);
        
        mainPanel.add(buttonsPanel);
        
        add(mainPanel);
    }
    
    private JButton createMenuButton(String text, String icon) {
        JButton button = new JButton("<html><center>" + icon + "<br>" + text + "</center></html>");
        button.setPreferredSize(new Dimension(220, 80));
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(new Color(52, 152, 219));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(new Color(41, 128, 185), 2));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Efecto hover
        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                button.setBackground(new Color(41, 128, 185));
            }
            public void mouseExited(MouseEvent e) {
                button.setBackground(new Color(52, 152, 219));
            }
        });
        
        return button;
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainMenuUI().setVisible(true);
        });
    }
}
