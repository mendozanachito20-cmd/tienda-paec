package tienda.paec.vista;

import tienda.paec.modelo.Carrito;
import tienda.paec.modelo.ItemCarrito;
import tienda.paec.ui.Estilos;
import tienda.paec.ui.Iconos;
import tienda.paec.ui.ImagenProducto;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.List;

/** Carrito de compras: detalle por producto, cantidades y totales. */
public class CarritoPanel extends JPanel {

    private JPanel listado;
    private VentanaPrincipal ventana;

    public CarritoPanel() {
        initComponents();
        configurar();
    }

    public CarritoPanel(VentanaPrincipal ventana) {
        this();
        conectar(ventana);
    }

    public void conectar(VentanaPrincipal ventana) {
        this.ventana = ventana;
    }

    private void configurar() {
        setBorder(javax.swing.BorderFactory.createEmptyBorder(18, 28, 18, 28));
        lblTituloCarrito.setFont(Estilos.fuente(1, 24));
        lblSubtotalTitulo.setFont(Estilos.fuente(0, 14));
        lblSubtotalValor.setFont(Estilos.fuente(0, 14));
        lblEnvioTitulo.setFont(Estilos.fuente(0, 14));
        lblEnvioValor.setFont(Estilos.fuente(0, 14));
        lblTotalTitulo.setFont(Estilos.fuente(1, 16));
        lblTotalValor.setFont(Estilos.fuente(1, 18));
        setBackground(Estilos.FONDO);
        lblTituloCarrito.setForeground(Estilos.TINTA);

        panelCarta.setBackground(Estilos.BLANCO);
        panelCarta.setBorder(Estilos.tarjeta());
        panelPie.setOpaque(false);
        lblNotaEnvio.setFont(Estilos.texto(11));
        lblNotaEnvio.setForeground(Estilos.TINTA_SUAVE);

        lblSubtotalValor.setText(Estilos.moneda(0));
        lblEnvioValor.setText(Estilos.moneda(Carrito.COSTO_ENVIO));
        lblTotalValor.setText(Estilos.moneda(0));

        listado = new JPanel();
        listado.setOpaque(false);
        listado.setLayout(new BoxLayout(listado, BoxLayout.Y_AXIS));
        scrollListado.setViewportView(listado);
        scrollListado.setBorder(null);
        scrollListado.setOpaque(false);
        scrollListado.getViewport().setOpaque(false);
        scrollListado.getVerticalScrollBar().setUnitIncrement(16);

        btnSeguir.addActionListener(e -> {
            if (ventana != null) {
                ventana.mostrar("catalogo");
            }
        });
        btnContinuar.addActionListener(e -> {
            if (Carrito.get().vacio()) {
                JOptionPane.showMessageDialog(this,
                        "Tu carrito está vacío. Agrega una artesanía desde el catálogo.");
            } else if (ventana != null) {
                ventana.mostrar("pago");
            }
        });
    }

    public void refrescar() {
        listado.removeAll();
        List<ItemCarrito> items = Carrito.get().getItems();
        if (items.isEmpty()) {
            JLabel vacio = Estilos.etiqueta("Tu carrito está vacío. Explora el catálogo de artesanías.",
                    Estilos.texto(14), Estilos.TINTA_SUAVE);
            vacio.setBorder(new EmptyBorder(50, 20, 50, 20));
            vacio.setAlignmentX(CENTER_ALIGNMENT);
            listado.add(vacio);
        } else {
            listado.add(encabezadoTabla());
            for (ItemCarrito item : items) {
                listado.add(fila(item));
            }
        }
        actualizarTotales();
        listado.revalidate();
        listado.repaint();
    }

    private JPanel encabezadoTabla() {
        JPanel cabecera = new JPanel(new GridBagLayout());
        cabecera.setOpaque(false);
        cabecera.setBorder(new MatteBorder(0, 0, 1, 0, Estilos.LINEA));
        GridBagConstraints g = new GridBagConstraints();
        g.gridy = 0;
        g.insets = new Insets(4, 8, 10, 8);
        g.anchor = GridBagConstraints.WEST;

        g.gridx = 0;
        g.weightx = 1;
        g.fill = GridBagConstraints.HORIZONTAL;
        cabecera.add(Estilos.etiqueta("Producto", Estilos.fuente(Font.BOLD, 12), Estilos.TINTA_SUAVE), g);

        g.gridx = 1;
        g.weightx = 0;
        g.fill = GridBagConstraints.NONE;
        g.anchor = GridBagConstraints.CENTER;
        cabecera.add(Estilos.etiqueta("Cantidad", Estilos.fuente(Font.BOLD, 12), Estilos.TINTA_SUAVE), g);

        g.gridx = 2;
        g.anchor = GridBagConstraints.EAST;
        JLabel precio = Estilos.etiqueta("Precio", Estilos.fuente(Font.BOLD, 12), Estilos.TINTA_SUAVE);
        precio.setPreferredSize(new Dimension(90, 16));
        precio.setHorizontalAlignment(SwingConstants.RIGHT);
        cabecera.add(precio, g);

        g.gridx = 3;
        JLabel subtotal = Estilos.etiqueta("Subtotal", Estilos.fuente(Font.BOLD, 12), Estilos.TINTA_SUAVE);
        subtotal.setPreferredSize(new Dimension(96, 16));
        subtotal.setHorizontalAlignment(SwingConstants.RIGHT);
        cabecera.add(subtotal, g);

        g.gridx = 4;
        cabecera.add(Box.createHorizontalStrut(36), g);
        return cabecera;
    }

