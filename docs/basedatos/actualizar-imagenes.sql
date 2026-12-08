-- ============================================================
-- Tienda en Línea PAEC
-- Actualiza la columna imagen_url de los productos ya cargados
-- para que el catálogo muestre las fotos incluidas en el proyecto.
-- Úsalo solo si ya habías importado tienda_paec.sql antes.
-- ============================================================
USE tienda_paec;

UPDATE productos SET imagen_url = 'sueter-tejido-de-lana.png' WHERE nombre = 'Suéter tejido de lana';
UPDATE productos SET imagen_url = 'blusa-bordada.png'         WHERE nombre = 'Blusa bordada';
UPDATE productos SET imagen_url = 'gorra-bordada.png'         WHERE nombre = 'Gorra bordada';
UPDATE productos SET imagen_url = 'guantes-de-lana.png'       WHERE nombre = 'Guantes de lana';
UPDATE productos SET imagen_url = 'chaleco-de-lana.png'       WHERE nombre = 'Chaleco de lana';
UPDATE productos SET imagen_url = 'cojin-bordado.png'         WHERE nombre = 'Cojín bordado';
UPDATE productos SET imagen_url = 'rebozo-de-manta.png'       WHERE nombre = 'Rebozo de manta';
UPDATE productos SET imagen_url = 'gorra-de-palma.png'        WHERE nombre = 'Gorra de palma';
UPDATE productos SET imagen_url = 'bufanda-tejida.png'        WHERE nombre = 'Bufanda tejida';
UPDATE productos SET imagen_url = 'chaleco-bordado.png'       WHERE nombre = 'Chaleco bordado';
