package model;

import java.util.Date;

public class Admin extends Usuario {
    private String nivel;
    private String[] permisos;

    public Admin(String id, String nombre, Date fechaCreacion, String email, String password, String nivel) {
        super(id, nombre, fechaCreacion, email, password);
        this.nivel = nivel;
    }

    @Override
    public void mostrarDetalle() {
        System.out.println("=== ADMINISTRADOR ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("Email: " + email);
        System.out.println("Nivel: " + nivel);
    }

    public void gestionarUsuarios() {
        System.out.println("Gestionando usuarios del sistema...");
    }

    public void generarReportes() {
        System.out.println("Generando reportes del sistema...");
    }

    // Getters y Setters
    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public String[] getPermisos() {
        return permisos;
    }

    public void setPermisos(String[] permisos) {
        this.permisos = permisos;
    }
}