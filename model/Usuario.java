package model;

import java.util.Date;

public class Usuario extends AbstractPersona {

    public Usuario(String id, String nombre, Date fechaCreacion, String email, String password) {
        super(id, nombre, fechaCreacion, email, password);
    }

    @Override
    public void actualizarPerfil() {
        System.out.println("Perfil de usuario actualizado: " + nombre);
    }

    @Override
    public void notificarActividad() {
        System.out.println("Notificación enviada a: " + email);
    }

    @Override
    public void mostrarDetalle() {
        System.out.println("=== USUARIO ===");
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Email: " + email);
    }

    public void eliminarCuenta() {
        System.out.println("Cuenta eliminada para: " + email);
    }
}