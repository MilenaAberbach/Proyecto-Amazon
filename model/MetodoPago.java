package model;

import java.util.Date;

public class MetodoPago {
    private String idMetodo;
    private String tipo;
    private String alias;
    private Date fechaCreacion;
    private boolean esActivo;

    public MetodoPago(String idMetodo, String tipo, String alias, Date fechaCreacion) {
        this.idMetodo = idMetodo;
        this.tipo = tipo;
        this.alias = alias;
        this.fechaCreacion = fechaCreacion;
        this.esActivo = true;
    }

    public abstract static class procesarPago {
        public static boolean procesar(double monto, Pedido pedido) {
            System.out.println("Procesando pago de $" + monto);
            return true;
        }
    }

    public boolean verificarVigencia() {
        return esActivo;
    }

    public void desactivarMetodo() {
        this.esActivo = false;
        System.out.println("Método de pago desactivado: " + alias);
    }

    // Getters y Setters
    public String getIdMetodo() {
        return idMetodo;
    }

    public void setIdMetodo(String idMetodo) {
        this.idMetodo = idMetodo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getAlias() {
        return alias;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public boolean isEsActivo() {
        return esActivo;
    }

    public void setEsActivo(boolean esActivo) {
        this.esActivo = esActivo;
    }
}