package model;

public class RopaDeportiva extends AbstractProducto {
    private String talle;
    private String tipo;
    private String material;
    private Diseno diseno;
    private Plantilla plantilla;

    public RopaDeportiva(String sku, double precio, int stock, String descripcion, String talle, String tipo) {
        super(sku, precio, stock, descripcion);
        this.talle = talle;
        this.tipo = tipo;
    }

    @Override
    public void mostrarDetalle() {
        System.out.println("=== ROPA DEPORTIVA ===");
        System.out.println("Tipo: " + tipo);
        System.out.println("Talle: " + talle);
        System.out.println("Material: " + material);
        mostrarInformacion();
        if (diseno != null) {
            System.out.println("Diseño: " + diseno.getNombre());
        }
    }

    // Getters y Setters
    public String getTalle() {
        return talle;
    }

    public void setTalle(String talle) {
        this.talle = talle;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public Diseno getDiseno() {
        return diseno;
    }

    public void setDiseno(Diseno diseno) {
        this.diseno = diseno;
    }

    public Plantilla getPlantilla() {
        return plantilla;
    }

    public void setPlantilla(Plantilla plantilla) {
        this.plantilla = plantilla;
    }
}