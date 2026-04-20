package model;

public abstract class AbstractProducto implements itf_disponible {
    protected String sku;
    protected double precio;
    protected int stock;
    protected String descripcion;

    public AbstractProducto(String sku, double precio, int stock, String descripcion) {
        this.sku = sku;
        this.precio = precio;
        this.stock = stock;
        this.descripcion = descripcion;
    }

    public abstract void mostrarDetalle();

    public void mostrarInformacion() {
        System.out.println("SKU: " + sku);
        System.out.println("Precio: $" + precio);
        System.out.println("Stock: " + stock);
        System.out.println("Descripción: " + descripcion);
    }

    @Override
    public boolean estaDisponible() {
        return stock > 0;
    }

    @Override
    public void notificarStockBajo() {
        if (stock < 10) {
            System.out.println("ALERTA: Stock bajo para producto " + sku);
        }
    }

    // Getters y Setters
    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}