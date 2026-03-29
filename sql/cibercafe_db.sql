-- ============================================================
-- BASE DE DATOS: CiberCafe
-- Proyecto: Sistema de Gestión CiberCafe
-- Evidencia: GA7-220501096-AA2-EV01
-- ============================================================

CREATE DATABASE IF NOT EXISTS cibercafe_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_general_ci;

USE cibercafe_db;

-- -----------------------------------------------------------
-- Tabla: clientes
-- -----------------------------------------------------------
CREATE TABLE IF NOT EXISTS clientes (
    id_cliente    INT          NOT NULL AUTO_INCREMENT,
    nombre        VARCHAR(80)  NOT NULL,
    apellido      VARCHAR(80)  NOT NULL,
    cedula        VARCHAR(20)  NOT NULL UNIQUE,
    correo        VARCHAR(100),
    telefono      VARCHAR(20),
    fecha_registro DATETIME    DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id_cliente)
) ENGINE=InnoDB;

-- -----------------------------------------------------------
-- Tabla: equipos
-- -----------------------------------------------------------
CREATE TABLE IF NOT EXISTS equipos (
    id_equipo     INT          NOT NULL AUTO_INCREMENT,
    numero_equipo INT          NOT NULL UNIQUE,
    descripcion   VARCHAR(150),
    estado        ENUM('disponible','ocupado','mantenimiento') DEFAULT 'disponible',
    PRIMARY KEY (id_equipo)
) ENGINE=InnoDB;

-- -----------------------------------------------------------
-- Tabla: servicios
-- -----------------------------------------------------------
CREATE TABLE IF NOT EXISTS servicios (
    id_servicio   INT          NOT NULL AUTO_INCREMENT,
    nombre        VARCHAR(80)  NOT NULL,
    descripcion   VARCHAR(200),
    precio_hora   DECIMAL(10,2) NOT NULL,
    PRIMARY KEY (id_servicio)
) ENGINE=InnoDB;

-- -----------------------------------------------------------
-- Tabla: sesiones  (registro de uso)
-- -----------------------------------------------------------
CREATE TABLE IF NOT EXISTS sesiones (
    id_sesion     INT          NOT NULL AUTO_INCREMENT,
    id_cliente    INT          NOT NULL,
    id_equipo     INT          NOT NULL,
    id_servicio   INT          NOT NULL,
    hora_inicio   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
    hora_fin      DATETIME,
    total_pagar   DECIMAL(10,2),
    PRIMARY KEY (id_sesion),
    FOREIGN KEY (id_cliente)  REFERENCES clientes(id_cliente),
    FOREIGN KEY (id_equipo)   REFERENCES equipos(id_equipo),
    FOREIGN KEY (id_servicio) REFERENCES servicios(id_servicio)
) ENGINE=InnoDB;

-- -----------------------------------------------------------
-- Datos iniciales de prueba
-- -----------------------------------------------------------
INSERT INTO clientes (nombre, apellido, cedula, correo, telefono) VALUES
    ('Carlos',  'Ramírez',  '1001234567', 'carlos@email.com',  '3001234567'),
    ('Ana',     'López',    '1009876543', 'ana@email.com',     '3109876543'),
    ('Pedro',   'Martínez', '1005551234', 'pedro@email.com',   '3205551234');

INSERT INTO equipos (numero_equipo, descripcion, estado) VALUES
    (1, 'PC Escritorio Intel Core i5', 'disponible'),
    (2, 'PC Escritorio Intel Core i7', 'disponible'),
    (3, 'PC Escritorio AMD Ryzen 5',   'disponible'),
    (4, 'PC Escritorio AMD Ryzen 7',   'mantenimiento');

INSERT INTO servicios (nombre, descripcion, precio_hora) VALUES
    ('Internet Básico',   'Navegación web y correo',          2500.00),
    ('Internet + Office', 'Internet con suite Office',        3500.00),
    ('Gaming',            'Internet con juegos instalados',   5000.00),
    ('Impresión',         'Servicio de impresión por hoja',    500.00);
