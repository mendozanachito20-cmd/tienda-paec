-- ============================================================
--  TIENDA EN LÍNEA PAEC
--  Base de datos para XAMPP / phpMyAdmin (MySQL / MariaDB)
--  Importar desde phpMyAdmin > Importar > seleccionar este archivo
-- ============================================================

CREATE DATABASE IF NOT EXISTS tienda_paec
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE tienda_paec;

DROP TABLE IF EXISTS detalle_pedido;
DROP TABLE IF EXISTS pedidos;
DROP TABLE IF EXISTS contactos;
DROP TABLE IF EXISTS productos;

-- ------------------------------------------------------------
-- Artesanías del catálogo
-- ------------------------------------------------------------
CREATE TABLE productos (
  id_producto  INT AUTO_INCREMENT PRIMARY KEY,
  nombre       VARCHAR(120)  NOT NULL,
  descripcion  VARCHAR(255)  NULL,
  precio       DECIMAL(10,2) NOT NULL,
  stock        INT           NOT NULL DEFAULT 0,
  categoria    VARCHAR(60)   NOT NULL,
  imagen_url   VARCHAR(255)  NULL
) ENGINE=InnoDB;

-- ------------------------------------------------------------
-- Pedidos (ticket de compra)
-- ------------------------------------------------------------
CREATE TABLE pedidos (
  id_pedido      INT AUTO_INCREMENT PRIMARY KEY,
  folio_ticket   VARCHAR(40)   NOT NULL UNIQUE,
  fecha          DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
  nombre_cliente VARCHAR(120)  NOT NULL,
  telefono       VARCHAR(30)   NULL,
  metodo_pago    VARCHAR(40)   NOT NULL,
  total          DECIMAL(10,2) NOT NULL
) ENGINE=InnoDB;

-- ------------------------------------------------------------
-- Detalle del pedido (productos comprados)
-- ------------------------------------------------------------
CREATE TABLE detalle_pedido (
  id_detalle      INT AUTO_INCREMENT PRIMARY KEY,
  id_pedido       INT NOT NULL,
  id_producto     INT NOT NULL,
  cantidad        INT NOT NULL,
  precio_unitario DECIMAL(10,2) NOT NULL,
  CONSTRAINT fk_detalle_pedido   FOREIGN KEY (id_pedido)   REFERENCES pedidos(id_pedido)     ON DELETE CASCADE,
  CONSTRAINT fk_detalle_producto FOREIGN KEY (id_producto) REFERENCES productos(id_producto)
) ENGINE=InnoDB;

-- ------------------------------------------------------------
-- Personas / contactos (formulario de contacto)
-- ------------------------------------------------------------
CREATE TABLE contactos (
  id_contacto INT AUTO_INCREMENT PRIMARY KEY,
  nombre      VARCHAR(120) NOT NULL,
  correo      VARCHAR(120) NULL,
  telefono    VARCHAR(30)  NULL,
  mensaje     VARCHAR(500) NULL,
  fecha       DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

-- ------------------------------------------------------------
-- Datos de ejemplo
-- ------------------------------------------------------------
INSERT INTO productos (nombre, descripcion, precio, stock, categoria, imagen_url) VALUES
('Suéter tejido de lana',   'Suéter artesanal tejido a mano con lana de la región.',        350.00, 6,  'Textiles', 'sueter-tejido-de-lana.png'),
('Blusa bordada',           'Blusa de manta con bordado floral hecho a mano.',               280.00, 4,  'Bordados', 'blusa-bordada.png'),
('Gorra bordada',           'Gorra de gabardina con bordado artesanal.',                     150.00, 12, 'Gorras',   'gorra-bordada.png'),
('Guantes de lana',         'Guantes tejidos a dos agujas para clima frío.',                  120.00, 10, 'Guantes',  'guantes-de-lana.png'),
('Chaleco de lana',         'Chaleco tejido artesanal en tonos naturales.',                   320.00, 5,  'Chalecos', 'chaleco-de-lana.png'),
('Cojín bordado',           'Cojín decorativo con bordado tradicional.',                      180.00, 8,  'Bordados', 'cojin-bordado.png'),
('Rebozo de manta',         'Rebozo ligero tejido en telar de cintura.',                      420.00, 3,  'Textiles', 'rebozo-de-manta.png'),
('Gorra de palma',          'Gorra tejida de palma, ideal para el campo.',                    130.00, 9,  'Gorras',   'gorra-de-palma.png'),
('Bufanda tejida',          'Bufanda de lana tejida a mano en tonos cálidos.',                140.00, 7,  'Textiles', 'bufanda-tejida.png'),
('Chaleco bordado',         'Chaleco con bordado floral en la parte frontal.',                360.00, 4,  'Chalecos', 'chaleco-bordado.png');

INSERT INTO contactos (nombre, correo, telefono, mensaje) VALUES
('María López', 'maria.lopez@correo.com', '7221234567', 'Quisiera encargar tres gorras bordadas.'),
('José Ramírez', 'jose.ramirez@correo.com', '7229876543', '¿Hacen envíos a Toluca?');
