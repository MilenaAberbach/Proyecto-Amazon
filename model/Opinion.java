package model;

import java.util.Date;

public class Opinion {
    private int calificacion;
    private String comentario;
    private Date fechaOpinion;
    private String nombreUsuario;
    private Cliente cliente;
    private Producto producto;

    public Opinion(int calificacion, String comentario, Date fechaOpinion, Cliente cliente, Producto producto) {
        this.calificacion = calificacion;
        this.comentario = comentario;
        this.fechaOpinion = fechaOpinion;
        this.cliente = cliente;
        this.producto = producto;
        this.nombreUsuario = cliente.getNombre();
    }

    public void mostrarDetalle() {
        System.out.println("=== OPINIÓN ===");
        System.out.println("Usuario: " + nombreUsuario);
        System.out.println("Calificación: " + calificacion + "/5");
        System.out.println("Comentario: " + comentario);
        System.out.println("Fecha: " + fechaOpinion);
    }

    public int getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(int calificacion) {
        if (calificacion >= 1 && calificacion <= 5) {
            this.calificacion = calificacion;
        }
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public Date getFechaOpinion() {
        return fechaOpinion;
    }

    public void setFechaOpinion(Date fechaOpinion) {
        this.fechaOpinion = fechaOpinion;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Producto getProducto() {
        return producto;
    }
}