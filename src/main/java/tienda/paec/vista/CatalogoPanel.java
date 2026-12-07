package tienda.paec.vista;

import tienda.paec.datos.ProductoDAO;
import tienda.paec.modelo.Carrito;
import tienda.paec.modelo.Producto;
import tienda.paec.ui.Estilos;
import tienda.paec.ui.TarjetaProducto;
import tienda.paec.ui.WrapLayout;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/** Catálogo: filtro por categoría + grilla de tarjetas de producto. */
public class CatalogoPanel extends JPanel {

    private final ProductoDAO productoDAO = new ProductoDAO();
    private final Map<String, JRadioButton> radios = new LinkedHashMap<>();
    private JPanel grilla;
    private VentanaPrincipal ventana;

    private String categoriaActual = "Todas";
    private String filtroTexto = "";

    public CatalogoPanel() {
        initComponents();
        configurar();
    }

    public CatalogoPanel(VentanaPrincipal ventana) {
        this();
        conectar(ventana);
    }

    public void conectar(VentanaPrincipal ventana) {
        this.ventana = ventana;
    }

    private void configurar() {
        setBorder(javax.swing.BorderFactory.createEmptyBorder(18, 28, 18, 28));
        lblTituloCatalogo.setFont(Estilos.fuente(1, 24));
        lblCategoriasFiltro.setFont(Estilos.fuente(1, 14));
        radioTodas.setFont(Estilos.fuente(0, 13));
        radioTextiles.setFont(Estilos.fuente(0, 13));
        radioBordados.setFont(Estilos.fuente(0, 13));
        radioGorras.setFont(Estilos.fuente(0, 13));
        radioGuantes.setFont(Estilos.fuente(0, 13));
        radioChalecos.setFont(Estilos.fuente(0, 13));
        panelFiltros.setPreferredSize(new java.awt.Dimension(190, 10));
        setBackground(Estilos.FONDO);
        lblTituloCatalogo.setForeground(Estilos.TINTA);

        btnRegistrar.addActionListener(e -> {
            if (ventana != null) {
                ventana.mostrar("registro");
            }
        });

        panelFiltros.setBackground(Estilos.BLANCO);
        panelFiltros.setBorder(Estilos.tarjeta());
        lblCategoriasFiltro.setForeground(Estilos.TINTA);

        radios.put("Todas", radioTodas);
        radios.put("Textiles", radioTextiles);
        radios.put("Bordados", radioBordados);
        radios.put("Gorras", radioGorras);
        radios.put("Guantes", radioGuantes);
        radios.put("Chalecos", radioChalecos);

        javax.swing.ButtonGroup grupo = new javax.swing.ButtonGroup();
        for (Map.Entry<String, JRadioButton> entrada : radios.entrySet()) {
            JRadioButton radio = entrada.getValue();
            radio.setOpaque(false);
            radio.setFont(Estilos.texto(13));
            radio.setForeground(Estilos.TINTA);
            radio.setFocusPainted(false);
            radio.setCursor(new Cursor(Cursor.HAND_CURSOR));
            grupo.add(radio);
            radio.addActionListener(evento -> {
                categoriaActual = entrada.getKey();
                if (isShowing()) {
                    recargar();
                }
            });
        }

        grilla = new JPanel(new WrapLayout(FlowLayout.LEFT, 16, 16));
        grilla.setOpaque(false);
        scrollGrilla.setViewportView(grilla);
        scrollGrilla.setBorder(null);
        scrollGrilla.setOpaque(false);
        scrollGrilla.getViewport().setOpaque(false);
        scrollGrilla.getVerticalScrollBar().setUnitIncrement(16);

        lblEstado.setFont(Estilos.texto(13));
        lblEstado.setForeground(Estilos.TINTA_SUAVE);
    }

    public void filtrarTexto(String texto) {
        filtroTexto = texto == null ? "" : texto.trim();
    }

    public void seleccionarCategoria(String categoria) {
        JRadioButton radio = radios.get(categoria);
        if (radio != null) {
            radio.setSelected(true);
            categoriaActual = categoria;
        }
    }

    public void recargar() {
        grilla.removeAll();
        try {
            List<Producto> visibles = productoDAO.listar(categoriaActual).stream()
                    .filter(p -> filtroTexto.isEmpty()
                            || p.getNombre().toLowerCase().contains(filtroTexto.toLowerCase()))
                    .collect(Collectors.toList());

            if (visibles.isEmpty()) {
                lblEstado.setText("No hay artesanías que coincidan con la búsqueda.");
            } else {
                lblEstado.setText(visibles.size() + " artesanía(s) disponible(s)"
                        + (filtroTexto.isEmpty() ? "" : " · filtro: \"" + filtroTexto + "\""));
            }

            for (Producto producto : visibles) {
                grilla.add(new TarjetaProducto(producto, this::agregarAlCarrito));
            }
        } catch (SQLException e) {
            lblEstado.setText("Error de conexión: revisa que MySQL esté encendido en XAMPP.");
            grilla.add(panelError(e));
        }
        grilla.revalidate();
        grilla.repaint();
    }

