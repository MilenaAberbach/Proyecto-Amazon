package model;

import java.util.Date;

public abstract class EntidadPlataforma {
    protected String id;
    protected String nombre;
    protected Date fechaCreacion;

    public EntidadPlataforma(String id, String nombre, Date fechaCreacion) {
        this.id = id;
        this.nombre = nombre;
        this.fechaCreacion = fechaCreacion;
    }

    public abstract void mostrarDetalle();

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public String getId() {
        return id;
    }
}