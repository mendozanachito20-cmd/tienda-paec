package tienda.paec.vista;

import tienda.paec.modelo.ItemCarrito;
import tienda.paec.modelo.Pedido;
import tienda.paec.ui.Estilos;
import tienda.paec.ui.Iconos;

import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.MatteBorder;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.format.DateTimeFormatter;

/** Vista del ticket después de confirmar la compra. */
public class TicketPanel extends JPanel {

    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private JPanel filas;
    private VentanaPrincipal ventana;
    private Pedido pedidoActual;

    public TicketPanel() {
        initComponents();
        configurar();
    }

    public TicketPanel(VentanaPrincipal ventana) {
        this();
        conectar(ventana);
    }

    public void conectar(VentanaPrincipal ventana) {
        this.ventana = ventana;
    }

    private void configurar() {
        setBorder(javax.swing.BorderFactory.createEmptyBorder(18, 28, 18, 28));
        lblTituloTicket.setFont(Estilos.fuente(1, 24));
        lblFolio.setFont(Estilos.fuente(1, 14));
        lblFecha.setFont(Estilos.fuente(0, 13));
        lblClienteTicket.setFont(Estilos.fuente(0, 12));
        lblSubtotalTituloTicket.setFont(Estilos.fuente(0, 14));
        lblSubtotalTicket.setFont(Estilos.fuente(0, 14));
        lblEnvioTituloTicket.setFont(Estilos.fuente(0, 14));
        lblEnvioTicket.setFont(Estilos.fuente(0, 14));
        lblTotalTituloTicket.setFont(Estilos.fuente(1, 16));
        lblTotalTicket.setFont(Estilos.fuente(1, 18));
        panelCartaTicket.setPreferredSize(new java.awt.Dimension(660, 560));
        lblCheck.setPreferredSize(new java.awt.Dimension(54, 54));
        setBackground(Estilos.FONDO);
        panelCartaTicket.setBackground(Estilos.BLANCO);
        panelCartaTicket.setBorder(Estilos.tarjeta());

        lblCheck.setIcon(Iconos.check(54, Estilos.TINTA));
        lblTituloTicket.setForeground(Estilos.TINTA);
        lblFolio.setForeground(Estilos.TINTA);
        lblFecha.setForeground(Estilos.TINTA_SUAVE);
        lblClienteTicket.setForeground(Estilos.TINTA_SUAVE);

        filas = new JPanel();
        filas.setOpaque(false);
        filas.setLayout(new BoxLayout(filas, BoxLayout.Y_AXIS));
        scrollFilas.setViewportView(filas);
        scrollFilas.setBorder(null);
        scrollFilas.setOpaque(false);
        scrollFilas.getViewport().setOpaque(false);

        lblSubtotalTicket.setText(Estilos.moneda(0));
        lblEnvioTicket.setText(Estilos.moneda(0));
        lblTotalTicket.setText(Estilos.moneda(0));

        btnVolver.addActionListener(e -> {
            if (ventana != null) {
                ventana.mostrar("inicio");
            }
        });
        btnDescargar.addActionListener(e -> descargar());
    }

    public void mostrarPedido(Pedido pedido) {
        pedidoActual = pedido;
        lblFolio.setText("Folio: #" + pedido.getFolio());
        lblFecha.setText("Fecha: " + (pedido.getFecha() == null ? "" : pedido.getFecha().format(FORMATO_FECHA)));
        lblClienteTicket.setText("Cliente: " + pedido.getNombreCliente() + "  ·  Tel. " + pedido.getTelefono()
                + "  ·  Pago: " + pedido.getMetodoPago());
        if ("Transferencia SPEI".equals(pedido.getMetodoPago())) {
            lblClienteTicket.setText("<html>Cliente: " + pedido.getNombreCliente()
                    + "  ·  Tel. " + pedido.getTelefono()
                    + "  ·  Pago: " + pedido.getMetodoPago()
                    + "<br>CLABE para transferencia: <b>" + PagoPanel.CLABE_SPEI + "</b></html>");
        }

        filas.removeAll();
        filas.add(encabezadoDetalle());
        for (ItemCarrito item : pedido.getDetalles()) {
            filas.add(filaDetalle(item));
        }
        filas.revalidate();
        filas.repaint();

        lblSubtotalTicket.setText(Estilos.moneda(pedido.getSubtotal()));
        lblEnvioTicket.setText(Estilos.moneda(pedido.getEnvio()));
        lblTotalTicket.setText(Estilos.moneda(pedido.getTotal()));
    }

