package model;

import java.util.ArrayList;
import java.util.List;

// Implementación con Árbol N-ario para categorías y subcategorías
public class Categoria {
    private String id;
    private String nombre;
    private String descripcion;
    private Categoria categoriaPadre;
    private List<Categoria> subcategorias;
    private List<Producto> productos;

    public Categoria(String id, String nombre, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.subcategorias = new ArrayList<>();
        this.productos = new ArrayList<>();
    }

    // Agregar subcategoría (operación de árbol)
    public void agregarSubcategoria(Categoria subcategoria) {
        subcategoria.setCategoriaPadre(this);
        this.subcategorias.add(subcategoria);
    }

    // Obtener todos los productos incluyendo subcategorías (recorrido de árbol)
    public List<Producto> obtenerTodosProductos() {
        List<Producto> todosProductos = new ArrayList<>(this.productos);
        for (Categoria sub : subcategorias) {
            todosProductos.addAll(sub.obtenerTodosProductos());
        }
        return todosProductos;
    }

    // Buscar categoría por nombre (búsqueda en árbol)
    public Categoria buscarCategoria(String nombreBuscado) {
        if (this.nombre.equalsIgnoreCase(nombreBuscado)) {
            return this;
        }
        for (Categoria sub : subcategorias) {
            Categoria resultado = sub.buscarCategoria(nombreBuscado);
            if (resultado != null) {
                return resultado;
            }
        }
        return null;
    }

    // Obtener nivel de profundidad en el árbol
    public int getNivel() {
        int nivel = 0;
        Categoria actual = this.categoriaPadre;
        while (actual != null) {
            nivel++;
            actual = actual.getCategoriaPadre();
        }
        return nivel;
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Categoria getCategoriaPadre() {
        return categoriaPadre;
    }

    public void setCategoriaPadre(Categoria categoriaPadre) {
        this.categoriaPadre = categoriaPadre;
    }

    public List<Categoria> getSubcategorias() {
        return subcategorias;
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public void agregarProducto(Producto producto) {
        this.productos.add(producto);
    }
}