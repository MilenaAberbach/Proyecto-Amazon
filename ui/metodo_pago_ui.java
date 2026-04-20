package ui;

import DAOs.MetodoPagoDAO;
import model.MetodoPago;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.Date;
import java.util.List;

public class MetodoPagoUI extends JFrame {
    private MetodoPagoDAO metodoPagoDAO;
    private JPanel mainPanel;
    private JTable table;
    private DefaultTableModel tableModel;
    
    private JTextField txtId, txtAlias;
    private JComboBox<String> cboTipo;
    private JCheckBox chkActivo;
    
    public MetodoPagoUI() {
        metodoPagoDAO = new MetodoPagoDAO();
        setTitle("Gestión de Métodos de Pago");
        setSize(850, 650);
        setLocationRelativeTo(null);
        
        initComponents();
        cargarMetodosPago();
    }
    
    private void initComponents() {
        mainPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        mainPanel.setBackground(new Color(236, 240, 241));
        
        JLabel titleLabel = new JLabel("GESTIÓN DE MÉTODOS DE PAGO");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setPreferredSize(new Dimension(800, 40));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(titleLabel);
        
        // Panel de formulario
        JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        formPanel.setPreferredSize(new Dimension(800, 100));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createTitledBorder("Datos del Método de Pago"));
        
        txtId = new JTextField(15);
        cboTipo = new JComboBox<>(new String[]{"Tarjeta de Crédito", "Tarjeta de Débito", "PayPal", "Transferencia", "Efectivo"});
        txtAlias = new JTextField(20);
        chkActivo = new JCheckBox("Activo");
        chkActivo.setSelected(true);
        
        formPanel.add(new JLabel("ID Método:"));
        formPanel.add(txtId);
        formPanel.add(new JLabel("Tipo:"));
        formPanel.add(cboTipo);
        formPanel.add(new JLabel("Alias:"));
        formPanel.add(txtAlias);
        formPanel.add(chkActivo);
        
        mainPanel.add(formPanel);
        
        // Botones
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        buttonPanel.setPreferredSize(new Dimension(800, 60));
        
        JButton btnAgregar = createButton("Agregar", new Color(46, 204, 113));
        JButton btnEliminar = createButton("Eliminar", new Color(231, 76, 60));
        JButton btnLimpiar = createButton("Limpiar", new Color(149, 165, 166));
        JButton btnBuscar = createButton("Buscar por ID", new Color(241, 196, 15));
        JButton btnRefrescar = createButton("Refrescar", new Color(52, 152, 219));
        
        btnAgregar.addActionListener(e -> agregarMetodoPago());
        btnEliminar.addActionListener(e -> eliminarMetodoPago());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnBuscar.addActionListener(e -> buscarPorId());
        btnRefrescar.addActionListener(e -> cargarMetodosPago());
        
        buttonPanel.add(btnAgregar);
        buttonPanel.add(btnEliminar);
        buttonPanel.add(btnLimpiar);
        buttonPanel.add(btnBuscar);
        buttonPanel.add(btnRefrescar);
        
        mainPanel.add(buttonPanel);
        
        // Tabla
        String[] columns = {"ID Método", "Tipo", "Alias", "Fecha Creación", "Estado"};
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
        scrollPane.setPreferredSize(new Dimension(800, 370));
        mainPanel.add(scrollPane);
        
        add(mainPanel);
    }
    
    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(130, 35));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        return button;
    }
    
    private void agregarMetodoPago() {
        if (validarCampos()) {
            MetodoPago metodoPago = new MetodoPago(
                txtId.getText(),
                cboTipo.getSelectedItem().toString(),
                txtAlias.getText(),
                new Date()
            );
            metodoPago.setEsActivo(chkActivo.isSelected());
            
            if (metodoPagoDAO.insertar(metodoPago)) {
                JOptionPane.showMessageDialog(this, "Método de pago agregado exitosamente");
                cargarMetodosPago();
                limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(this, "Error al agregar método de pago", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void eliminarMetodoPago() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione un método de pago", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, "¿Está seguro de eliminar este método de pago?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (metodoPagoDAO.eliminar(txtId.getText())) {
                JOptionPane.showMessageDialog(this, "Método de pago eliminado exitosamente");
                cargarMetodosPago();
                limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(this, "Error al eliminar método de pago", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void buscarPorId() {
        String id = JOptionPane.showInputDialog(this, "Ingrese el ID del método:");
        if (id != null && !id.isEmpty()) {
            MetodoPago metodoPago = metodoPagoDAO.buscarPorId(id);
            if (metodoPago != null) {
                txtId.setText(metodoPago.getIdMetodo());
                cboTipo.setSelectedItem(metodoPago.getTipo());
                txtAlias.setText(metodoPago.getAlias());
                chkActivo.setSelected(metodoPago.isEsActivo());
            } else {
                JOptionPane.showMessageDialog(this, "Método de pago no encontrado", "Información", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }
    
    private void cargarMetodosPago() {
        tableModel.setRowCount(0);
        List<MetodoPago> metodosPago = metodoPagoDAO.listarTodos();
        for (MetodoPago mp : metodosPago) {
            tableModel.addRow(new Object[]{
                mp.getIdMetodo(),
                mp.getTipo(),
                mp.getAlias(),
                mp.getFechaCreacion(),
                mp.isEsActivo() ? "Activo" : "Inactivo"
            });
        }
    }
    
    private void cargarDatosTabla() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            txtId.setText(table.getValueAt(row, 0).toString());
            cboTipo.setSelectedItem(table.getValueAt(row, 1).toString());
            txtAlias.setText(table.getValueAt(row, 2).toString());
            chkActivo.setSelected(table.getValueAt(row, 4).toString().equals("Activo"));
        }
    }
    
    private void limpiarCampos() {
        txtId.setText("");
        txtAlias.setText("");
        cboTipo.setSelectedIndex(0);
        chkActivo.setSelected(true);
    }
    
    private boolean validarCampos() {
        if (txtId.getText().isEmpty() || txtAlias.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "ID y Alias son obligatorios", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }
}
