-- Tabla de usuarios
CREATE TABLE usuarios (
    id VARCHAR(50) PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    fecha_creacion DATE NOT NULL
);

-- Tabla de vendedores
CREATE TABLE vendedores (
    id VARCHAR(50) PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    razon_social VARCHAR(200) NOT NULL,
    rating DOUBLE DEFAULT 0.0,
    fecha_creacion DATE NOT NULL
);

-- Tabla de clientes
CREATE TABLE clientes (
    id VARCHAR(50) PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    saldo_cuenta DOUBLE DEFAULT 0.0,
    fecha_creacion DATE NOT NULL
);

-- Tabla de administradores
CREATE TABLE admins (
    id VARCHAR(50) PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    nivel VARCHAR(50) NOT NULL,
    fecha_creacion DATE NOT NULL
);

-- Tabla de direcciones
CREATE TABLE direcciones (
    id INT AUTO_INCREMENT PRIMARY KEY,
    calle VARCHAR(200) NOT NULL,
    numero INT NOT NULL,
    piso_departamento INT,
    codigo_postal VARCHAR(20) NOT NULL,
    ciudad VARCHAR(100) NOT NULL,
    estado VARCHAR(100) NOT NULL,
    pais VARCHAR(100) NOT NULL,
    referencia TEXT
);

-- Tabla de categorías
CREATE TABLE categorias (
    id VARCHAR(50) PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    descripcion TEXT,
    categoria_padre_id VARCHAR(50),
    FOREIGN KEY (categoria_padre_id) REFERENCES categorias(id) ON DELETE SET NULL
);

-- Tabla de productos
CREATE TABLE productos (
    sku VARCHAR(50) PRIMARY KEY,
    nombre VARCHAR(200) NOT NULL,
    precio DOUBLE NOT NULL,
    stock INT NOT NULL,
    descripcion TEXT,
    categoria_id VARCHAR(50),
    vendedor_id VARCHAR(50),
    FOREIGN KEY (categoria_id) REFERENCES categorias(id) ON DELETE SET NULL,
    FOREIGN KEY (vendedor_id) REFERENCES vendedores(id) ON DELETE CASCADE
);

-- Tabla de diseños
CREATE TABLE disenos (
    id_diseno VARCHAR(50) PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    tipo_producto VARCHAR(100),
    especificaciones TEXT
);

-- Tabla de calzado
CREATE TABLE calzado (
    sku VARCHAR(50) PRIMARY KEY,
    talle DOUBLE NOT NULL,
    marca VARCHAR(100) NOT NULL,
    id_diseno VARCHAR(50),
    FOREIGN KEY (sku) REFERENCES productos(sku) ON DELETE CASCADE,
    FOREIGN KEY (id_diseno) REFERENCES disenos(id_diseno) ON DELETE SET NULL
);

-- Tabla de plantillas
CREATE TABLE plantillas (
    id_plantilla VARCHAR(50) PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    tipo_deporte VARCHAR(100),
    descripcion TEXT
);

-- Tabla de ropa deportiva
CREATE TABLE ropa_deportiva (
    sku VARCHAR(50) PRIMARY KEY,
    talle VARCHAR(10) NOT NULL,
    tipo VARCHAR(100) NOT NULL,
    material VARCHAR(100),
    id_diseno VARCHAR(50),
    id_plantilla VARCHAR(50),
    FOREIGN KEY (sku) REFERENCES productos(sku) ON DELETE CASCADE,
    FOREIGN KEY (id_diseno) REFERENCES disenos(id_diseno) ON DELETE SET NULL,
    FOREIGN KEY (id_plantilla) REFERENCES plantillas(id_plantilla) ON DELETE SET NULL
);

-- Tabla de pedidos
CREATE TABLE pedidos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    fecha_pedido DATE NOT NULL,
    estado VARCHAR(50) NOT NULL,
    estado_entrega VARCHAR(50),
    transportista VARCHAR(100),
    numero_seguimiento VARCHAR(100),
    total DOUBLE NOT NULL,
    cliente_id VARCHAR(50) NOT NULL,
    direccion_destino_id INT NOT NULL,
    FOREIGN KEY (cliente_id) REFERENCES clientes(id) ON DELETE CASCADE,
    FOREIGN KEY (direccion_destino_id) REFERENCES direcciones(id) ON DELETE CASCADE
);

