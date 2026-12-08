-- ============================================================
--  RESPALDO DE DATOS · TIENDA EN LÍNEA
--  Artesanías La Concepción de los Baños
--  Generado: 2026-12-07 · Respaldo semanal de la base de datos
-- ------------------------------------------------------------
--  Contenido: catálogo (productos), artesanos, pedidos y detalle.
--  Los precios están guardados en centavos (28000 = $280.00).
--  Nota: por seguridad, este respaldo no incluye contraseñas;
--  los artesanos pueden volver a registrarse si se restaura.
--  Para restaurar: ejecutar este archivo sobre una base vacía
--  con las tablas ya creadas.
-- ============================================================

BEGIN;

-- Catálogo de artesanías
INSERT INTO productos (id, nombre, descripcion, precio, stock, categoria, imagen, creado_en) VALUES
('134c2dde-b251-41aa-ae8f-f962b505f6ec', 'Blusa bordada', 'Blusa de manta con bordado floral hecho a mano.', 28000, 3, 'Bordados', 'blusa-bordada.jpg', '2026-12-08 00:52:27.42616+00'),
('cc1dc5c3-a21f-41ac-acab-05594feffcd7', 'Bufanda tejida', 'Bufanda de lana tejida a mano en tonos cálidos.', 14000, 3, 'Textiles', 'bufanda-tejida.jpg', '2026-12-08 00:52:27.42616+00'),
('5e017bb9-4bfe-4809-a063-4292d6e93796', 'Chaleco bordado', 'Chaleco con bordado floral en la parte frontal.', 36000, 4, 'Chalecos', 'chaleco-bordado.jpg', '2026-12-08 00:52:27.42616+00'),
('93c48955-35f5-4b4b-8050-73ece2854d96', 'Chaleco de lana', 'Chaleco tejido artesanal en tonos naturales.', 32000, 5, 'Chalecos', 'chaleco-de-lana.jpg', '2026-12-08 00:52:27.42616+00'),
('e0580d6e-148b-42e3-9b12-ae3997f7abe5', 'Cojín bordado', 'Cojín decorativo con bordado tradicional.', 18000, 8, 'Bordados', 'cojin-bordado.jpg', '2026-12-08 00:52:27.42616+00'),
('0c735a77-d80a-4a2a-92a4-f28dd9299463', 'Gorra bordada', 'Gorra de gabardina con bordado artesanal.', 15000, 12, 'Gorras', 'gorra-bordada.jpg', '2026-12-08 00:52:27.42616+00'),
('23d0fd23-de9b-4393-b451-f002147f2f1a', 'Gorra de palma', 'Gorra tejida de palma, ideal para el campo.', 13000, 9, 'Gorras', 'gorra-de-palma.jpg', '2026-12-08 00:52:27.42616+00'),
('92883ecb-5984-4bf8-bfb1-fc352f7996df', 'Guantes de lana', 'Guantes tejidos a dos agujas para clima frío.', 12000, 9, 'Guantes', 'guantes-de-lana.jpg', '2026-12-08 00:52:27.42616+00'),
('250cd230-e68e-44ad-8ad1-b3e4cb253a09', 'Rebozo de manta', 'Rebozo ligero tejido en telar de cintura.', 42000, 3, 'Textiles', 'rebozo-de-manta.jpg', '2026-12-08 00:52:27.42616+00'),
('ded56643-121f-456c-b271-2e5269c0abec', 'Suéter tejido de lana', 'Suéter artesanal tejido a mano con lana de la región.', 35000, 6, 'Textiles', 'sueter-tejido-de-lana.jpg', '2026-12-08 00:52:27.42616+00');

-- Artesanos registrados (sin contraseñas)
INSERT INTO artesanos (id, nombre, correo, telefono, comunidad, creado_en) VALUES
('0e42e44e-5d96-4b00-a0f0-7959bd5e0c64', 'Jose Ignacio', 'mendozanachito@gmail.com', '7121022415', 'La Concepcion de los baños', '2026-12-08 01:10:25.086214+00'),
('8b45e97e-f1a9-41d4-9689-6130a985f875', 'Rosa Martínez', 'rosa.prueba@correo.com', '7225551234', 'La Concepción de los Baños', '2026-12-08 00:53:22.956188+00');

-- Pedidos
INSERT INTO pedidos (id, folio, artesano_id, cliente, telefono, direccion, total, estado, creado_en) VALUES
('44d3a298-180e-48a1-b7fe-9ccd7fd7a0da', 'TK-20261207-185343-5499', '8b45e97e-f1a9-41d4-9689-6130a985f875', 'Rosa Martínez', '7225551234', 'Calle Principal 5, La Concepción', 28000, 'pendiente', '2026-12-08 00:53:43.963216+00'),
('ad4a9418-b9e0-4626-a8ad-4328f22c3fb9', 'TK-20261207-185539-2948', '8b45e97e-f1a9-41d4-9689-6130a985f875', 'Prueba Repeticion', '7220000000', 'Calle Prueba 1', 12000, 'pendiente', '2026-12-08 00:55:39.160011+00'),
('e419fc6f-5209-4b65-b928-aa41f0f5a5fc', 'TK-20261207-191124-6229', '0e42e44e-5d96-4b00-a0f0-7959bd5e0c64', 'Jose Ignacio', '7121022415', 'La Concepcion de los baños', 56000, 'pendiente', '2026-12-08 01:11:24.489413+00');

-- Detalle de cada pedido
INSERT INTO detalle_pedido (id, pedido_id, producto_id, nombre_producto, cantidad, precio_unitario) VALUES
('8fda44bb-08ce-461f-9a39-f1e14a93211f', 'ad4a9418-b9e0-4626-a8ad-4328f22c3fb9', '92883ecb-5984-4bf8-bfb1-fc352f7996df', 'Guantes de lana', 1, 12000),
('c3ef37db-5028-413d-8c20-5b4460dd2695', 'e419fc6f-5209-4b65-b928-aa41f0f5a5fc', 'cc1dc5c3-a21f-41ac-acab-05594feffcd7', 'Bufanda tejida', 4, 14000),
('f0886dad-4908-4353-9861-03ccc2556f65', '44d3a298-180e-48a1-b7fe-9ccd7fd7a0da', '134c2dde-b251-41aa-ae8f-f962b505f6ec', 'Blusa bordada', 1, 28000);

COMMIT;
