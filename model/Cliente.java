package model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Cliente extends AbstractPersona {
    private double saldoCuenta;
    private List<String> preferencias;
    private List<Pedido> pedidos;

    public Cliente(String id, String nombre, Date fechaCreacion, String email, String password) {
        super(id, nombre, fechaCreacion, email, password);
        this.saldoCuenta = 0.0;
        this.preferencias = new ArrayList<>();
        this.pedidos = new ArrayList<>();
    }

    @Override
    public void actualizarPerfil() {
        System.out.println("Perfil de cliente actualizado: " + nombre);
    }

    @Override
    public void notificarActividad() {
        System.out.println("Notificación de pedido enviada a: " + email);
    }

    @Override
    public void mostrarDetalle() {
        System.out.println("=== CLIENTE ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("Email: " + email);
        System.out.println("Saldo: $" + saldoCuenta);
        System.out.println("Pedidos realizados: " + pedidos.size());
    }

    public void realizarCompra() {
        System.out.println("Compra realizada por: " + nombre);
    }

    public void dejarOpinion(Producto prod, Opinion opc) {
        System.out.println("Opinión dejada para producto: " + prod.getNombre());
    }

    // Getters y Setters
    public double getSaldoCuenta() {
        return saldoCuenta;
    }

    public void setSaldoCuenta(double saldoCuenta) {
        this.saldoCuenta = saldoCuenta;
    }

    public List<String> getPreferencias() {
        return preferencias;
    }

    public void agregarPreferencia(String preferencia) {
        this.preferencias.add(preferencia);
    }

    public List<Pedido> getPedidos() {
        return pedidos;
    }

    public void agregarPedido(Pedido pedido) {
        this.pedidos.add(pedido);
    }
}