    private JComponent fila(ItemCarrito item) {
        JPanel fila = new JPanel(new GridBagLayout());
        fila.setOpaque(false);
        fila.setBorder(new MatteBorder(0, 0, 1, 0, new Color(0xEDEBE7)));

        GridBagConstraints g = new GridBagConstraints();
        g.gridy = 0;
        g.insets = new Insets(10, 8, 10, 8);
        g.anchor = GridBagConstraints.CENTER;

        JPanel info = new JPanel(new java.awt.BorderLayout(10, 0));
        info.setOpaque(false);
        info.add(new ImagenProducto(item.getProducto().getImagenUrl(),
                item.getProducto().getNombre(), 64, 48), java.awt.BorderLayout.WEST);

        JPanel textos = new JPanel();
        textos.setOpaque(false);
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
        textos.add(Box.createVerticalGlue());
        textos.add(Estilos.etiqueta(item.getProducto().getNombre(), Estilos.fuente(Font.BOLD, 13), Estilos.TINTA));
        textos.add(Estilos.etiqueta(recortar(item.getProducto().getDescripcion()), Estilos.texto(12), Estilos.TINTA_SUAVE));
        textos.add(Box.createVerticalGlue());
        info.add(textos, java.awt.BorderLayout.CENTER);

        g.gridx = 0;
        g.weightx = 1;
        g.fill = GridBagConstraints.HORIZONTAL;
        fila.add(info, g);

        JSpinner cantidad = new JSpinner(new SpinnerNumberModel(item.getCantidad(), 1,
                Math.max(item.getProducto().getStock(), item.getCantidad()), 1));
        cantidad.setFont(Estilos.texto(13));
        if (cantidad.getEditor() instanceof JSpinner.DefaultEditor editor) {
            editor.getTextField().setFont(Estilos.texto(13));
            editor.getTextField().setHorizontalAlignment(SwingConstants.CENTER);
        }
        cantidad.setPreferredSize(new Dimension(64, 32));
        g.gridx = 1;
        g.weightx = 0;
        g.fill = GridBagConstraints.NONE;
        g.anchor = GridBagConstraints.CENTER;
        fila.add(cantidad, g);

        JLabel precio = Estilos.etiqueta(Estilos.moneda(item.getPrecioUnitario()), Estilos.texto(13), Estilos.TINTA);
        precio.setPreferredSize(new Dimension(90, 20));
        precio.setHorizontalAlignment(SwingConstants.RIGHT);
        g.gridx = 2;
        g.anchor = GridBagConstraints.EAST;
        fila.add(precio, g);

        JLabel subtotal = Estilos.etiqueta(Estilos.moneda(item.getSubtotal()),
                Estilos.fuente(Font.BOLD, 13), Estilos.TINTA);
        subtotal.setPreferredSize(new Dimension(96, 20));
        subtotal.setHorizontalAlignment(SwingConstants.RIGHT);
        g.gridx = 3;
        fila.add(subtotal, g);

        JButton eliminar = new JButton(Iconos.basura(20));
        eliminar.setFocusPainted(false);
        eliminar.setContentAreaFilled(false);
        eliminar.setBorder(new EmptyBorder(4, 8, 4, 8));
        eliminar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        eliminar.setToolTipText("Quitar del carrito");
        g.gridx = 4;
        g.anchor = GridBagConstraints.EAST;
        g.insets = new Insets(10, 0, 10, 4);
        fila.add(eliminar, g);

        cantidad.addChangeListener(e -> {
            int maximo = (Integer) ((SpinnerNumberModel) cantidad.getModel()).getMaximum();
            int valor = (Integer) cantidad.getValue();
            int ajustado = Math.min(Math.max(valor, 1), maximo);
            if (ajustado != valor) {
                cantidad.setValue(ajustado);
                return;
            }
            Carrito.get().cambiarCantidad(item.getProducto().getIdProducto(), ajustado);
            subtotal.setText(Estilos.moneda(item.getSubtotal()));
            actualizarTotales();
            if (ventana != null) {
                ventana.actualizarContador();
            }
        });
        eliminar.addActionListener(e -> {
            Carrito.get().quitar(item.getProducto().getIdProducto());
            refrescar();
            if (ventana != null) {
                ventana.actualizarContador();
            }
        });
        return fila;
    }

