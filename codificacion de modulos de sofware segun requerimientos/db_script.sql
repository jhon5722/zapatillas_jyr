-- Script SQL para la base de datos Zapatillas JYR
-- SGBD: MySQL

-- 1. Creación de la base de datos
CREATE DATABASE IF NOT EXISTS `zapatillas_jyr_db`;
USE `zapatillas_jyr_db`;

-- 2. Tabla ZAPATILLA
-- Almacena la información del catálogo de zapatillas
CREATE TABLE IF NOT EXISTS `ZAPATILLA` (
    `id_zapatilla` INT AUTO_INCREMENT PRIMARY KEY,
    `nombre` VARCHAR(100) NOT NULL,
    `marca` VARCHAR(50) NOT NULL,
    `talla` DECIMAL(3, 1) NOT NULL, -- Talla de calzado (ej: 42.5)
    `precio` DECIMAL(10, 2) NOT NULL,
    `stock` INT NOT NULL,
    `descripcion` TEXT,
    CONSTRAINT chk_stock CHECK (stock >= 0),
    CONSTRAINT chk_precio CHECK (precio > 0)
);

-- 3. Tabla USUARIO
-- Almacena la información de clientes y administradores
CREATE TABLE IF NOT EXISTS `USUARIO` (
    `id_usuario` INT AUTO_INCREMENT PRIMARY KEY,
    `nombre` VARCHAR(100) NOT NULL,
    `email` VARCHAR(100) NOT NULL UNIQUE,
    `password` VARCHAR(255) NOT NULL,
    `rol` ENUM('CLIENTE', 'ADMIN') NOT NULL DEFAULT 'CLIENTE'
);

-- 4. Tabla PEDIDO
-- Almacena la información de las órdenes de compra
CREATE TABLE IF NOT EXISTS `PEDIDO` (
    `id_pedido` INT AUTO_INCREMENT PRIMARY KEY,
    `id_usuario` INT NOT NULL,
    `fecha_pedido` TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    `total` DECIMAL(10, 2) NOT NULL,
    `estado` ENUM('PENDIENTE', 'ENVIADO', 'ENTREGADO', 'CANCELADO') NOT NULL DEFAULT 'PENDIENTE',
    FOREIGN KEY (`id_usuario`) REFERENCES `USUARIO`(`id_usuario`)
);

-- 5. Tabla DETALLE_PEDIDO
-- Almacena los ítems de cada pedido
CREATE TABLE IF NOT EXISTS `DETALLE_PEDIDO` (
    `id_detalle` INT AUTO_INCREMENT PRIMARY KEY,
    `id_pedido` INT NOT NULL,
    `id_zapatilla` INT NOT NULL,
    `cantidad` INT NOT NULL,
    `precio_unitario` DECIMAL(10, 2) NOT NULL,
    FOREIGN KEY (`id_pedido`) REFERENCES `PEDIDO`(`id_pedido`),
    FOREIGN KEY (`id_zapatilla`) REFERENCES `ZAPATILLA`(`id_zapatilla`),
    CONSTRAINT chk_cantidad CHECK (cantidad > 0)
);

-- 6. Datos de Prueba (Opcional)

-- Usuarios
INSERT INTO USUARIO (nombre, email, password, rol) VALUES
('Admin JYR', 'admin@jyr.com', 'admin123', 'ADMIN'),
('Cliente Ejemplo', 'cliente@mail.com', 'cliente123', 'CLIENTE');

-- Zapatillas
INSERT INTO ZAPATILLA (nombre, marca, talla, precio, stock, descripcion) VALUES
('Air Max 90', 'Nike', 42.0, 120.000, 50, 'Clásico modelo de running con cámara de aire visible.'),
('Ultraboost 21', 'Adidas', 43.5, 150.000, 30, 'Zapatilla de alto rendimiento para correr con amortiguación Boost.'),
('Old Skool', 'Vans', 40.0, 65.000, 100, 'Modelo icónico de skate con banda lateral.'),
('Chuck Taylor All Star', 'Converse', 41.0, 55.000, 75, 'Zapatilla de lona clásica, estilo atemporal.');
