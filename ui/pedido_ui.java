package ui;

import model.*;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.*;
import java.util.List;

public class PedidoUI extends JFrame {
    private JPanel mainPanel;
    private JTable table;
    private DefaultTableModel tableModel;
    private List<Pedido> pedidos;
    
    private JTextField txtFecha, txtEstado, txtTotal, txtEstadoEntrega;
    private JTextArea txtDireccion;
    
    public PedidoUI() {
        pedidos = new ArrayList<>();
        setTitle("Gestión de Pedidos");
        setSize(950, 750);
        setLocationRelativeTo(null);
        
        initComponents();
        generarPedidosEjemplo();
    }
    
    private void initComponents() {
        mainPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        mainPanel.setBackground(new Color(236, 240, 241));
        
        JLabel titleLabel = new JLabel("GESTIÓN DE PEDIDOS");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setPreferredSize(new Dimension(900, 40));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(titleLabel);
        
        // Panel de información del pedido
        JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        infoPanel.setPreferredSize(new Dimension(900, 200));
        infoPanel.setBackground(Color.WHITE);
        infoPanel.setBorder(BorderFactory.createTitledBorder("Información del Pedido"));
        
        txtFecha = new JTextField(18);
        txtFecha.setEditable(false);
        txtEstado = new JTextField(15);
        txtTotal = new JTextField(12);
        txtTotal.setEditable(false);
        txtEstadoEntrega = new JTextField(18);
        
        txtDireccion = new JTextArea(4, 50);
        txtDireccion.setLineWrap(true);
        txtDireccion.setWrapStyleWord(true);
        JScrollPane scrollDireccion = new JScrollPane(txtDireccion);
        scrollDireccion.setPreferredSize(new Dimension(850, 80));
        
        infoPanel.add(new JLabel("Fecha:"));
        infoPanel.add(txtFecha);
        infoPanel.add(new JLabel("Estado:"));
        infoPanel.add(txtEstado);
        infoPanel.add(new JLabel("Total: $"));
        infoPanel.add(txtTotal);
        infoPanel.add(new JLabel("Estado Entrega:"));
        infoPanel.add(txtEstadoEntrega);
        infoPanel.add(new JLabel("Dirección de Envío:"));
        infoPanel.add(scrollDireccion);
        
        mainPanel.add(infoPanel);
        
        // Botones
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        buttonPanel.setPreferredSize(new Dimension(900, 60));
        
        JButton btnNuevo = createButton("Nuevo Pedido", new Color(46, 204, 113));
        JButton btnActualizar = createButton("Actualizar Estado", new Color(52, 152, 219));
        JButton btnEnviar = createButton("Registrar Envío", new Color(241, 196, 15));
        JButton btnCancelar = createButton("Cancelar Pedido", new Color(231, 76, 60));
        JButton btnDetalles = createButton("Ver Detalles", new Color(155, 89, 182));
        JButton btnRefrescar = createButton("Refrescar", new Color(149, 165, 166));
        
        btnNuevo.addActionListener(e -> nuevoPedido());
        btnActualizar.addActionListener(e -> actualizarEstado());
        btnEnviar.addActionListener(e -> registrarEnvio());
        btnCancelar.addActionListener(e -> cancelarPedido());
        btnDetalles.addActionListener(e -> verDetalles());
        btnRefrescar.addActionListener(e -> cargarPedidos());
        
        buttonPanel.add(btnNuevo);
        buttonPanel.add(btnActualizar);
        buttonPanel.add(btnEnviar);
        buttonPanel.add(btnCancelar);
        buttonPanel.add(btnDetalles);
        buttonPanel.add(btnRefrescar);
        
        mainPanel.add(buttonPanel);
        
        // Tabla
        String[] columns = {"# Pedido", "Fecha", "Estado", "Estado Entrega", "Total", "Items"};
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
        scrollPane.setPreferredSize(new Dimension(900, 350));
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
    
    private void nuevoPedido() {
        // Crear dirección de ejemplo
        Direccion direccion = new Direccion("Av. Corrientes", 1234, "Buenos Aires", "CABA", "Argentina", "C1043");
        
        Pedido nuevoPedido = new Pedido(new Date(), direccion);
        
        // Agregar items de ejemplo
        Producto prod1 = new Producto("PROD001", 1500.00, 10, "Producto de ejemplo", "Notebook HP");
        Producto prod2 = new Producto("PROD002", 500.00, 20, "Producto de ejemplo", "Mouse Logitech");
        
        nuevoPedido.agregarItem(new ItemCarrito(prod1, 1));
        nuevoPedido.agregarItem(new ItemCarrito(prod2, 2));
        nuevoPedido.calcularTotalPedido();
        
        pedidos.add(nuevoPedido);
        
        JOptionPane.showMessageDialog(this, "Pedido creado exitosamente\nTotal: $" + nuevoPedido.getTotal());
        cargarPedidos();
    }
    
    private void actualizarEstado() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un pedido", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String nuevoEstado = (String) JOptionPane.showInputDialog(
            this,
            "Seleccione el nuevo estado:",
            "Actualizar Estado",
            JOptionPane.QUESTION_MESSAGE,
            null,
            new String[]{"Pendiente", "Procesando", "En Camino", "Entregado", "Cancelado"},
            "Procesando"
        );
        
