package model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Pedido implements itf_calculable {
    private Date fechaPedido;
    private String estado;
    private List<ItemCarrito> items;
    private Direccion direccionDestino;
    private String estadoEntrega;
    private String transportista;
    private String numeroSeguimiento;
    private double total;

    public Pedido(Date fechaPedido, Direccion direccionDestino) {
        this.fechaPedido = fechaPedido;
        this.direccionDestino = direccionDestino;
        this.estado = "Pendiente";
        this.estadoEntrega = "En preparación";
        this.items = new ArrayList<>();
        this.total = 0.0;
    }

    @Override
    public double calcularImpuesto(double monto) {
        return monto * 0.21; // IVA 21%
    }

    @Override
    public double calcularTotal(double subtotal) {
        double impuesto = calcularImpuesto(subtotal);
        return subtotal + impuesto;
    }

    public void actualizarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
        System.out.println("Estado del pedido actualizado a: " + nuevoEstado);
    }

    public boolean registrarEnvio(String forma) {
        this.estadoEntrega = "Enviado";
        System.out.println("Pedido enviado mediante: " + forma);
        return true;
    }

    public void setFechaPedido(Date fechaPedido) {
        this.fechaPedido = fechaPedido;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public double calcularTotalPedido() {
        double subtotal = 0.0;
        for (ItemCarrito item : items) {
            subtotal += item.calcularSubtotal();
        }
        this.total = calcularTotal(subtotal);
        return this.total;
    }

    public void agregarItem(ItemCarrito item) {
        this.items.add(item);
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getEstado() {
        return estado;
    }

    public Date getFechaPedido() {
        return fechaPedido;
    }

    public List<ItemCarrito> getItems() {
        return items;
    }

    public String getEstadoEntrega() {
        return estadoEntrega;
    }

    public void setEstadoEntrega(String estadoEntrega) {
        this.estadoEntrega = estadoEntrega;
    }

    public String getTransportista() {
        return transportista;
    }

    public void setTransportista(String transportista) {
        this.transportista = transportista;
    }

    public String getNumeroSeguimiento() {
        return numeroSeguimiento;
    }

    public void setNumeroSeguimiento(String numeroSeguimiento) {
        this.numeroSeguimiento = numeroSeguimiento;
    }

    public Direccion getDireccionDestino() {
        return direccionDestino;
    }

    public void setDireccionDestino(Direccion direccionDestino) {
        this.direccionDestino = direccionDestino;
    }
}