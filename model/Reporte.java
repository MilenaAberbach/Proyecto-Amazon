package model;

import java.util.Date;

public class Reporte {
    private String idReporte;
    private Date fechaGeneracion;
    private String tipo;
    private String contenido;

    public Reporte(String idReporte, Date fechaGeneracion, String tipo) {
        this.idReporte = idReporte;
        this.fechaGeneracion = fechaGeneracion;
        this.tipo = tipo;
    }

    public void generarReporte() {
        System.out.println("Generando reporte de tipo: " + tipo);
        this.contenido = "Reporte generado el " + fechaGeneracion;
    }

    public void exportarPDF() {
        System.out.println("Exportando reporte a PDF...");
    }

    public void mostrarResumen() {
        System.out.println("=== REPORTE ===");
        System.out.println("ID: " + idReporte);
        System.out.println("Tipo: " + tipo);
        System.out.println("Fecha: " + fechaGeneracion);
    }

    // Getters y Setters
    public String getIdReporte() {
        return idReporte;
    }

    public void setIdReporte(String idReporte) {
        this.idReporte = idReporte;
    }

    public Date getFechaGeneracion() {
        return fechaGeneracion;
    }

    public void setFechaGeneracion(Date fechaGeneracion) {
        this.fechaGeneracion = fechaGeneracion;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }
}