# Tienda en Línea PAEC · Artesanías La Concepción de los Baños

Aplicación de escritorio hecha en **Java 17 + Swing + MySQL** para que el grupo artesanal venda sus piezas: catálogo con fotos, carrito con control de inventario, pago por transferencia SPEI y ticket con folio único.

- **Sitio del proyecto (en línea):** https://mendozanachito20-cmd.github.io/tienda-paec/
- **Descargar base de datos:** [basedatos/tienda_paec.sql](basedatos/tienda_paec.sql)

![Catálogo](docs/img/catalogo.png)

## Lo que hace el programa

- **Catálogo** con fotos de las piezas, precio y existencias.
- **Registro de productos** para dar de alta piezas nuevas.
- **Carrito** que descuenta stock y no permite vender más de lo disponible.
- **Pago por SPEI** con CLABE y confirmación del pedido.
- **Ticket** con folio único, fecha, desglose y totales (se puede descargar en texto).
- **Contactos** de artesanos y clientes.

![Carrito](docs/img/carrito.png)

## Requisitos

- Java 17 (JDK)
- MySQL 8 (incluido en XAMPP)
- NetBeans o Maven

## Cómo ejecutarlo

1. **Enciende MySQL** desde el Panel de Control de XAMPP.
2. Abre **phpMyAdmin** e importa la base de datos: pestaña *Importar* → [basedatos/tienda_paec.sql](basedatos/tienda_paec.sql).
3. Abre el proyecto en **NetBeans** (Archivo → Abrir proyecto → carpeta `TiendaPAEC-FINAL`).
4. Si tu MySQL tiene contraseña u otro puerto, ajústalo en
   [`Conexion.java`](src/main/java/tienda/paec/datos/Conexion.java) (usuario `root`, sin contraseña por defecto).
5. Ejecuta la clase **`tienda.paec.Main`**.

## Contenido del repositorio

| Carpeta / archivo | Qué contiene |
|---|---|
| `src/main/java` | Código fuente (modelo, datos/DAO, interfaz Swing) |
| `src/main/resources` | Fotos de portada y de los productos |
| `basedatos/` | Scripts SQL para crear e importar la base de datos |
| `docs/` | Página web del proyecto (publicada con GitHub Pages) |
| `documentos/` | Guía ilustrada para artesanos y plan de mantenimiento |
| `respaldos/` | Ejemplo de respaldo semanal de la base de datos |
| `pom.xml` | Configuración de Maven y conector de MySQL |

## Documentación

- [Guía ilustrada para artesanos](documentos/Guia-artesanos-ilustrada.docx)
- [Plan de mantenimiento preventivo](documentos/Plan-de-mantenimiento.docx)
- [Guía del proyecto](GUIA.md)

## Mantenimiento

El plan de mantenimiento incluye respaldos semanales de la base de datos (conservando los últimos 8), revisión mensual de stock y precios, actualizaciones por temporada y una bitácora de respaldos. Ver [Plan-de-mantenimiento.docx](documentos/Plan-de-mantenimiento.docx) y el ejemplo en [respaldos/](respaldos/).

## Capturas

| Registro de producto | Ticket |
|---|---|
| ![Registro](docs/img/registro.png) | ![Ticket](docs/img/ticket.png) |