    private void agregarAlCarrito(Producto producto) {
        Carrito.get().agregar(producto, 1);
        if (ventana != null) {
            ventana.actualizarContador();
        }
        lblEstado.setText("Agregado al carrito: " + producto.getNombre()
                + " · " + Estilos.moneda(producto.getPrecio()));
    }

    private JPanel panelError(SQLException e) {
        JPanel panel = new JPanel();
        panel.setLayout(new javax.swing.BoxLayout(panel, javax.swing.BoxLayout.Y_AXIS));
        panel.setBackground(Estilos.BLANCO);
        panel.setBorder(new CompoundBorder(new Estilos.BordeRedondeado(Estilos.LINEA, 16),
                new EmptyBorder(20, 22, 20, 22)));

        JLabel mensaje = new JLabel("<html><div style='width:520px'><b>No se pudo conectar con MySQL</b><br>"
                + "<br><br> Abre el panel de control de XAMPP y enciende <b>Apache</b> y <b>MySQL</b>.<br>");
        mensaje.setFont(Estilos.texto(13));
        mensaje.setForeground(Estilos.TINTA);
        mensaje.setAlignmentX(LEFT_ALIGNMENT);
        panel.add(mensaje);
        panel.add(javax.swing.Box.createVerticalStrut(14));

        JButton reintentar = Estilos.primario("Reintentar conexión");
        reintentar.setAlignmentX(LEFT_ALIGNMENT);
        reintentar.addActionListener(evento -> recargar());
        panel.add(reintentar);
        return panel;
    }

    private static String escapar(String texto) {
        if (texto == null) {
            return "";
        }
        return texto.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        lblTituloCatalogo = new javax.swing.JLabel();
        btnRegistrar = new tienda.paec.ui.BotonSecundario();
        panelFiltros = new javax.swing.JPanel();
        lblCategoriasFiltro = new javax.swing.JLabel();
        radioTodas = new javax.swing.JRadioButton();
        radioTextiles = new javax.swing.JRadioButton();
        radioBordados = new javax.swing.JRadioButton();
        radioGorras = new javax.swing.JRadioButton();
        radioGuantes = new javax.swing.JRadioButton();
        radioChalecos = new javax.swing.JRadioButton();
        rellenoFiltros = new javax.swing.JLabel();
        scrollGrilla = new javax.swing.JScrollPane();
        lblEstado = new javax.swing.JLabel();

        setBackground(new java.awt.Color(247, 246, 244));
        setLayout(new java.awt.GridBagLayout());

        lblTituloCatalogo.setText("Catálogo");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        add(lblTituloCatalogo, gridBagConstraints);

        btnRegistrar.setText("+ Registrar artesanía");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        add(btnRegistrar, gridBagConstraints);

        panelFiltros.setBackground(new java.awt.Color(255, 255, 255));
        panelFiltros.setLayout(new java.awt.GridBagLayout());

        lblCategoriasFiltro.setText("Categorías");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 10, 0);
        panelFiltros.add(lblCategoriasFiltro, gridBagConstraints);

        radioTodas.setSelected(true);
        radioTodas.setText("Todas");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 4, 0);
        panelFiltros.add(radioTodas, gridBagConstraints);

        radioTextiles.setText("Textiles");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 4, 0);
        panelFiltros.add(radioTextiles, gridBagConstraints);

        radioBordados.setText("Bordados");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 4, 0);
        panelFiltros.add(radioBordados, gridBagConstraints);

        radioGorras.setText("Gorras");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 4, 0);
        panelFiltros.add(radioGorras, gridBagConstraints);

        radioGuantes.setText("Guantes");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 4, 0);
        panelFiltros.add(radioGuantes, gridBagConstraints);

        radioChalecos.setText("Chalecos");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 6;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        panelFiltros.add(radioChalecos, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 7;
        gridBagConstraints.weighty = 1.0;
        panelFiltros.add(rellenoFiltros, gridBagConstraints);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTH;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(14, 0, 0, 0);
        add(panelFiltros, gridBagConstraints);

        scrollGrilla.setBorder(null);
        scrollGrilla.setOpaque(false);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(14, 18, 0, 0);
        add(scrollGrilla, gridBagConstraints);

        lblEstado.setText(" ");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(8, 18, 0, 0);
        add(lblEstado, gridBagConstraints);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private tienda.paec.ui.BotonSecundario btnRegistrar;
    private javax.swing.JLabel lblCategoriasFiltro;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JLabel lblTituloCatalogo;
    private javax.swing.JPanel panelFiltros;
    private javax.swing.JRadioButton radioBordados;
    private javax.swing.JRadioButton radioChalecos;
    private javax.swing.JRadioButton radioGorras;
    private javax.swing.JRadioButton radioGuantes;
    private javax.swing.JRadioButton radioTextiles;
    private javax.swing.JRadioButton radioTodas;
    private javax.swing.JLabel rellenoFiltros;
    private javax.swing.JScrollPane scrollGrilla;
    // End of variables declaration//GEN-END:variables
}
