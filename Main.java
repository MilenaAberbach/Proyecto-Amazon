import model.*;
import DAOs.*;
import java.util.Date;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA AMAZON - DEMO ===\n");
        
        // 1. EJEMPLO DE GRAFO - Rutas de envío
        System.out.println("1. GRAFO DE RUTAS DE ENVÍO");
        System.out.println("----------------------------");
        GrafoRutas grafoRutas = new GrafoRutas();
        
        // Agregar ciudades
        grafoRutas.agregarCiudad("Buenos Aires");
        grafoRutas.agregarCiudad("Córdoba");
        grafoRutas.agregarCiudad("Rosario");
        grafoRutas.agregarCiudad("Mendoza");
        grafoRutas.agregarCiudad("Santa Fe");
        
        // Agregar rutas con distancias
        grafoRutas.agregarRuta("Buenos Aires", "Rosario", 300);
        grafoRutas.agregarRuta("Buenos Aires", "Córdoba", 700);
        grafoRutas.agregarRuta("Rosario", "Córdoba", 400);
        grafoRutas.agregarRuta("Rosario", "Santa Fe", 170);
        grafoRutas.agregarRuta("Córdoba", "Mendoza", 600);
        
        // Buscar ruta más corta
        List<String> ruta = grafoRutas.rutaMasCorta("Buenos Aires", "Mendoza");
        System.out.println("Ruta más corta de Buenos Aires a Mendoza:");
        System.out.println(ruta);
        System.out.println("Distancia total: " + grafoRutas.calcularCostoRuta(ruta) + " km\n");
        
        // 2. EJEMPLO DE ÁRBOL - Categorías de productos
        System.out.println("2. ÁRBOL DE CATEGORÍAS");
        System.out.println("----------------------");
        
        // Categoría raíz
        Categoria deportes = new Categoria("CAT001", "Deportes", "Artículos deportivos");
        
        // Subcategorías nivel 1
        Categoria calzado = new Categoria("CAT002", "Calzado", "Calzado deportivo");
        Categoria ropa = new Categoria("CAT003", "Ropa", "Ropa deportiva");
        
        deportes.agregarSubcategoria(calzado);
        deportes.agregarSubcategoria(ropa);
        
        // Subcategorías nivel 2
        Categoria zapatillasRunning = new Categoria("CAT004", "Zapatillas Running", "Para correr");
        Categoria zapatillasFutbol = new Categoria("CAT005", "Zapatillas Fútbol", "Para fútbol");
        
        calzado.agregarSubcategoria(zapatillasRunning);
        calzado.agregarSubcategoria(zapatillasFutbol);
        
        System.out.println("Categoría raíz: " + deportes.getNombre());
        System.out.println("Subcategorías: " + deportes.getSubcategorias().size());
        System.out.println("Nivel de 'Zapatillas Running': " + zapatillasRunning.getNivel() + "\n");
        
        // 3. EJEMPLO DE CLASES Y HERENCIA
        System.out.println("3. HERENCIA Y POLIMORFISMO");
        System.out.println("--------------------------");
        
        // Crear vendedor
        Vendedor vendedor1 = new Vendedor(
            "V001", 
            "Nike Store", 
            new Date(), 
            "nike@amazon.com", 
            "pass123",
            "Nike Inc."
        );
        vendedor1.setRating(4.8);
        
        // Crear productos usando polimorfismo
        Producto producto1 = new Producto(
            "PROD001", 
            15000.0, 
            50, 
            "Zapatillas de running de alta calidad",
            "Nike Air Zoom"
        );
        producto1.setCategoria(zapatillasRunning);
        producto1.setVendedor(vendedor1);
        
        // Crear calzado específico
        Calzado calzado1 = new Calzado(
            "CAL001",
            12000.0,
            30,
            "Zapatillas de fútbol profesionales",
            42.0,
            "Adidas"
        );
        
        // Mostrar detalles (polimorfismo en acción)
        producto1.mostrarDetalle();
        System.out.println();
        calzado1.mostrarDetalle();
        System.out.println();
        
        // 4. EJEMPLO DE INTERFACES
        System.out.println("4. INTERFACES (itf_disponible, itf_calculable)");
        System.out.println("-----------------------------------------------");
        
        // Verificar disponibilidad (interfaz itf_disponible)
        System.out.println("¿Producto disponible? " + producto1.estaDisponible());
        producto1.notificarStockBajo();
        
        // Crear pedido y calcular total (interfaz itf_calculable)
        Direccion direccion = new Direccion(
            "Av. Corrientes", 
            1234, 
            "Buenos Aires", 
            "CABA", 
            "Argentina", 
            "C1043"
        );
        
        Cliente cliente1 = new Cliente(
            "C001",
            "Juan Pérez",
            new Date(),
            "juan@email.com",
            "pass456"
        );
        
        Pedido pedido1 = new Pedido(new Date(), direccion);
        
        ItemCarrito item1 = new ItemCarrito(producto1, 2);
        pedido1.agregarItem(item1);
        
        double subtotal = item1.calcularSubtotal();
        double impuesto = pedido1.calcularImpuesto(subtotal);
        double total = pedido1.calcularTotal(subtotal);
        
        System.out.println("\nSubtotal: $" + subtotal);
        System.out.println("Impuesto (21%): $" + impuesto);
        System.out.println("Total: $" + total + "\n");
        
        // 5. EJEMPLO DE COMPOSICIÓN Y AGREGACIÓN
        System.out.println("5. COMPOSICIÓN Y AGREGACIÓN");
        System.out.println("---------------------------");
        
        System.out.println("Pedido contiene " + pedido1.getItems().size() + " items (Composición)");
        System.out.println("Cliente tiene " + cliente1.getPedidos().size() + " pedidos (Agregación)");
        
        cliente1.agregarPedido(pedido1);
        System.out.println("Después de agregar pedido: " + cliente1.getPedidos().size() + " pedidos\n");
        
        // 6. EJEMPLO DE COLECCIONES
        System.out.println("6. USO DE COLECCIONES");
        System.out.println("---------------------");
        
        vendedor1.publicarProducto(producto1);
        System.out.println("Vendedor tiene " + vendedor1.getProductos().size() + " productos");
        
        cliente1.agregarPreferencia("Deportes");
        cliente1.agregarPreferencia("Calzado Running");
        System.out.println("Cliente tiene " + cliente1.getPreferencias().size() + " preferencias\n");
        
        // 7. EJEMPLO DE PATRON SINGLETON (DatabaseConnection)
        System.out.println("7. PATRÓN SINGLETON");
        System.out.println("-------------------");
        System.out.println("Conexión a base de datos usando patrón Singleton");
        System.out.println("(Ver clase DatabaseConnection en lib/)\n");
        
        // 8. EJEMPLO DE PATRON DAO
        System.out.println("8. PATRÓN DAO (Data Access Object)");
        System.out.println("-----------------------------------");
        System.out.println("Ejemplo de uso de DAO para persistencia:");
        System.out.println("- ProductoDAO para gestionar productos");
        System.out.println("- UsuarioDAO para gestionar usuarios");
        System.out.println("- VendedorDAO para gestionar vendedores");
        System.out.println("(Ver todas las clases DAO en DAOs/)\n");
        
        // 9. EJEMPLO DE CLASE ABSTRACTA
        System.out.println("9. CLASES ABSTRACTAS");
        System.out.println("--------------------");
        System.out.println("EntidadPlataforma es abstracta y es heredada por:");
        System.out.println("- AbstractPersona (también abstracta)");
        System.out.println("  - Usuario");
        System.out.println("  - Vendedor");
        System.out.println("  - Cliente");
        System.out.println("  - Admin\n");
        
        System.out.println("AbstractProducto es abstracta y es heredada por:");
        System.out.println("- Producto");
        System.out.println("- Calzado");
        System.out.println("- RopaDeportiva\n");
        
        System.out.println("=== FIN DE LA DEMO ===");
    }
}