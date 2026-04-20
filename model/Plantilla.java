package model;

public class Plantilla {
    private String idPlantilla;
    private String nombre;
    private String tipoDeporte;
    private String descripcion;

    public Plantilla(String idPlantilla, String nombre, String tipoDeporte) {
        this.idPlantilla = idPlantilla;
        this.nombre = nombre;
        this.tipoDeporte = tipoDeporte;
    }

    public void mostrarInfo() {
        System.out.println("Plantilla: " + nombre);
        System.out.println("Deporte: " + tipoDeporte);
        System.out.println("Descripción: " + descripcion);
    }

    // Getters y Setters
    public String getIdPlantilla() {
        return idPlantilla;
    }

    public void setIdPlantilla(String idPlantilla) {
        this.idPlantilla = idPlantilla;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipoDeporte() {
        return tipoDeporte;
    }

    public void setTipoDeporte(String tipoDeporte) {
        this.tipoDeporte = tipoDeporte;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}