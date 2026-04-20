package model;

import java.util.Date;

public class Acceso {
    private String idAcceso;
    private Date fechaHora;
    private String tipoAcceso;
    private String resultado;

    public Acceso(String idAcceso, Date fechaHora, String tipoAcceso) {
        this.idAcceso = idAcceso;
        this.fechaHora = fechaHora;
        this.tipoAcceso = tipoAcceso;
    }

    public void registrarAcceso() {
        this.resultado = "Exitoso";
        System.out.println("Acceso registrado: " + tipoAcceso + " en " + fechaHora);
    }

    public void registrarFallo() {
        this.resultado = "Fallido";
        System.out.println("Intento de acceso fallido: " + tipoAcceso);
    }

    // Getters y Setters
    public String getIdAcceso() {
        return idAcceso;
    }

    public void setIdAcceso(String idAcceso) {
        this.idAcceso = idAcceso;
    }

    public Date getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(Date fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getTipoAcceso() {
        return tipoAcceso;
    }

    public void setTipoAcceso(String tipoAcceso) {
        this.tipoAcceso = tipoAcceso;
    }

    public String getResultado() {
        return resultado;
    }

    public void setResultado(String resultado) {
        this.resultado = resultado;
    }
}