package model;

public class Producto extends AbstractProducto {
    private String nombre;
    private Categoria categoria;
    private Vendedor vendedor;

    public Producto(String sku, double precio, int stock, String descripcion, String nombre) {
        super(sku, precio, stock, descripcion);
        this.nombre = nombre;
    }

    @Override
    public void mostrarDetalle() {
        System.out.println("=== PRODUCTO ===");
        System.out.println("Nombre: " + nombre);
        mostrarInformacion();
        if (categoria != null) {
            System.out.println("Categoría: " + categoria.getNombre());
        }
        if (vendedor != null) {
            System.out.println("Vendedor: " + vendedor.getNombre());
        }
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public Vendedor getVendedor() {
        return vendedor;
    }

    public void setVendedor(Vendedor vendedor) {
        this.vendedor = vendedor;
    }
}