    private JPanel encabezadoDetalle() {
        JPanel cabecera = new JPanel(new GridBagLayout());
        cabecera.setOpaque(false);
        cabecera.setBorder(new MatteBorder(0, 0, 1, 0, Estilos.LINEA));
        GridBagConstraints g = new GridBagConstraints();
        g.gridy = 0;
        g.insets = new Insets(4, 8, 8, 8);

        g.gridx = 0;
        g.weightx = 1;
        g.fill = GridBagConstraints.HORIZONTAL;
        g.anchor = GridBagConstraints.WEST;
        cabecera.add(Estilos.etiqueta("Producto", Estilos.fuente(Font.BOLD, 12), Estilos.TINTA_SUAVE), g);

        g.gridx = 1;
        g.weightx = 0;
        g.fill = GridBagConstraints.NONE;
        g.anchor = GridBagConstraints.EAST;
        JLabel cantidad = Estilos.etiqueta("Cantidad", Estilos.fuente(Font.BOLD, 12), Estilos.TINTA_SUAVE);
        cantidad.setPreferredSize(new Dimension(74, 16));
        cantidad.setHorizontalAlignment(SwingConstants.RIGHT);
        cabecera.add(cantidad, g);

        g.gridx = 2;
        JLabel precio = Estilos.etiqueta("Precio", Estilos.fuente(Font.BOLD, 12), Estilos.TINTA_SUAVE);
        precio.setPreferredSize(new Dimension(92, 16));
        precio.setHorizontalAlignment(SwingConstants.RIGHT);
        cabecera.add(precio, g);

        g.gridx = 3;
        JLabel total = Estilos.etiqueta("Total", Estilos.fuente(Font.BOLD, 12), Estilos.TINTA_SUAVE);
        total.setPreferredSize(new Dimension(96, 16));
        total.setHorizontalAlignment(SwingConstants.RIGHT);
        cabecera.add(total, g);
        return cabecera;
    }

    private JPanel filaDetalle(ItemCarrito item) {
        JPanel fila = new JPanel(new GridBagLayout());
        fila.setOpaque(false);
        fila.setBorder(new MatteBorder(0, 0, 1, 0, new Color(0xEDEBE7)));
        GridBagConstraints g = new GridBagConstraints();
        g.gridy = 0;
        g.insets = new Insets(8, 8, 8, 8);

        g.gridx = 0;
        g.weightx = 1;
        g.fill = GridBagConstraints.HORIZONTAL;
        g.anchor = GridBagConstraints.WEST;
        fila.add(Estilos.etiqueta(item.getProducto().getNombre(), Estilos.texto(13), Estilos.TINTA), g);

        g.gridx = 1;
        g.weightx = 0;
        g.fill = GridBagConstraints.NONE;
        g.anchor = GridBagConstraints.EAST;
        JLabel cantidad = Estilos.etiqueta(String.valueOf(item.getCantidad()), Estilos.texto(13), Estilos.TINTA);
        cantidad.setPreferredSize(new Dimension(74, 18));
        cantidad.setHorizontalAlignment(SwingConstants.RIGHT);
        fila.add(cantidad, g);

        g.gridx = 2;
        JLabel precio = Estilos.etiqueta(Estilos.moneda(item.getPrecioUnitario()), Estilos.texto(13), Estilos.TINTA);
        precio.setPreferredSize(new Dimension(92, 18));
        precio.setHorizontalAlignment(SwingConstants.RIGHT);
        fila.add(precio, g);

        g.gridx = 3;
        JLabel total = Estilos.etiqueta(Estilos.moneda(item.getSubtotal()), Estilos.fuente(Font.BOLD, 13), Estilos.TINTA);
        total.setPreferredSize(new Dimension(96, 18));
        total.setHorizontalAlignment(SwingConstants.RIGHT);
        fila.add(total, g);
        return fila;
    }

