package ui;

import model.Categoria;
import javax.swing.*;
import javax.swing.tree.*;
import java.awt.*;
import java.util.*;
import java.util.List;

public class CategoriaUI extends JFrame {
    private JPanel mainPanel;
    private JTree tree;
    private DefaultMutableTreeNode root;
    private DefaultTreeModel treeModel;
    private Map<String, Categoria> categorias;
    
    private JTextField txtId, txtNombre, txtDescripcion;
    private JComboBox<String> cboCategoriaPadre;
    
    public CategoriaUI() {
        categorias = new HashMap<>();
        setTitle("Gestión de Categorías");
        setSize(900, 700);
        setLocationRelativeTo(null);
        
        initComponents();
        generarCategoriasEjemplo();
    }
    
    private void initComponents() {
        mainPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        mainPanel.setBackground(new Color(236, 240, 241));
        
        JLabel titleLabel = new JLabel("GESTIÓN DE CATEGORÍAS");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setPreferredSize(new Dimension(850, 40));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        mainPanel.add(titleLabel);
        
        // Panel de formulario
        JPanel formPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        formPanel.setPreferredSize(new Dimension(850, 120));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createTitledBorder("Datos de la Categoría"));
        
        txtId = new JTextField(15);
        txtNombre = new JTextField(20);
        txtDescripcion = new JTextField(30);
        cboCategoriaPadre = new JComboBox<>();
        cboCategoriaPadre.addItem("-- Sin Categoría Padre --");
        
        formPanel.add(new JLabel("ID:"));
        formPanel.add(txtId);
        formPanel.add(new JLabel("Nombre:"));
        formPanel.add(txtNombre);
        formPanel.add(new JLabel("Descripción:"));
        formPanel.add(txtDescripcion);
        formPanel.add(new JLabel("Categoría Padre:"));
        formPanel.add(cboCategoriaPadre);
        
        mainPanel.add(formPanel);
        
        // Botones
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        buttonPanel.setPreferredSize(new Dimension(850, 60));
        
        JButton btnAgregar = createButton("Agregar Categoría", new Color(46, 204, 113));
        JButton btnAgregarSub = createButton("Agregar Subcategoría", new Color(52, 152, 219));
        JButton btnEliminar = createButton("Eliminar", new Color(231, 76, 60));
        JButton btnLimpiar = createButton("Limpiar", new Color(149, 165, 166));
        JButton btnExpandir = createButton("Expandir Todo", new Color(241, 196, 15));
        JButton btnContraer = createButton("Contraer Todo", new Color(230, 126, 34));
        
        btnAgregar.addActionListener(e -> agregarCategoria());
        btnAgregarSub.addActionListener(e -> agregarSubcategoria());
        btnEliminar.addActionListener(e -> eliminarCategoria());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnExpandir.addActionListener(e -> expandirTodo());
        btnContraer.addActionListener(e -> contraerTodo());
        
        buttonPanel.add(btnAgregar);
        buttonPanel.add(btnAgregarSub);
        buttonPanel.add(btnEliminar);
        buttonPanel.add(btnLimpiar);
        buttonPanel.add(btnExpandir);
        buttonPanel.add(btnContraer);
        
        mainPanel.add(buttonPanel);
        
        // Árbol de categorías
        root = new DefaultMutableTreeNode("Categorías");
        treeModel = new DefaultTreeModel(root);
        tree = new JTree(treeModel);
        tree.setFont(new Font("Arial", Font.PLAIN, 13));
        
