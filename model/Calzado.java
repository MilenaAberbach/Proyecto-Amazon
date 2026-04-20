package model;

public class Calzado extends AbstractProducto {
    private double talle;
    private String marca;
    private Diseno diseno;

    public Calzado(String sku, double precio, int stock, String descripcion, double talle, String marca) {
        super(sku, precio, stock, descripcion);
        this.talle = talle;
        this.marca = marca;
    }

    @Override
    public void mostrarDetalle() {
        System.out.println("=== CALZADO ===");
        System.out.println("Marca: " + marca);
        System.out.println("Talle: " + talle);
        mostrarInformacion();
        if (diseno != null) {
            System.out.println("Diseño: " + diseno.getNombre());
        }
    }

    // Getters y Setters
    public double getTalle() {
        return talle;
    }

    public void setTalle(double talle) {
        this.talle = talle;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public Diseno getDiseno() {
        return diseno;
    }

    public void setDiseno(Diseno diseno) {
        this.diseno = diseno;
    }
}