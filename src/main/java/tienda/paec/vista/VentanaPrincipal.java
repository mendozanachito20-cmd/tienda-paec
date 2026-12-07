package tienda.paec.vista;

import tienda.paec.modelo.Carrito;
import tienda.paec.modelo.Pedido;
import tienda.paec.ui.Estilos;
import tienda.paec.ui.Iconos;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;

/** Ventana principal: encabezado con navegación y contenedor de todas las pantallas. */
public class VentanaPrincipal extends JFrame {

    private final CardLayout tarjetas = new CardLayout();
    private final JPanel contenedor = new JPanel(tarjetas);
    private final Map<String, JButton> navegacion = new LinkedHashMap<>();

    private final JTextField busqueda;
    private final JButton botonCarrito;
    private final InicioPanel inicio;
    private final CatalogoPanel catalogo;
    private final CarritoPanel carrito;
    private final PagoPanel pago;
    private final ContactosPanel contactos;
    private final RegistroProductoPanel registro;
    private final TicketPanel ticket;

    public VentanaPrincipal() {
        super("Tienda en Línea PAEC");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1240, 830);
        setMinimumSize(new Dimension(1060, 720));
        setLocationRelativeTo(null);

        busqueda = Estilos.campo();
        Estilos.placeholder(busqueda, "Buscar artesanía...");

        botonCarrito = Estilos.secundario("Carrito");
        botonCarrito.setIcon(Iconos.carrito(18));
        botonCarrito.setIconTextGap(8);
        botonCarrito.addActionListener(e -> mostrar("carrito"));

        inicio = new InicioPanel(this);
        catalogo = new CatalogoPanel(this);
        carrito = new CarritoPanel(this);
        pago = new PagoPanel(this);
        contactos = new ContactosPanel(this);
        registro = new RegistroProductoPanel(this);
        ticket = new TicketPanel(this);

        contenedor.setBackground(Estilos.FONDO);
        contenedor.setBorder(new EmptyBorder(10, 28, 24, 28));
        contenedor.add(inicio, "inicio");
        contenedor.add(catalogo, "catalogo");
        contenedor.add(carrito, "carrito");
        contenedor.add(pago, "pago");
        contenedor.add(contactos, "contacto");
        contenedor.add(registro, "registro");
        contenedor.add(ticket, "ticket");

        JPanel raiz = new JPanel(new BorderLayout());
        raiz.setBackground(Estilos.FONDO);
        raiz.add(construirEncabezado(), BorderLayout.NORTH);
        raiz.add(contenedor, BorderLayout.CENTER);
        setContentPane(raiz);

        mostrar("inicio");
        actualizarContador();
    }

    // ------------------------------------------------------------ encabezado
    private JPanel construirEncabezado() {
        JPanel encabezado = new JPanel();
        encabezado.setLayout(new BoxLayout(encabezado, BoxLayout.Y_AXIS));
        encabezado.setBackground(Estilos.BLANCO);

        JPanel filaSuperior = new JPanel(new BorderLayout(16, 0));
        filaSuperior.setBackground(Estilos.BLANCO);
        filaSuperior.setBorder(new EmptyBorder(14, 28, 12, 28));

        JPanel marca = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        marca.setOpaque(false);
        marca.add(new JLabel(Iconos.logo(38)));
        marca.add(Estilos.etiqueta("Tienda en Línea PAEC", Estilos.titulo(21), Estilos.TINTA));
        filaSuperior.add(marca, BorderLayout.WEST);

        JPanel acciones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 0));
        acciones.setOpaque(false);
        busqueda.setPreferredSize(new Dimension(230, 34));
        busqueda.addActionListener(e -> buscar());
        acciones.add(busqueda);

        JButton lupa = new JButton(Iconos.lupa(22));
        lupa.setFocusPainted(false);
        lupa.setContentAreaFilled(false);
        lupa.setBorder(new EmptyBorder(4, 4, 4, 4));
        lupa.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lupa.setToolTipText("Buscar artesanía");
        lupa.addActionListener(e -> buscar());
        acciones.add(lupa);

        acciones.add(botonCarrito);
        filaSuperior.add(acciones, BorderLayout.EAST);
        encabezado.add(filaSuperior);

        JPanel filaNav = new JPanel(new FlowLayout(FlowLayout.LEFT, 26, 0));
        filaNav.setBackground(Estilos.BLANCO);
        filaNav.setBorder(new CompoundBorder(new MatteBorder(1, 0, 1, 0, Estilos.LINEA),
                new EmptyBorder(6, 26, 6, 26)));
        agregarNav(filaNav, "Inicio", "inicio");
        agregarNav(filaNav, "Catálogo", "catalogo");
        agregarNav(filaNav, "Nosotros / Contacto", "contacto");
        encabezado.add(filaNav);
        return encabezado;
    }

    private void agregarNav(JPanel fila, String texto, String clave) {
        JButton boton = new JButton(texto);
        boton.setFocusPainted(false);
        boton.setContentAreaFilled(false);
        boton.setBorder(new EmptyBorder(6, 4, 6, 4));
        boton.setFont(Estilos.texto(14));
        boton.setForeground(Estilos.TINTA_SUAVE);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.addActionListener(e -> mostrar(clave));
        navegacion.put(clave, boton);
        fila.add(boton);
    }

    private void marcarNav(String clave) {
        String activo = "registro".equals(clave) ? "catalogo" : clave;
        for (Map.Entry<String, JButton> entrada : navegacion.entrySet()) {
            boolean seleccionado = entrada.getKey().equals(activo);
            JButton boton = entrada.getValue();
            boton.setFont(seleccionado ? Estilos.fuente(Font.BOLD, 14) : Estilos.texto(14));
            boton.setForeground(seleccionado ? Estilos.TINTA : Estilos.TINTA_SUAVE);
        }
    }

    private void buscar() {
        catalogo.filtrarTexto(Estilos.textoReal(busqueda));
        mostrar("catalogo");
    }

    // ------------------------------------------------------------ navegación
    public void mostrar(String clave) {
        switch (clave) {
            case "catalogo" -> catalogo.recargar();
            case "carrito" -> carrito.refrescar();
            case "pago" -> pago.refrescar();
            case "contacto" -> contactos.recargar();
            default -> {
                // inicio, registro y ticket no necesitan recarga
            }
        }
        tarjetas.show(contenedor, clave);
        marcarNav(clave);
        actualizarContador();
    }

    public void abrirCategoria(String categoria) {
        catalogo.seleccionarCategoria(categoria);
        mostrar("catalogo");
    }

    public void mostrarTicket(Pedido pedido) {
        ticket.mostrarPedido(pedido);
        tarjetas.show(contenedor, "ticket");
        marcarNav("ticket");
        actualizarContador();
    }

    public void actualizarContador() {
        int cantidad = Carrito.get().contar();
        botonCarrito.setText(cantidad == 0 ? "Carrito" : "Carrito (" + cantidad + ")");
    }
}