        if (nuevoEstado != null) {
            Pedido pedido = pedidos.get(row);
            pedido.actualizarEstado(nuevoEstado);
            JOptionPane.showMessageDialog(this, "Estado actualizado a: " + nuevoEstado);
            cargarPedidos();
            cargarDatosTabla();
        }
    }
    
    private void registrarEnvio() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un pedido", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String transportista = JOptionPane.showInputDialog(this, "Ingrese el transportista:");
        if (transportista != null && !transportista.isEmpty()) {
            Pedido pedido = pedidos.get(row);
            pedido.registrarEnvio(transportista);
            JOptionPane.showMessageDialog(this, "Envío registrado con " + transportista);
            cargarPedidos();
            cargarDatosTabla();
        }
    }
    
    private void cancelarPedido() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un pedido", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, "¿Está seguro de cancelar este pedido?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            Pedido pedido = pedidos.get(row);
            pedido.actualizarEstado("Cancelado");
            JOptionPane.showMessageDialog(this, "Pedido cancelado");
            cargarPedidos();
        }
    }
    
    private void verDetalles() {
        int row = table.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un pedido", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        Pedido pedido = pedidos.get(row);
        StringBuilder detalles = new StringBuilder();
        detalles.append("=== DETALLES DEL PEDIDO ===\n\n");
        detalles.append("Fecha: ").append(pedido.getFechaPedido()).append("\n");
        detalles.append("Estado: ").append(pedido.getEstado()).append("\n");
        detalles.append("Estado de Entrega: ").append(pedido.getEstadoEntrega()).append("\n\n");
        detalles.append("ITEMS:\n");
        
        for (ItemCarrito item : pedido.getItems()) {
            detalles.append("- ").append(item.getProducto().getNombre())
                    .append(" x").append(item.getCantidad())
                    .append(" = $").append(item.calcularSubtotal()).append("\n");
        }
        
        detalles.append("\nTOTAL: $").append(pedido.getTotal());
        
        JTextArea textArea = new JTextArea(detalles.toString());
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scroll = new JScrollPane(textArea);
        scroll.setPreferredSize(new Dimension(400, 300));
        
        JOptionPane.showMessageDialog(this, scroll, "Detalles del Pedido", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void cargarPedidos() {
        tableModel.setRowCount(0);
        int numeroPedido = 1;
        for (Pedido p : pedidos) {
            tableModel.addRow(new Object[]{
                "PED-" + String.format("%04d", numeroPedido++),
                p.getFechaPedido(),
                p.getEstado(),
                p.getEstadoEntrega(),
                "$" + p.getTotal(),
                p.getItems().size()
            });
        }
    }
    
    private void cargarDatosTabla() {
        int row = table.getSelectedRow();
        if (row >= 0 && row < pedidos.size()) {
            Pedido pedido = pedidos.get(row);
            txtFecha.setText(pedido.getFechaPedido().toString());
            txtEstado.setText(pedido.getEstado());
            txtTotal.setText(String.valueOf(pedido.getTotal()));
            txtEstadoEntrega.setText(pedido.getEstadoEntrega());
            
            if (pedido.getDireccionDestino() != null) {
                txtDireccion.setText(pedido.getDireccionDestino().formatoEnvio());
            }
        }
    }
    
    private void generarPedidosEjemplo() {
        // Generar 3 pedidos de ejemplo
        for (int i = 0; i < 3; i++) {
            Direccion dir = new Direccion("Calle " + (i + 1), 100 + i * 100, "Buenos Aires", "CABA", "Argentina", "C1000");
            Pedido pedido = new Pedido(new Date(), dir);
            
            Producto p1 = new Producto("SKU00" + (i + 1), 1000 + i * 500, 10, "Descripción", "Producto " + (i + 1));
            pedido.agregarItem(new ItemCarrito(p1, 1 + i));
            pedido.calcularTotalPedido();
            
            if (i == 0) pedido.actualizarEstado("Procesando");
            if (i == 1) pedido.actualizarEstado("En Camino");
            if (i == 2) pedido.actualizarEstado("Entregado");
            
            pedidos.add(pedido);
        }
        cargarPedidos();
    }
}
