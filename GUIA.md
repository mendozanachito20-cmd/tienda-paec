# Tienda en Línea PAEC — Guía del proyecto

Aplicación de escritorio en **Java Swing** con **base de datos MySQL (XAMPP / phpMyAdmin)** que reproduce el boceto de la tienda de artesanías: página principal, catálogo, carrito, panel de pago, ticket, tarjeta de producto y registro de artesanías y contactos.

---

## 1. Qué incluye el proyecto

| Pantalla del boceto | Clase | Conecta con la base de datos |
|---|---|---|
| Página Principal (Inicio) | `vista/InicioPanel.java` | — (navegación) |
| Catálogo de Productos | `vista/CatalogoPanel.java` | `SELECT` en `productos` |
| Tarjeta de Producto | `ui/TarjetaProducto.java` | Usa los datos del producto |
| Carrito de Compras | `vista/CarritoPanel.java` | — (carrito en memoria) |
| Panel de Pago | `vista/PagoPanel.java` | `INSERT` en `pedidos` + `detalle_pedido` y descuenta `stock` |
| Vista del Ticket | `vista/TicketPanel.java` | Muestra el pedido guardado y lo descarga en .txt |
| Diagrama de Base de Datos | `basedatos/tienda_paec.sql` | Crea las 4 tablas |
| (Extra) Registrar artesanía | `vista/RegistroProductoPanel.java` | `INSERT` en `productos` |
| (Extra) Nosotros / Contacto | `vista/ContactosPanel.java` | `INSERT` y `SELECT` en `contactos` |

También incluye: encabezado con navegación, buscador por nombre, filtro por categoría (Textiles, Bordados, Gorras, Guantes, Chalecos), contador del carrito, descuento automático de stock y validaciones básicas.

> **Fase final documentada.** El archivo `ENTREGA-FASE-FINAL.docx` contiene el despliegue en hosting con HTTPS, la guía ilustrada de capacitación (fotos, precios, folio), el plan de respaldos semanales y la lista de verificación de cierre. La foto de la iglesia (`src/main/resources/tienda/paec/recursos/portada-iglesia.png`) aparece en la portada y en el encabezado de Nosotros/Contacto.

> **Cada pantalla es un JPanel Form real de NetBeans.** Junto a cada `XxxPanel.java` hay un `XxxPanel.form` con el diseño visual, así que al abrirlo en NetBeans se ve la pestaña **Diseño (Design)** con los componentes colocados, no solo el código. Ver la sección 10.

---

## 2. Requisitos

| Herramienta | Versión recomendada |
|---|---|
| XAMPP (Apache + MySQL/MariaDB) | Cualquiera reciente |
| Apache NetBeans | 17 o superior |
| JDK | **17 o superior** (el código usa `switch` con flechas y `instanceof` con patrón) |
| Conector JDBC de MySQL | `mysql-connector-j 8.4.0` (Maven lo descarga solo) |

> El proyecto se entrega como proyecto **Maven** (archivo `pom.xml`). Así el conector de MySQL se descarga automáticamente al abrirlo en NetBeans.

> **Si lo abres en otra computadora:** este paquete **no incluye la carpeta `target/`**, porque las clases `.class` se generan con la versión de Java de cada máquina. Si alguna vez copias el proyecto, nunca copies `target/`; ábrelo y pulsa **Clean and Build** (martillo con escoba) para que NetBeans lo compile con su propio JDK. El `pom.xml` compila con `release 17`, así que funciona con JDK 17 o superior.

---

## 3. Paso 1 — Crear la base de datos en XAMPP / phpMyAdmin