        tree.addTreeSelectionListener(e -> {
            DefaultMutableTreeNode node = (DefaultMutableTreeNode) tree.getLastSelectedPathComponent();
            if (node != null && node != root) {
                String nombreCategoria = node.getUserObject().toString();
                Categoria cat = categorias.get(nombreCategoria);
                if (cat != null) {
                    txtId.setText(cat.getId());
                    txtNombre.setText(cat.getNombre());
                    txtDescripcion.setText(cat.getDescripcion());
                }
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(tree);
        scrollPane.setPreferredSize(new Dimension(850, 400));
        scrollPane.setBorder(BorderFactory.createTitledBorder("Árbol de Categorías"));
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
    
    private void agregarCategoria() {
        if (validarCampos()) {
            Categoria categoria = new Categoria(txtId.getText(), txtNombre.getText(), txtDescripcion.getText());
            categorias.put(categoria.getNombre(), categoria);
            
            DefaultMutableTreeNode nodo = new DefaultMutableTreeNode(categoria.getNombre());
            root.add(nodo);
            treeModel.reload();
            
            actualizarComboCategoriaPadre();
            
            JOptionPane.showMessageDialog(this, "Categoría agregada exitosamente");
            limpiarCampos();
            expandirTodo();
        }
    }
    
    private void agregarSubcategoria() {
        if (validarCampos()) {
            if (cboCategoriaPadre.getSelectedIndex() == 0) {
                JOptionPane.showMessageDialog(this, "Seleccione una categoría padre", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            String nombrePadre = cboCategoriaPadre.getSelectedItem().toString();
            Categoria categoriaPadre = categorias.get(nombrePadre);
            
            if (categoriaPadre != null) {
                Categoria subcategoria = new Categoria(txtId.getText(), txtNombre.getText(), txtDescripcion.getText());
                categoriaPadre.agregarSubcategoria(subcategoria);
                categorias.put(subcategoria.getNombre(), subcategoria);
                
                // Buscar el nodo padre en el árbol
                DefaultMutableTreeNode nodoPadre = buscarNodo(root, nombrePadre);
                if (nodoPadre != null) {
                    DefaultMutableTreeNode nodoHijo = new DefaultMutableTreeNode(subcategoria.getNombre());
                    nodoPadre.add(nodoHijo);
                    treeModel.reload();
                }
                
                actualizarComboCategoriaPadre();
                
                JOptionPane.showMessageDialog(this, "Subcategoría agregada exitosamente");
                limpiarCampos();
                expandirTodo();
            }
        }
    }
    
    private void eliminarCategoria() {
        DefaultMutableTreeNode node = (DefaultMutableTreeNode) tree.getLastSelectedPathComponent();
        if (node == null || node == root) {
            JOptionPane.showMessageDialog(this, "Seleccione una categoría", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "¿Está seguro de eliminar esta categoría?\nSe eliminarán también sus subcategorías.", 
            "Confirmar", JOptionPane.YES_NO_OPTION);
            
        if (confirm == JOptionPane.YES_OPTION) {
            String nombreCategoria = node.getUserObject().toString();
            categorias.remove(nombreCategoria);
            
            DefaultMutableTreeNode parent = (DefaultMutableTreeNode) node.getParent();
            if (parent != null) {
                treeModel.removeNodeFromParent(node);
            }
            
            actualizarComboCategoriaPadre();
            limpiarCampos();
            
            JOptionPane.showMessageDialog(this, "Categoría eliminada exitosamente");
        }
    }
    
    private DefaultMutableTreeNode buscarNodo(DefaultMutableTreeNode nodo, String nombre) {
        if (nodo.getUserObject().toString().equals(nombre)) {
            return nodo;
        }
        
        for (int i = 0; i < nodo.getChildCount(); i++) {
            DefaultMutableTreeNode hijo = (DefaultMutableTreeNode) nodo.getChildAt(i);
            DefaultMutableTreeNode resultado = buscarNodo(hijo, nombre);
            if (resultado != null) {
                return resultado;
            }
        }
        return null;
    }
    
    private void actualizarComboCategoriaPadre() {
        cboCategoriaPadre.removeAllItems();
        cboCategoriaPadre.addItem("-- Sin Categoría Padre --");
        
        for (String nombre : categorias.keySet()) {
            cboCategoriaPadre.addItem(nombre);
        }
    }
    
    private void expandirTodo() {
        for (int i = 0; i < tree.getRowCount(); i++) {
            tree.expandRow(i);
        }
    }
    
    private void contraerTodo() {
        for (int i = tree.getRowCount() - 1; i >= 0; i--) {
            tree.collapseRow(i);
        }
    }
    
    private void limpiarCampos() {
        txtId.setText("");
        txtNombre.setText("");
        txtDescripcion.setText("");
        cboCategoriaPadre.setSelectedIndex(0);
    }
    
    private boolean validarCampos() {
        if (txtId.getText().isEmpty() || txtNombre.getText().isEmpty() || txtDescripcion.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }
    
    private void generarCategoriasEjemplo() {
        // Categoría principal: Electrónica
        Categoria electronica = new Categoria("CAT001", "Electrónica", "Productos electrónicos");
        categorias.put(electronica.getNombre(), electronica);
        DefaultMutableTreeNode nodoElectronica = new DefaultMutableTreeNode(electronica.getNombre());
        root.add(nodoElectronica);
        
        // Subcategorías de Electrónica
        Categoria computadoras = new Categoria("CAT002", "Computadoras", "Laptops y PCs");
        electronica.agregarSubcategoria(computadoras);
        categorias.put(computadoras.getNombre(), computadoras);
        nodoElectronica.add(new DefaultMutableTreeNode(computadoras.getNombre()));
        
        Categoria celulares = new Categoria("CAT003", "Celulares", "Smartphones y accesorios");
        electronica.agregarSubcategoria(celulares);
        categorias.put(celulares.getNombre(), celulares);
        nodoElectronica.add(new DefaultMutableTreeNode(celulares.getNombre()));
        
        // Categoría principal: Deportes
        Categoria deportes = new Categoria("CAT004", "Deportes", "Artículos deportivos");
        categorias.put(deportes.getNombre(), deportes);
        DefaultMutableTreeNode nodoDeportes = new DefaultMutableTreeNode(deportes.getNombre());
        root.add(nodoDeportes);
        
        // Subcategorías de Deportes
        Categoria ropaDeportiva = new Categoria("CAT005", "Ropa Deportiva", "Indumentaria para deportes");
        deportes.agregarSubcategoria(ropaDeportiva);
        categorias.put(ropaDeportiva.getNombre(), ropaDeportiva);
        nodoDeportes.add(new DefaultMutableTreeNode(ropaDeportiva.getNombre()));
        
        treeModel.reload();
        actualizarComboCategoriaPadre();
        expandirTodo();
    }
}