    private void descargar() {
        if (pedidoActual == null) {
            return;
        }
        StringBuilder texto = new StringBuilder();
        texto.append("==========================================\n");
        texto.append("            TIENDA EN LÍNEA PAEC\n");
        texto.append("  Artesanías de La Concepción de los Baños\n");
        texto.append("==========================================\n");
        texto.append("Folio   : #").append(pedidoActual.getFolio()).append('\n');
        if (pedidoActual.getFecha() != null) {
            texto.append("Fecha   : ").append(pedidoActual.getFecha().format(FORMATO_FECHA)).append('\n');
        }
        texto.append("Cliente : ").append(pedidoActual.getNombreCliente()).append('\n');
        texto.append("Teléfono: ").append(pedidoActual.getTelefono()).append('\n');
        texto.append("Pago    : ").append(pedidoActual.getMetodoPago()).append('\n');
        if ("Transferencia SPEI".equals(pedidoActual.getMetodoPago())) {
            texto.append("CLABE   : ").append(PagoPanel.CLABE_SPEI).append('\n');
        }
        texto.append("------------------------------------------\n");
        for (ItemCarrito item : pedidoActual.getDetalles()) {
            texto.append(item.getProducto().getNombre())
                    .append("  x").append(item.getCantidad())
                    .append("  ").append(Estilos.moneda(item.getSubtotal()))
                    .append('\n');
        }
        texto.append("------------------------------------------\n");
        texto.append("Subtotal: ").append(Estilos.moneda(pedidoActual.getSubtotal())).append('\n');
        texto.append("Envío   : ").append(Estilos.moneda(pedidoActual.getEnvio())).append('\n');
        texto.append("TOTAL   : ").append(Estilos.moneda(pedidoActual.getTotal())).append('\n');
        texto.append("==========================================\n");
        texto.append("¡Gracias por tu compra!\n");

        try {
            Path carpeta = Paths.get(System.getProperty("user.home"), "Documents", "TicketsPAEC");
            Files.createDirectories(carpeta);
            Path archivo = carpeta.resolve("ticket_" + pedidoActual.getFolio() + ".txt");
            Files.writeString(archivo, texto.toString(), StandardCharsets.UTF_8);
            JOptionPane.showMessageDialog(this, "Ticket guardado en:\n" + archivo,
                    "Ticket descargado", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "No se pudo guardar el ticket:\n" + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelCartaTicket = new javax.swing.JPanel();
        panelCabeceraTicket = new javax.swing.JPanel();
        lblCheck = new javax.swing.JLabel();
        lblTituloTicket = new javax.swing.JLabel();
        lblFolio = new javax.swing.JLabel();
        lblFecha = new javax.swing.JLabel();
        lblClienteTicket = new javax.swing.JLabel();
        scrollFilas = new javax.swing.JScrollPane();
        panelPieTicket = new javax.swing.JPanel();
        panelResumenTicket = new javax.swing.JPanel();
        lblSubtotalTituloTicket = new javax.swing.JLabel();
        lblSubtotalTicket = new javax.swing.JLabel();
        lblEnvioTituloTicket = new javax.swing.JLabel();
        lblEnvioTicket = new javax.swing.JLabel();
        lblTotalTituloTicket = new javax.swing.JLabel();
        lblTotalTicket = new javax.swing.JLabel();
        panelAccionesTicket = new javax.swing.JPanel();
        btnVolver = new tienda.paec.ui.BotonSecundario();
        btnDescargar = new tienda.paec.ui.BotonPrimario();

        setBackground(new java.awt.Color(247, 246, 244));
        setLayout(new java.awt.GridBagLayout());

        panelCartaTicket.setBackground(new java.awt.Color(255, 255, 255));
        panelCartaTicket.setPreferredSize(new java.awt.Dimension(660, 560));
        panelCartaTicket.setLayout(new java.awt.BorderLayout(0, 14));

        panelCabeceraTicket.setLayout(new java.awt.GridBagLayout());

        lblCheck.setPreferredSize(new java.awt.Dimension(54, 54));
        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 0;
            gridBagConstraints.gridy = 0;
            gridBagConstraints.anchor = java.awt.GridBagConstraints.CENTER;
            panelCabeceraTicket.add(lblCheck, gridBagConstraints);
        }

        lblTituloTicket.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTituloTicket.setText("¡Compra realizada!");
        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 0;
            gridBagConstraints.gridy = 1;
            gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
            gridBagConstraints.insets = new java.awt.Insets(10, 0, 0, 0);
            panelCabeceraTicket.add(lblTituloTicket, gridBagConstraints);
        }

        lblFolio.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblFolio.setText("Folio: #");
        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 0;
            gridBagConstraints.gridy = 2;
            gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
            gridBagConstraints.insets = new java.awt.Insets(6, 0, 0, 0);
            panelCabeceraTicket.add(lblFolio, gridBagConstraints);
        }

