package model;

import java.util.Date;

public class Remito {
    private String idRemito;
    private Date fechaEmision;
    private Direccion direccionDestino;
    private String estadoEntrega;
    private String transportista;
    private String firmaReceptor;
    private Pedido pedido;

    public Remito(String idRemito, Date fechaEmision, Direccion direccionDestino, String transportista) {
        this.idRemito = idRemito;
        this.fechaEmision = fechaEmision;
        this.direccionDestino = direccionDestino;
        this.transportista = transportista;
        this.estadoEntrega = "Pendiente";
    }

    public void actualizarEstado(String nuevoEstado) {
        this.estadoEntrega = nuevoEstado;
        System.out.println("Estado del remito actualizado a: " + nuevoEstado);
    }

    public boolean registrarEntrega(String firma) {
        this.firmaReceptor = firma;
        this.estadoEntrega = "Entregado";
        System.out.println("Remito entregado. Firma: " + firma);
        return true;
    }

    public String generarEtiquetaEnvio() {
        StringBuilder etiqueta = new StringBuilder();
        etiqueta.append("REMITO: ").append(idRemito).append("\n");
        etiqueta.append("Fecha: ").append(fechaEmision).append("\n");
        etiqueta.append("Destino:\n").append(direccionDestino.formatoEnvio());
        etiqueta.append("\nTransportista: ").append(transportista);
        return etiqueta.toString();
    }

    // Getters y Setters
    public String getIdRemito() {
        return idRemito;
    }

    public void setIdRemito(String idRemito) {
        this.idRemito = idRemito;
    }

    public Date getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(Date fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public Direccion getDireccionDestino() {
        return direccionDestino;
    }

    public void setDireccionDestino(Direccion direccionDestino) {
        this.direccionDestino = direccionDestino;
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

    public String getFirmaReceptor() {
        return firmaReceptor;
    }

    public void setFirmaReceptor(String firmaReceptor) {
        this.firmaReceptor = firmaReceptor;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }
}