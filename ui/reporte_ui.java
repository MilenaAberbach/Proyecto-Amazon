package ui;

import DAOs.ReporteDAO;
import model.Reporte;
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.Date;
import java.util.List;

public class ReporteUI extends JFrame {
    private ReporteDAO reporteDAO;
    private JPanel mainPanel;
    private JTable table;
    private DefaultTableModel tableModel;
    
    private JTextField txtId;
    private JComboBox<String> cboTipo;
    private JTextArea txtContenido;
    
    public ReporteUI() {
        reporteDAO = new ReporteDAO();
        setTitle("Gestión de Reportes");
        setSize(900, 750);
        setLocationRelativeTo(null);
        
        initComponents();
        cargarReportes();
    }
    
    private void initComponents() {
        mainPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        mainPanel.setBackground(new Color(236, 240, 241));
        
        JLabel titleLabel = new JLabel("GESTIÓN DE REPORTES");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setPreferredSize(new Dimension(850, 40));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(titleLabel);
        
        // Panel de formulario
        JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 8));
        formPanel.setPreferredSize(new Dimension(850, 180));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createTitledBorder("Datos del Reporte"));
        
        txtId = new JTextField(20);
        cboTipo = new JComboBox<>(new String[]{
            "Ventas Diarias",
            "Ventas Mensuales",
            "Inventario",
            "Usuarios Activos",
            "Productos más Vendidos",
            "Vendedores Top",
            "Ingresos"
        });
        
        txtContenido = new JTextArea(5, 60);
        txtContenido.setLineWrap(true);
        txtContenido.setWrapStyleWord(true);
        JScrollPane scrollContenido = new JScrollPane(txtContenido);
        scrollContenido.setPreferredSize(new Dimension(800, 90));
        
        formPanel.add(new JLabel("ID Reporte:"));
        formPanel.add(txtId);
        formPanel.add(new JLabel("Tipo de Reporte:"));
        formPanel.add(cboTipo);
        formPanel.add(new JLabel("Contenido:"));
        formPanel.add(scrollContenido);
        
        mainPanel.add(formPanel);
        
        // Botones
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        buttonPanel.setPreferredSize(new Dimension(850, 60));
        
        JButton btnGenerar = createButton("Generar Reporte", new Color(46, 204, 113));
        JButton btnEliminar = createButton("Eliminar", new Color(231, 76, 60));
        JButton btnLimpiar = createButton("Limpiar", new Color(149, 165, 166));
        JButton btnBuscarTipo = createButton("Buscar por Tipo", new Color(241, 196, 15));
        JButton btnRefrescar = createButton("Refrescar", new Color(52, 152, 219));
        JButton btnExportar = createButton("Exportar PDF", new Color(155, 89, 182));
        
        btnGenerar.addActionListener(e -> generarReporte());
        btnEliminar.addActionListener(e -> eliminarReporte());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnBuscarTipo.addActionListener(e -> buscarPorTipo());
        btnRefrescar.addActionListener(e -> cargarReportes());
        btnExportar.addActionListener(e -> exportarPDF());
        
        buttonPanel.add(btnGenerar);
        buttonPanel.add(btnEliminar);
        buttonPanel.add(btnLimpiar);
        buttonPanel.add(btnBuscarTipo);
        buttonPanel.add(btnRefrescar);
        buttonPanel.add(btnExportar);
        
        mainPanel.add(buttonPanel);
        
        // Tabla
        String[] columns = {"ID Reporte", "Tipo", "Fecha Generación"};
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
        scrollPane.setPreferredSize(new Dimension(850, 350));
        mainPanel.add(scrollPane);
        
        add(mainPanel);
    }
    
    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(140, 35));
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setFont(new Font("Arial", Font.BOLD, 11));
        return button;
    }
    
    private void generarReporte() {
        if (validarCampos()) {
            Reporte reporte = new Reporte(
                txtId.getText(),
                new Date(),
                cboTipo.getSelectedItem().toString()
            );
            
            // Simular generación de contenido
            String contenidoGenerado = "Reporte de " + cboTipo.getSelectedItem().toString() + 
                                      "\nGenerado el: " + new Date() + 
                                      "\n\n" + txtContenido.getText();
            reporte.setContenido(contenidoGenerado);
            reporte.generarReporte();
            
            if (reporteDAO.insertar(reporte)) {
                JOptionPane.showMessageDialog(this, "Reporte generado exitosamente");
                cargarReportes();
                limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(this, "Error al generar reporte", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void eliminarReporte() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione un reporte", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, "¿Está seguro de eliminar este reporte?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (reporteDAO.eliminar(txtId.getText())) {
                JOptionPane.showMessageDialog(this, "Reporte eliminado exitosamente");
                cargarReportes();
                limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(this, "Error al eliminar reporte", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void buscarPorTipo() {
        String tipo = (String) JOptionPane.showInputDialog(
            this,
            "Seleccione el tipo de reporte:",
            "Buscar por Tipo",
            JOptionPane.QUESTION_MESSAGE,
            null,
            new String[]{
                "Ventas Diarias",
                "Ventas Mensuales",
                "Inventario",
                "Usuarios Activos",
                "Productos más Vendidos",
                "Vendedores Top",
                "Ingresos"
            },
            "Ventas Diarias"
        );
        
        if (tipo != null) {
            List<Reporte> reportes = reporteDAO.buscarPorTipo(tipo);
            tableModel.setRowCount(0);
            if (!reportes.isEmpty()) {
                for (Reporte r : reportes) {
                    tableModel.addRow(new Object[]{
                        r.getIdReporte(),
                        r.getTipo(),
                        r.getFechaGeneracion()
                    });
                }
            } else {
                JOptionPane.showMessageDialog(this, "No se encontraron reportes de este tipo", "Información", JOptionPane.INFORMATION_MESSAGE);
                cargarReportes();
            }
        }
    }
    
    private void exportarPDF() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione un reporte", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        Reporte reporte = reporteDAO.buscarPorId(txtId.getText());
        if (reporte != null) {
            reporte.exportarPDF();
            JOptionPane.showMessageDialog(this, "Reporte exportado a PDF exitosamente (simulado)");
        }
    }
    
    private void cargarReportes() {
        tableModel.setRowCount(0);
        List<Reporte> reportes = reporteDAO.listarTodos();
        for (Reporte r : reportes) {
            tableModel.addRow(new Object[]{
                r.getIdReporte(),
                r.getTipo(),
                r.getFechaGeneracion()
            });
        }
    }
    
    private void cargarDatosTabla() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            String id = table.getValueAt(row, 0).toString();
            Reporte reporte = reporteDAO.buscarPorId(id);
            if (reporte != null) {
                txtId.setText(reporte.getIdReporte());
                cboTipo.setSelectedItem(reporte.getTipo());
                txtContenido.setText(reporte.getContenido() != null ? reporte.getContenido() : "");
            }
        }
    }
    
    private void limpiarCampos() {
        txtId.setText("");
        cboTipo.setSelectedIndex(0);
        txtContenido.setText("");
    }
    
    private boolean validarCampos() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "El ID del reporte es obligatorio", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }
}