1. Abre el **Panel de Control de XAMPP** y pulsa **Start** en `Apache` y en `MySQL`.
2. Entra a [http://localhost/phpmyadmin](http://localhost/phpmyadmin).
3. Ve a la pestaña **Importar**.
4. Con **Choose File / Seleccionar archivo**, elige `TiendaPAEC-FINAL/basedatos/tienda_paec.sql`.
5. Pulsa **Continuar / Importar**. Se creará la base `tienda_paec` con sus tablas y datos de ejemplo.

Debes ver 4 tablas:

```
productos (1) ─────< detalle_pedido >───── (1) pedidos
  id_producto PK        id_detalle PK           id_pedido PK
  nombre                id_pedido FK            folio_ticket
  descripcion           id_producto FK          fecha
  precio                cantidad                nombre_cliente
  stock                 precio_unitario         telefono
  categoria                                     metodo_pago
  imagen_url                                    total

contactos  (tabla independiente)
  id_contacto PK · nombre · correo · telefono · mensaje · fecha
```

La tabla `productos` viene con 10 artesanías de ejemplo y `contactos` con 2 personas, para que el catálogo y la lista no aparezcan vacíos.

---

## 4. Paso 2 — Abrir el proyecto en Apache NetBeans

### Opción A — Proyecto Maven (recomendada)

1. Abre NetBeans y elige **File → Open Project…**.
2. Selecciona la carpeta **`TiendaPAEC-FINAL`** (la que contiene `pom.xml`) y pulsa **Open Project**.
3. Espera a que termine **“Resolving dependencies”** (descarga `mysql-connector-j`).
4. Clic derecho sobre el proyecto → **Clean and Build** (martillo con escoba). Sin este paso el Diseñador puede quejarse de los botones `BotonPrimario` / `BotonSecundario`.
5. Clic derecho sobre el proyecto → **Run** (o **F6**). Si NetBeans pide la clase principal, escribe: `tienda.paec.Main`.

### Opción B — Proyecto Java Application (Ant)

Si tu profesor exige un proyecto “Java Application” clásico:

1. **File → New Project → Java with Ant → Java Application**, nombre `TiendaPAEC`.
2. Copia la carpeta `tienda` completa (de `src/main/java`) dentro de `src` del nuevo proyecto.
3. Descarga `mysql-connector-j-8.4.0.jar` (sitio oficial de MySQL o desde la carpeta `~/.m2` si ya lo descargó Maven).
4. Clic derecho en **Libraries → Add JAR/Folder…** y agrega el jar.
5. Clic derecho en `Main.java` → **Run File**.

---

## 5. Paso 3 — Configurar la conexión (solo si es necesario)

Abre `src/main/java/tienda/paec/datos/Conexion.java`:

```java
private static final String URL =
        "jdbc:mysql://localhost:3306/tienda_paec"
        + "?useSSL=false"
        + "&allowPublicKeyRetrieval=true"
        + "&serverTimezone=America/Mexico_City"
        + "&characterEncoding=UTF-8";
private static final String USUARIO = "root";
private static final String CONTRASENA = "";
```

- Por defecto funciona con XAMPP: usuario `root` **sin contraseña** y puerto `3306`.
- Si tu MySQL tiene contraseña, escríbela en `CONTRASENA`.
- Si usas otro puerto, cámbialo en la URL.

---

## 6. Paso 4 — Ejecutar y probar el flujo completo

1. **Inicio** → botón **Comprar ahora** (o el menú **Catálogo**). Deben cargarse las 10 artesanías.
2. Filtra por categoría con los radios de la izquierda y prueba el buscador del encabezado (Enter o lupa).
3. Pulsa **Agregar** en una tarjeta → el botón del encabezado muestra `Carrito (n)`.
4. Abre **Carrito**: cambia cantidades (spinner), elimina con el bote de basura y revisa Subtotal / Envío / Total.
5. **Continuar compra** → escribe nombre y teléfono → elige **Contra Entrega**, **Transferencia SPEI** o **Tarjeta** → **Confirmar Pago**.
6. Aparece el **Ticket** con folio `#TK-año-mes-día-hora...`. Pulsa **Descargar Ticket**: se guarda un `.txt` en `Documentos\TicketsPAEC`.
7. En phpMyAdmin verifica que apareció la fila en `pedidos`, sus líneas en `detalle_pedido` y que el `stock` de `productos` disminuyó.
8. **Nosotros / Contacto**: llena el formulario → **Enviar mensaje** → la persona aparece en la tabla y en la tabla `contactos`.
9. **Catálogo → + Registrar artesanía**: guarda un producto nuevo con categoría, precio, stock y foto. Con **Elegir imagen…** se abre el explorador de archivos; la foto se copia a `C:\Users\<tu usuario>\PAEC-imagenes` y aparece en el catálogo.

> Las 10 artesanías de ejemplo ya incluyen fotografías dentro de `src/main/resources/tienda/paec/recursos/productos`. Si ya habías importado la base de datos antes, ejecuta también `basedatos/actualizar-imagenes.sql` en phpMyAdmin para llenar la columna `imagen_url` (si no, el catálogo igual muestra las fotos porque las busca por el nombre del producto).

---

## 7. Estructura del proyecto

```
TiendaPAEC-FINAL/
├── pom.xml                          → proyecto Maven + conector MySQL
├── basedatos/
│   ├── tienda_paec.sql              → script para phpMyAdmin
│   └── actualizar-imagenes.sql      → llena imagen_url si ya importaste la BD
└── src/main/java/tienda/paec/
    ├── Main.java                    → punto de entrada
    ├── datos/                       → conexión y DAO (SQL)
    │   ├── Conexion.java
    │   ├── ProductoDAO.java         → listar / insertar / actualizarStock
    │   ├── PedidoDAO.java           → registrar pedido (transacción)
    │   └── ContactoDAO.java         → registrar / listar contactos
    ├── modelo/                      → clases de datos
    │   ├── Producto.java
    │   ├── ItemCarrito.java
    │   ├── Pedido.java
    │   ├── Contacto.java
    │   └── Carrito.java             → carrito compartido (singleton)
    ├── ui/                          → componentes visuales reutilizables
    │   ├── Estilos.java             → colores, fuentes, bordes redondeados
    │   ├── BotonPrimario.java       → botón negro tipo píldora (bean del Diseñador)
    │   ├── BotonSecundario.java     → botón blanco con contorno (bean del Diseñador)
    │   ├── Iconos.java              → íconos dibujados (logo, ropa, carrito…)
    │   ├── ImagenUtil.java          → carga de fotos (archivo, URL o recursos)
    │   ├── FotoRedondeada.java      → foto de portada recortada en esquinas
    │   ├── ImagenProducto.java      → imagen o marcador de foto
    │   ├── TarjetaProducto.java     → tarjeta del catálogo
    │   └── WrapLayout.java          → grilla que ajusta filas
    └── vista/                       → pantallas (JPanel Form = .java + .form)
        ├── VentanaPrincipal.java    → JFrame + CardLayout + navegación
        ├── InicioPanel.java  + InicioPanel.form
        ├── CatalogoPanel.java + CatalogoPanel.form
        ├── CarritoPanel.java + CarritoPanel.form
        ├── PagoPanel.java + PagoPanel.form
        ├── TicketPanel.java + TicketPanel.form
        ├── ContactosPanel.java + ContactosPanel.form
        └── RegistroProductoPanel.java + RegistroProductoPanel.form
```

---

## 8. Cómo se conecta con la base de datos

- **Catálogo:** `ProductoDAO.listar(categoria)` hace `SELECT … FROM productos` (opcionalmente con `WHERE categoria = ?`) y arma las tarjetas. Se recarga cada vez que entras al catálogo, así refleja cambios de stock o productos nuevos.
- **Registrar artesanía:** `ProductoDAO.insertar(producto)` hace `INSERT INTO productos (…)`.
- **Pago:** `PedidoDAO.registrar(...)` trabaja en **una transacción**:
  1. `INSERT INTO pedidos` (folio `TK-…`, fecha, cliente, teléfono, método, total).
  2. `INSERT INTO detalle_pedido` por cada producto (cantidad y precio unitario).
  3. `UPDATE productos SET stock = GREATEST(stock - ?, 0)`.
  Si algo falla, hace `rollback()` y no queda nada a medias.
- **Contactos:** `ContactoDAO.registrar(...)` hace `INSERT INTO contactos` y `listar()` llena la tabla de “Personas registradas”.

Todas las consultas usan `PreparedStatement` con parámetros `?` (evita inyección SQL).

---

## 9. Correspondencia con el boceto

- **Encabezado fijo** con logotipo (roseta dibujada), nombre “Tienda en Línea PAEC”, buscador, carrito y menú Inicio / Catálogo / Nosotros-Contacto.
- **Inicio:** portada con imagen de marcador, título “Artesanías de La Concepción de los Baños”, botón “Comprar ahora” y las 5 categorías con íconos.
- **Catálogo:** columna de categorías + tarjetas con imagen, nombre, precio y botón “Agregar”.
- **Carrito:** tabla Producto | Cantidad | Precio | Subtotal con bote de basura, Subtotal/Envío/Total y botones “Seguir comprando” / “Continuar compra”.
- **Pago:** tres métodos seleccionables (Contra Entrega, Transferencia SPEI, Tarjeta), datos del cliente y “Confirmar Pago”.
- **Ticket:** check, “¡Compra realizada!”, folio, fecha, detalle, total y “Descargar Ticket”.
- **Tarjeta de producto:** imagen, nombre, precio, “Agregar al carrito”.
- **Base de datos:** tablas `productos`, `pedidos` y `detalle_pedido` con las mismas columnas del diagrama, más `contactos`.

Notas de comportamiento:
- El **envío** es fijo de **$50.00** cuando hay productos (`Carrito.COSTO_ENVIO`).
- El **folio** se genera como `TK-` + fecha y hora (`yyyyMMddHHmmss`).
- Las **imágenes** son opcionales: si la URL está vacía o falla, se dibuja el marcador de foto del boceto (montaña + sol).

---

## 10. Ver las pantallas en el Diseñador (JPanel Form)

Las 7 pantallas ya vienen como **JPanel Form**: cada `XxxPanel.java` tiene su gemelo `XxxPanel.form` (el XML del diseño). Por eso el Diseñador de NetBeans puede mostrar la ventanita con los componentes, igual que en tus prácticas anteriores.

### Cómo abrirlo

1. Abre el proyecto y expande **Source Packages → tienda.paec.vista**.
2. Haz **doble clic** en `InicioPanel` (o en cualquier `XxxPanel`).
3. En el editor aparecen las pestañas **Source** y **Design**. Pulsa **Design**.

Si solo ves código, significa que NetBeans abrió el archivo como texto: clic derecho sobre el archivo → **Open** (o **Open With → Form Editor**) y vuelve a la pestaña **Design**.

> El archivo `.form` y el `.java` deben tener **el mismo nombre** y estar en la misma carpeta. Si renombras uno, renombra el otro; si borras el `.form`, NetBeans ya no muestra el diseño.

### Cómo está organizado cada formulario

Cada formulario usa **GridBagLayout** (el mismo del ejemplo `ejersiciosuma.form`), de modo que lo que ves en el Diseñador es idéntico a lo que se ejecuta. El código está dividido en tres zonas:

| Zona | Qué contiene | ¿Se edita a mano? |
|---|---|---|
| `//GEN-BEGIN:initComponents` … `//GEN-END:initComponents` | Creación de componentes y sus `GridBagConstraints` | **No** (el Diseñador lo regenera) |
| `configurar()` | Colores, fuentes, íconos, textos, eventos | **Sí**, aquí va tu lógica |
| `conectar(VentanaPrincipal)` | Guarda la referencia para navegar entre pantallas | Sí |

Cada pantalla tiene **dos constructores**: `public XxxPanel()` (vacío, el que usa el Diseñador) y `public XxxPanel(VentanaPrincipal ventana)` (el que usa la aplicación para poder navegar).

Para que el Diseñador pueda dibujar los botones negros y blancos del boceto, se crearon dos *beans* en `ui/`: `BotonPrimario` y `BotonSecundario`. Ambos tienen constructor sin argumentos, requisito del Diseñador; al arrastrarlos o al verlos en el formulario se pintan con el estilo del boceto.

### Si quieres rediseñar una pantalla

1. Abre el `XxxPanel` en **Design**.
2. Mueve/agrega componentes con la paleta (Labels, Text Field, Combo Box, Spinner, Table, Scroll Pane…).
3. Ponles nombre con clic derecho → **Change Variable Name** (por ejemplo `txtNombre`).
4. Guarda: NetBeans regenera `initComponents()`.
5. Agrega la lógica (DAO, eventos propios) en `configurar()`, **nunca** dentro de `initComponents()`.

Los DAO que debes llamar desde los eventos son los mismos de siempre: `ProductoDAO` (catálogo y registro), `PedidoDAO` (pago/ticket) y `ContactoDAO` (contactos).

---

## 11. Errores comunes y solución

| Error que aparece | Causa | Solución |
|---|---|---|
| `Communications link failure` | MySQL apagado | XAMPP → Start MySQL |
| `Unknown database 'tienda_paec'` | No se importó el SQL | Importar `basedatos/tienda_paec.sql` |
| `Access denied for user 'root'@'localhost'` | Contraseña incorrecta | Escribir la contraseña en `Conexion.java` |
| `Public Key Retrieval is not allowed` | Falta parámetro | Ya está incluido `allowPublicKeyRetrieval=true` |
| `The server time zone value … is unrecognized` | Falta zona horaria | Ya está incluido `serverTimezone` |
| `No suitable driver found for jdbc:mysql…` | Falta el conector | Maven: recalcular dependencias; Ant: agregar el jar a Libraries |
| El puerto 3306 está ocupado | Otro MySQL/servicio | Detenerlo o cambiar el puerto en la URL |
| NetBeans no ejecuta (`main class not set`) | Sin clase principal | Run con clase principal `tienda.paec.Main` |

---

## 12. Siguientes mejoras sugeridas

- Login de administrador para que “Registrar artesanía” no sea público.
- Subir imágenes locales (copiarlas a `src/main/resources/img` en lugar de URL).
- Generar el ticket en PDF (iText / OpenPDF) en vez de `.txt`.
- Historial de pedidos con `PedidoDAO.listarRecientes(...)` (ya incluido) en una pantalla de reportes.
- Paginación o `LIMIT` en catálogos grandes.
