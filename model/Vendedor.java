package model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Vendedor extends AbstractPersona {
    private String razonSocial;
    private double rating;
    private List<Producto> productos;

    public Vendedor(String id, String nombre, Date fechaCreacion, String email, String password, String razonSocial) {
        super(id, nombre, fechaCreacion, email, password);
        this.razonSocial = razonSocial;
        this.rating = 0.0;
        this.productos = new ArrayList<>();
    }

    @Override
    public void actualizarPerfil() {
        System.out.println("Perfil de vendedor actualizado: " + razonSocial);
    }

    @Override
    public void notificarActividad() {
        System.out.println("Notificación de ventas enviada a: " + email);
    }

    @Override
    public void mostrarDetalle() {
        System.out.println("=== VENDEDOR ===");
        System.out.println("Razón Social: " + razonSocial);
        System.out.println("Email: " + email);
        System.out.println("Rating: " + rating);
        System.out.println("Productos: " + productos.size());
    }

    public void publicarProducto(Producto prod) {
        productos.add(prod);
        prod.setVendedor(this);
        System.out.println("Producto publicado: " + prod.getNombre());
    }

    // Getters y Setters
    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public List<Producto> getProductos() {
        return productos;
    }
}