    private void actualizarTotales() {
        lblSubtotalValor.setText(Estilos.moneda(Carrito.get().subtotal()));
        lblEnvioValor.setText(Estilos.moneda(Carrito.get().envio()));
        lblTotalValor.setText(Estilos.moneda(Carrito.get().total()));
    }

    private static String recortar(String texto) {
        if (texto == null) {
            return "";
        }
        return texto.length() > 60 ? texto.substring(0, 57) + "..." : texto;
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        lblTituloCarrito = new javax.swing.JLabel();
        panelCarta = new javax.swing.JPanel();
        scrollListado = new javax.swing.JScrollPane();
        panelPie = new javax.swing.JPanel();
        lblNotaEnvio = new javax.swing.JLabel();
        panelResumen = new javax.swing.JPanel();
        lblSubtotalTitulo = new javax.swing.JLabel();
        lblSubtotalValor = new javax.swing.JLabel();
        lblEnvioTitulo = new javax.swing.JLabel();
        lblEnvioValor = new javax.swing.JLabel();
        lblTotalTitulo = new javax.swing.JLabel();
        lblTotalValor = new javax.swing.JLabel();
        panelAcciones = new javax.swing.JPanel();
        btnSeguir = new tienda.paec.ui.BotonSecundario();
        btnContinuar = new tienda.paec.ui.BotonPrimario();

        setBackground(new java.awt.Color(247, 246, 244));
        setLayout(new java.awt.GridBagLayout());

        lblTituloCarrito.setText("Mi Carrito");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        add(lblTituloCarrito, gridBagConstraints);

        panelCarta.setBackground(new java.awt.Color(255, 255, 255));
        panelCarta.setLayout(new java.awt.BorderLayout());

        scrollListado.setBorder(null);
        scrollListado.setOpaque(false);
        panelCarta.add(scrollListado, java.awt.BorderLayout.CENTER);

        panelPie.setLayout(new java.awt.BorderLayout());

        lblNotaEnvio.setText("Envío fijo a todo el país");
        panelPie.add(lblNotaEnvio, java.awt.BorderLayout.WEST);

        panelResumen.setLayout(new java.awt.GridBagLayout());

        lblSubtotalTitulo.setText("Subtotal:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(2, 0, 2, 14);
        panelResumen.add(lblSubtotalTitulo, gridBagConstraints);

        lblSubtotalValor.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblSubtotalValor.setText("$ 0.00");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(2, 0, 2, 0);
        panelResumen.add(lblSubtotalValor, gridBagConstraints);

        lblEnvioTitulo.setText("Envío:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(2, 0, 2, 14);
        panelResumen.add(lblEnvioTitulo, gridBagConstraints);

        lblEnvioValor.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblEnvioValor.setText("$ 50.00");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(2, 0, 2, 0);
        panelResumen.add(lblEnvioValor, gridBagConstraints);

        lblTotalTitulo.setText("Total:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(2, 0, 2, 14);
        panelResumen.add(lblTotalTitulo, gridBagConstraints);

        lblTotalValor.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblTotalValor.setText("$ 0.00");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(2, 0, 2, 0);
        panelResumen.add(lblTotalValor, gridBagConstraints);

        panelPie.add(panelResumen, java.awt.BorderLayout.EAST);

        panelCarta.add(panelPie, java.awt.BorderLayout.SOUTH);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(14, 0, 0, 0);
        add(panelCarta, gridBagConstraints);

        panelAcciones.setLayout(new java.awt.GridBagLayout());

        btnSeguir.setText("Seguir comprando");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        panelAcciones.add(btnSeguir, gridBagConstraints);

        btnContinuar.setText("Continuar compra");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        panelAcciones.add(btnContinuar, gridBagConstraints);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(12, 0, 0, 0);
        add(panelAcciones, gridBagConstraints);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private tienda.paec.ui.BotonPrimario btnContinuar;
    private tienda.paec.ui.BotonSecundario btnSeguir;
    private javax.swing.JLabel lblEnvioTitulo;
    private javax.swing.JLabel lblEnvioValor;
    private javax.swing.JLabel lblNotaEnvio;
    private javax.swing.JLabel lblSubtotalTitulo;
    private javax.swing.JLabel lblSubtotalValor;
    private javax.swing.JLabel lblTituloCarrito;
    private javax.swing.JLabel lblTotalTitulo;
    private javax.swing.JLabel lblTotalValor;
    private javax.swing.JPanel panelAcciones;
    private javax.swing.JPanel panelCarta;
    private javax.swing.JPanel panelPie;
    private javax.swing.JPanel panelResumen;
    private javax.swing.JScrollPane scrollListado;
    // End of variables declaration//GEN-END:variables
}
