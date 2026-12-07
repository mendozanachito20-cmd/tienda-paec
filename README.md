# Tienda en Línea PAEC

Aplicación de escritorio para la venta de artesanías de la comunidad: catálogo con fotos reales, carrito con control de inventario, pago y emisión de ticket.

## Características

- Catálogo de artesanías con filtro por categoría y búsqueda.
- Carrito de compras que respeta el stock disponible.
- Tres formas de pago: contra entrega, transferencia SPEI (con CLABE) y tarjeta.
- Ticket con folio único, fecha, desglose de productos y descarga en archivo de texto.
- Registro de nuevas artesanías con foto elegida desde archivo.
- Formulario de contacto de la comunidad.

## Tecnologías

- Java 17 (Swing) con interfaz diseñada en NetBeans
- MySQL 8 (XAMPP) y JDBC
- Maven

## Requisitos

- JDK 17
- MySQL 8 o XAMPP con el servicio MySQL encendido
- NetBeans (recomendado) o Maven

## Cómo ejecutar

1. Abrir phpMyAdmin e importar `basedatos/tienda_paec.sql`.
2. Si la base ya existía de una versión anterior, ejecutar también `basedatos/actualizar-imagenes.sql`.
3. Abrir el proyecto en NetBeans (Archivo → Abrir proyecto → `pom.xml`) o compilar con `mvn package`.
4. Revisar el usuario y contraseña de MySQL en `src/main/java/tienda/paec/datos/Conexion.java` (por defecto `root` sin contraseña, como en XAMPP).
5. Ejecutar la clase `tienda.paec.Main`.

## Estructura

```
basedatos/         Scripts SQL de la base de datos
src/main/java/     Código fuente (modelo, datos, vista, ui)
src/main/resources Recursos e imágenes del catálogo
GUIA.md            Guía paso a paso del proyecto
```

## Documentación

- `GUIA.md`: pasos de instalación y uso.
- `ENTREGA-FASE-FINAL.docx`: documentación general del proyecto.
- `FASE4-FASE5-TiendaPAEC.docx`: pruebas de calidad, despliegue y mantenimiento.

## Equipo

Proyecto PAEC — Programación Orientada a Objetos.