-- Tabla de items del carrito
CREATE TABLE items_carrito (
    id INT AUTO_INCREMENT PRIMARY KEY,
    pedido_id INT NOT NULL,
    producto_sku VARCHAR(50) NOT NULL,
    cantidad INT NOT NULL,
    precio_unitario DOUBLE NOT NULL,
    FOREIGN KEY (pedido_id) REFERENCES pedidos(id) ON DELETE CASCADE,
    FOREIGN KEY (producto_sku) REFERENCES productos(sku) ON DELETE CASCADE
);

-- Tabla de opiniones
CREATE TABLE opiniones (
    id INT AUTO_INCREMENT PRIMARY KEY,
    calificacion INT NOT NULL CHECK (calificacion BETWEEN 1 AND 5),
    comentario TEXT,
    fecha_opinion DATE NOT NULL,
    cliente_id VARCHAR(50) NOT NULL,
    producto_sku VARCHAR(50) NOT NULL,
    FOREIGN KEY (cliente_id) REFERENCES clientes(id) ON DELETE CASCADE,
    FOREIGN KEY (producto_sku) REFERENCES productos(sku) ON DELETE CASCADE
);

-- Tabla de envíos
CREATE TABLE envios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    fecha_estimada DATE NOT NULL,
    transportista VARCHAR(100) NOT NULL,
    nro_seguimiento VARCHAR(100) UNIQUE NOT NULL,
    pedido_id INT NOT NULL,
    FOREIGN KEY (pedido_id) REFERENCES pedidos(id) ON DELETE CASCADE
);

-- Tabla de remitos
CREATE TABLE remitos (
    id_remito VARCHAR(50) PRIMARY KEY,
    fecha_emision DATE NOT NULL,
    estado_entrega VARCHAR(50) NOT NULL,
    transportista VARCHAR(100) NOT NULL,
    firma_receptor VARCHAR(200),
    pedido_id INT NOT NULL,
    direccion_destino_id INT NOT NULL,
    FOREIGN KEY (pedido_id) REFERENCES pedidos(id) ON DELETE CASCADE,
    FOREIGN KEY (direccion_destino_id) REFERENCES direcciones(id) ON DELETE CASCADE
);

-- Tabla de métodos de pago
CREATE TABLE metodos_pago (
    id_metodo VARCHAR(50) PRIMARY KEY,
    tipo VARCHAR(50) NOT NULL,
    alias VARCHAR(100),
    fecha_creacion DATE NOT NULL,
    es_activo BOOLEAN DEFAULT TRUE
);

-- Tabla de almacenamiento
CREATE TABLE almacenamientos (
    id_almacen VARCHAR(50) PRIMARY KEY,
    ubicacion VARCHAR(200) NOT NULL,
    capacidad_total INT NOT NULL,
    stock_actual INT DEFAULT 0
);

-- Tabla de accesos
CREATE TABLE accesos (
    id_acceso VARCHAR(50) PRIMARY KEY,
    fecha_hora DATETIME NOT NULL,
    tipo_acceso VARCHAR(50) NOT NULL,
    resultado VARCHAR(50),
    usuario_id VARCHAR(50),
    FOREIGN KEY (usuario_id) REFERENCES usuarios(id) ON DELETE CASCADE
);

-- Tabla de reportes
CREATE TABLE reportes (
    id_reporte VARCHAR(50) PRIMARY KEY,
    fecha_generacion DATE NOT NULL,
    tipo VARCHAR(100) NOT NULL,
    contenido TEXT
);

-- Tabla de preferencias de clientes
CREATE TABLE preferencias (
    id INT AUTO_INCREMENT PRIMARY KEY,
    cliente_id VARCHAR(50) NOT NULL,
    preferencia VARCHAR(200) NOT NULL,
    FOREIGN KEY (cliente_id) REFERENCES clientes(id) ON DELETE CASCADE
);