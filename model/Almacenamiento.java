package model;

import java.util.HashMap;
import java.util.Map;

public class Almacenamiento {
    private String idAlmacen;
    private String ubicacion;
    private int capacidadTotal;
    private int stockActual;
    private Map<String, Integer> inventario; // SKU -> Cantidad

    public Almacenamiento(String idAlmacen, String ubicacion, int capacidadTotal) {
        this.idAlmacen = idAlmacen;
        this.ubicacion = ubicacion;
        this.capacidadTotal = capacidadTotal;
        this.stockActual = 0;
        this.inventario = new HashMap<>();
    }

    public boolean agregarStock(Producto producto, int cantidad) {
        if (stockActual + cantidad <= capacidadTotal) {
            String sku = producto.getSku();
            inventario.put(sku, inventario.getOrDefault(sku, 0) + cantidad);
            stockActual += cantidad;
            producto.setStock(producto.getStock() + cantidad);
            System.out.println("Stock agregado: " + cantidad + " unidades de " + producto.getNombre());
            return true;
        }
        System.out.println("Capacidad insuficiente en almacén");
        return false;
    }

    public boolean retirarStock(Producto producto, int cantidad) {
        String sku = producto.getSku();
        if (inventario.containsKey(sku) && inventario.get(sku) >= cantidad) {
            inventario.put(sku, inventario.get(sku) - cantidad);
            stockActual -= cantidad;
            producto.setStock(producto.getStock() - cantidad);
            System.out.println("Stock retirado: " + cantidad + " unidades de " + producto.getNombre());
            return true;
        }
        System.out.println("Stock insuficiente");
        return false;
    }

    public int consultarStock(String sku) {
        return inventario.getOrDefault(sku, 0);
    }

    // Getters y Setters
    public String getIdAlmacen() {
        return idAlmacen;
    }

    public void setIdAlmacen(String idAlmacen) {
        this.idAlmacen = idAlmacen;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public int getCapacidadTotal() {
        return capacidadTotal;
    }

    public void setCapacidadTotal(int capacidadTotal) {
        this.capacidadTotal = capacidadTotal;
    }

    public int getStockActual() {
        return stockActual;
    }

    public Map<String, Integer> getInventario() {
        return inventario;
    }
}