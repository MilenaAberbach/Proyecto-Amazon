package model;

public class Diseno {
    private String idDiseno;
    private String nombre;
    private String tipoProducto;
    private String especificaciones;

    public Diseno(String idDiseno, String nombre, String tipoProducto) {
        this.idDiseno = idDiseno;
        this.nombre = nombre;
        this.tipoProducto = tipoProducto;
    }

    public void mostrarDetalles() {
        System.out.println("=== DISEÑO ===");
        System.out.println("ID: " + idDiseno);
        System.out.println("Nombre: " + nombre);
        System.out.println("Tipo: " + tipoProducto);
        System.out.println("Especificaciones: " + especificaciones);
    }

    // Getters y Setters
    public String getIdDiseno() {
        return idDiseno;
    }

    public void setIdDiseno(String idDiseno) {
        this.idDiseno = idDiseno;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipoProducto() {
        return tipoProducto;
    }

    public void setTipoProducto(String tipoProducto) {
        this.tipoProducto = tipoProducto;
    }

    public String getEspecificaciones() {
        return especificaciones;
    }

    public void setEspecificaciones(String especificaciones) {
        this.especificaciones = especificaciones;
    }
}