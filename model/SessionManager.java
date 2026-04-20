package model;

public class SessionManager {
    private static Usuario usuarioActual;
    private static Admin adminActual;
    private static Vendedor vendedorActual;
    private static String tipoUsuario; // "Usuario", "Administrador", "Vendedor"
    private static String idUsuario;
    private static String nombreUsuario;
    
    // Iniciar sesión como Usuario
    public static void iniciarSesionUsuario(Usuario usuario) {
        usuarioActual = usuario;
        tipoUsuario = "Usuario";
        idUsuario = usuario.getId();
        nombreUsuario = usuario.getNombre();
    }
    
    // Iniciar sesión como Admin
    public static void iniciarSesionAdmin(Admin admin) {
        adminActual = admin;
        tipoUsuario = "Administrador";
        idUsuario = admin.getId();
        nombreUsuario = admin.getNombre();
    }
    
    // Iniciar sesión como Vendedor
    public static void iniciarSesionVendedor(Vendedor vendedor) {
        vendedorActual = vendedor;
        tipoUsuario = "Vendedor";
        idUsuario = vendedor.getId();
        nombreUsuario = vendedor.getNombre();
    }
    
    // Verificar si hay sesión activa
    public static boolean hayUsuarioLogueado() {
        return tipoUsuario != null;
    }
    
    // Verificar roles
    public static boolean esAdmin() {
        return "Administrador".equals(tipoUsuario);
    }
    
    public static boolean esVendedor() {
        return "Vendedor".equals(tipoUsuario);
    }
    
    public static boolean esUsuario() {
        return "Usuario".equals(tipoUsuario);
    }
    
    // Getters
    public static String getTipoUsuario() {
        return tipoUsuario;
    }
    
    public static String getIdUsuario() {
        return idUsuario;
    }
    
    public static String getNombreUsuario() {
        return nombreUsuario;
    }
    
    public static Usuario getUsuarioActual() {
        return usuarioActual;
    }
    
    public static Admin getAdminActual() {
        return adminActual;
    }
    
    public static Vendedor getVendedorActual() {
        return vendedorActual;
    }
    
    // Cerrar sesión
    public static void cerrarSesion() {
        usuarioActual = null;
        adminActual = null;
        vendedorActual = null;
        tipoUsuario = null;
        idUsuario = null;
        nombreUsuario = null;
    }
    
    // Mostrar información de sesión
    public static String getInfoSesion() {
        if (!hayUsuarioLogueado()) {
            return "Sin sesión activa";
        }
        return tipoUsuario + ": " + nombreUsuario + " (ID: " + idUsuario + ")";
    }
}