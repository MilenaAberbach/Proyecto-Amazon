package model;

import java.util.Date;

public class Envio {
    private Date fechaEstimada;
    private String transportista;
    private String nroSeguimiento;
    private Pedido pedido;

    public Envio(Date fechaEstimada, String transportista, String nroSeguimiento) {
        this.fechaEstimada = fechaEstimada;
        this.transportista = transportista;
        this.nroSeguimiento = nroSeguimiento;
    }

    public void mostrarDetalle() {
        System.out.println("=== ENVÍO ===");
        System.out.println("Transportista: " + transportista);
        System.out.println("Número de seguimiento: " + nroSeguimiento);
        System.out.println("Fecha estimada: " + fechaEstimada);
    }

    public void actualizarEstado(String nuevoEstado) {
        if (pedido != null) {
            pedido.setEstadoEntrega(nuevoEstado);
        }
        System.out.println("Estado de envío actualizado a: " + nuevoEstado);
    }

    public double calcularCostoEnvio() {
        // Lógica simple de costo de envío
        return 500.0;
    }

    public void setTransportista(String transportista) {
        this.transportista = transportista;
    }

    public void setNroSeguimiento(String nroSeguimiento) {
        this.nroSeguimiento = nroSeguimiento;
    }

    // Getters y Setters
    public Date getFechaEstimada() {
        return fechaEstimada;
    }

    public void setFechaEstimada(Date fechaEstimada) {
        this.fechaEstimada = fechaEstimada;
    }

    public String getTransportista() {
        return transportista;
    }

    public String getNroSeguimiento() {
        return nroSeguimiento;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }
}