        lblFecha.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblFecha.setText("Fecha: ");
        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 0;
            gridBagConstraints.gridy = 3;
            gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
            gridBagConstraints.insets = new java.awt.Insets(2, 0, 0, 0);
            panelCabeceraTicket.add(lblFecha, gridBagConstraints);
        }

        lblClienteTicket.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        lblClienteTicket.setText("Cliente: ");
        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 0;
            gridBagConstraints.gridy = 4;
            gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
            gridBagConstraints.insets = new java.awt.Insets(2, 0, 0, 0);
            panelCabeceraTicket.add(lblClienteTicket, gridBagConstraints);
        }

        panelCartaTicket.add(panelCabeceraTicket, java.awt.BorderLayout.NORTH);

        scrollFilas.setBorder(null);
        scrollFilas.setOpaque(false);
        panelCartaTicket.add(scrollFilas, java.awt.BorderLayout.CENTER);

        panelPieTicket.setLayout(new java.awt.GridBagLayout());

        panelResumenTicket.setLayout(new java.awt.GridBagLayout());

        lblSubtotalTituloTicket.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblSubtotalTituloTicket.setText("Subtotal:");
        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 0;
            gridBagConstraints.gridy = 0;
            gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
            gridBagConstraints.insets = new java.awt.Insets(2, 0, 2, 14);
            panelResumenTicket.add(lblSubtotalTituloTicket, gridBagConstraints);
        }

        lblSubtotalTicket.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblSubtotalTicket.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblSubtotalTicket.setText("$ 0.00");
        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 1;
            gridBagConstraints.gridy = 0;
            gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
            gridBagConstraints.insets = new java.awt.Insets(2, 0, 2, 0);
            panelResumenTicket.add(lblSubtotalTicket, gridBagConstraints);
        }

        lblEnvioTituloTicket.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblEnvioTituloTicket.setText("Envío:");
        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 0;
            gridBagConstraints.gridy = 1;
            gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
            gridBagConstraints.insets = new java.awt.Insets(2, 0, 2, 14);
            panelResumenTicket.add(lblEnvioTituloTicket, gridBagConstraints);
        }

        lblEnvioTicket.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblEnvioTicket.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblEnvioTicket.setText("$ 0.00");
        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 1;
            gridBagConstraints.gridy = 1;
            gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
            gridBagConstraints.insets = new java.awt.Insets(2, 0, 2, 0);
            panelResumenTicket.add(lblEnvioTicket, gridBagConstraints);
        }

        lblTotalTituloTicket.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblTotalTituloTicket.setText("Total:");
        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 0;
            gridBagConstraints.gridy = 2;
            gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
            gridBagConstraints.insets = new java.awt.Insets(2, 0, 2, 14);
            panelResumenTicket.add(lblTotalTituloTicket, gridBagConstraints);
        }

        lblTotalTicket.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTotalTicket.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblTotalTicket.setText("$ 0.00");
        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 1;
            gridBagConstraints.gridy = 2;
            gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
            gridBagConstraints.insets = new java.awt.Insets(2, 0, 2, 0);
            panelResumenTicket.add(lblTotalTicket, gridBagConstraints);
        }

        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 0;
            gridBagConstraints.gridy = 0;
            gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
            panelPieTicket.add(panelResumenTicket, gridBagConstraints);
        }

        panelAccionesTicket.setLayout(new java.awt.GridBagLayout());

        btnVolver.setText("Volver al inicio");
        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 0;
            gridBagConstraints.gridy = 0;
            gridBagConstraints.weightx = 1.0;
            gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
            panelAccionesTicket.add(btnVolver, gridBagConstraints);
        }

        btnDescargar.setText("Descargar Ticket");
        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 1;
            gridBagConstraints.gridy = 0;
            gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
            panelAccionesTicket.add(btnDescargar, gridBagConstraints);
        }

        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 0;
            gridBagConstraints.gridy = 1;
            gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
            gridBagConstraints.weightx = 1.0;
            gridBagConstraints.insets = new java.awt.Insets(12, 0, 0, 0);
            panelPieTicket.add(panelAccionesTicket, gridBagConstraints);
        }

        panelCartaTicket.add(panelPieTicket, java.awt.BorderLayout.SOUTH);

        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 0;
            gridBagConstraints.gridy = 0;
            add(panelCartaTicket, gridBagConstraints);
        }
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private tienda.paec.ui.BotonPrimario btnDescargar;
    private tienda.paec.ui.BotonSecundario btnVolver;
    private javax.swing.JLabel lblCheck;
    private javax.swing.JLabel lblClienteTicket;
    private javax.swing.JLabel lblEnvioTituloTicket;
    private javax.swing.JLabel lblEnvioTicket;
    private javax.swing.JLabel lblFecha;
    private javax.swing.JLabel lblFolio;
    private javax.swing.JLabel lblSubtotalTituloTicket;
    private javax.swing.JLabel lblSubtotalTicket;
    private javax.swing.JLabel lblTituloTicket;
    private javax.swing.JLabel lblTotalTituloTicket;
    private javax.swing.JLabel lblTotalTicket;
    private javax.swing.JPanel panelAccionesTicket;
    private javax.swing.JPanel panelCabeceraTicket;
    private javax.swing.JPanel panelCartaTicket;
    private javax.swing.JPanel panelPieTicket;
    private javax.swing.JPanel panelResumenTicket;
    private javax.swing.JScrollPane scrollFilas;
    // End of variables declaration//GEN-END:variables
}
