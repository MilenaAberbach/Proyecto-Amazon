package model;

import java.util.Date;

public abstract class AbstractPersona extends EntidadPlataforma {
    protected String email;
    protected String password;
    protected Direccion direccionEnvio;

    public AbstractPersona(String id, String nombre, Date fechaCreacion, String email, String password) {
        super(id, nombre, fechaCreacion);
        this.email = email;
        this.password = password;
    }

    public abstract void actualizarPerfil();
    public abstract void notificarActividad();

    // Getters y Setters
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Direccion getDireccionEnvio() {
        return direccionEnvio;
    }

    public void setDireccionEnvio(Direccion direccionEnvio) {
        this.direccionEnvio = direccionEnvio;
    }
}