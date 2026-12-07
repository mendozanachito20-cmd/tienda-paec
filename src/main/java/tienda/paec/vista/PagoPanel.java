package tienda.paec.vista;

import tienda.paec.datos.PedidoDAO;
import tienda.paec.modelo.Carrito;
import tienda.paec.modelo.ItemCarrito;
import tienda.paec.modelo.Pedido;
import tienda.paec.ui.Estilos;
import tienda.paec.ui.Iconos;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Panel de pago: datos del cliente, método de pago y confirmación. */
public class PagoPanel extends JPanel {

    private final Map<String, JPanel> tarjetasMetodo = new LinkedHashMap<>();
    private VentanaPrincipal ventana;

    private String metodoSeleccionado = "Contra Entrega";

    /** CLABE que se muestra en las instrucciones SPEI y en el ticket. */
    public static final String CLABE_SPEI = "0121 8000 1234 5678 90";

    public PagoPanel() {
        initComponents();
        configurar();
    }

    public PagoPanel(VentanaPrincipal ventana) {
        this();
        conectar(ventana);
    }

    public void conectar(VentanaPrincipal ventana) {
        this.ventana = ventana;
    }

    private void configurar() {
        setBorder(javax.swing.BorderFactory.createEmptyBorder(18, 28, 18, 28));
        lblTituloPago.setFont(Estilos.fuente(1, 24));
        lblSubtituloPago.setFont(Estilos.fuente(0, 13));
        lblSeccionDatos.setFont(Estilos.fuente(1, 15));
        lblNombre.setFont(Estilos.fuente(1, 12));
        lblTelefono.setFont(Estilos.fuente(1, 12));
        lblSeccionPago.setFont(Estilos.fuente(1, 15));
        lblNombreMetodo1.setFont(Estilos.fuente(1, 13));
        lblNombreMetodo2.setFont(Estilos.fuente(1, 13));
        lblNombreMetodo3.setFont(Estilos.fuente(1, 13));
        txtNombre.setPreferredSize(new java.awt.Dimension(280, 36));
        txtTelefono.setPreferredSize(new java.awt.Dimension(220, 36));
        panelMetodo1.setPreferredSize(new java.awt.Dimension(10, 96));
        lblIconoMetodo1.setPreferredSize(new java.awt.Dimension(38, 38));
        panelMetodo2.setPreferredSize(new java.awt.Dimension(10, 96));
        lblIconoMetodo2.setPreferredSize(new java.awt.Dimension(38, 38));
        panelMetodo3.setPreferredSize(new java.awt.Dimension(10, 96));
        lblIconoMetodo3.setPreferredSize(new java.awt.Dimension(38, 38));
        setBackground(Estilos.FONDO);
        lblTituloPago.setForeground(Estilos.TINTA);
        lblSubtituloPago.setForeground(Estilos.TINTA_SUAVE);
        lblSeccionDatos.setForeground(Estilos.TINTA);
        lblSeccionPago.setForeground(Estilos.TINTA);
        lblNombre.setForeground(Estilos.TINTA_SUAVE);
        lblTelefono.setForeground(Estilos.TINTA_SUAVE);

        Estilos.aplicarCampo(txtNombre);
        txtNombre.setPreferredSize(new Dimension(280, 36));
        Estilos.aplicarCampo(txtTelefono);
        txtTelefono.setPreferredSize(new Dimension(220, 36));

        panelCarta.setBackground(Estilos.BLANCO);
        panelCarta.setBorder(Estilos.tarjeta());
        panelCuerpo.setOpaque(false);
        panelDatos.setOpaque(false);

        lblIconoMetodo1.setIcon(Iconos.caja(38));
        lblIconoMetodo2.setIcon(Iconos.banco(38));
        lblIconoMetodo3.setIcon(Iconos.tarjeta(38));

        lblNombreMetodo1.setForeground(Estilos.TINTA);
        lblNombreMetodo2.setForeground(Estilos.TINTA);
        lblNombreMetodo3.setForeground(Estilos.TINTA);

        tarjetasMetodo.put("Contra Entrega", panelMetodo1);
        tarjetasMetodo.put("Transferencia SPEI", panelMetodo2);
        tarjetasMetodo.put("Tarjeta", panelMetodo3);
        for (Map.Entry<String, JPanel> entrada : tarjetasMetodo.entrySet()) {
            JPanel tarjeta = entrada.getValue();
            tarjeta.setCursor(new Cursor(Cursor.HAND_CURSOR));
            tarjeta.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    metodoSeleccionado = entrada.getKey();
                    pintarMetodos();
                }
            });
        }

        lblTotalPago.setFont(Estilos.titulo(18));
        lblTotalPago.setForeground(Estilos.TINTA);

        lblInstruccionesPago.setFont(Estilos.texto(13));
        lblInstruccionesPago.setForeground(Estilos.TINTA_SUAVE);
        lblInstruccionesPago.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        btnConfirmar.addActionListener(e -> confirmarPago());

        pintarMetodos();
        refrescar();
    }

    private void pintarMetodos() {
        for (Map.Entry<String, JPanel> entrada : tarjetasMetodo.entrySet()) {
            boolean seleccionado = entrada.getKey().equals(metodoSeleccionado);
            JPanel tarjeta = entrada.getValue();
            tarjeta.setBackground(seleccionado ? Estilos.FONDO_SUAVE : Estilos.BLANCO);
            tarjeta.setBorder(new CompoundBorder(
                    new Estilos.BordeRedondeado(seleccionado ? Estilos.TINTA : Estilos.LINEA, 14),
                    new EmptyBorder(14, 10, 14, 10)));
        }
        actualizarInstrucciones();
    }

    private void actualizarInstrucciones() {
        String texto;
        if ("Transferencia SPEI".equals(metodoSeleccionado)) {
            texto = "<html><div style='width:620px'><b>Instrucciones: transferencia SPEI</b><br>"
                    + "Transfiere el total a la CLABE <b>" + CLABE_SPEI + "</b> "
                    + "(BBVA, Artesanías La Concepción de los Baños).<br>"
                    + "Envía tu comprobante por WhatsApp al <b>722 123 4567</b> e incluye el folio del pedido. "
                    + "Preparamos tu compra en cuanto se confirma el pago.</div></html>";
        } else if ("Tarjeta".equals(metodoSeleccionado)) {
            texto = "<html><div style='width:620px'><b>Instrucciones: pago con tarjeta</b><br>"
                    + "El cobro se realiza al entregar tu pedido con terminal bancaria: Visa, Mastercard y tarjetas de débito.<br>"
                    + "Pide tu comprobante al repartidor y conserva el ticket con folio para cualquier aclaración.</div></html>";
        } else {
            texto = "<html><div style='width:620px'><b>Instrucciones: pago contra entrega</b><br>"
                    + "Paga en efectivo cuando recibas tu pedido, no se requiere anticipo.<br>"
                    + "Nuestro repartidor te pedirá el <b>folio del ticket</b> (por ejemplo TK-20261205103000) "
                    + "para confirmar la entrega: tenlo a la mano.</div></html>";
        }
        lblInstruccionesPago.setText(texto);
    }

    public void refrescar() {
        lblTotalPago.setText("Total a pagar: " + Estilos.moneda(Carrito.get().total()));
    }

    private void confirmarPago() {
        List<ItemCarrito> items = Carrito.get().getItems();
        if (items.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tu carrito está vacío. Agrega productos antes de pagar.");
            return;
        }
        String cliente = txtNombre.getText().trim();
        String telefonoCliente = txtTelefono.getText().trim();
        if (cliente.isEmpty() || telefonoCliente.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Escribe tu nombre completo y tu teléfono.");
            return;
        }
        try {
            Pedido pedido = new PedidoDAO().registrar(cliente, telefonoCliente, metodoSeleccionado,
                    items, Carrito.get().envio());
            Carrito.get().vaciar();
            txtNombre.setText("");
            txtTelefono.setText("");
            refrescar();
            if (ventana != null) {
                ventana.mostrarTicket(pedido);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "No se pudo registrar el pedido:\n" + e.getMessage(),
                    "Error de base de datos", JOptionPane.ERROR_MESSAGE);
        }
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelCabecera = new javax.swing.JPanel();
        lblTituloPago = new javax.swing.JLabel();
        lblSubtituloPago = new javax.swing.JLabel();
        panelCarta = new javax.swing.JPanel();
        panelCuerpo = new javax.swing.JPanel();
        lblSeccionDatos = new javax.swing.JLabel();
        panelDatos = new javax.swing.JPanel();
        lblNombre = new javax.swing.JLabel();
        lblTelefono = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        txtTelefono = new javax.swing.JTextField();
        lblSeccionPago = new javax.swing.JLabel();
        panelMetodos = new javax.swing.JPanel();
        panelMetodo1 = new javax.swing.JPanel();
        lblIconoMetodo1 = new javax.swing.JLabel();
        lblNombreMetodo1 = new javax.swing.JLabel();
        rellenoMetodo1 = new javax.swing.JLabel();
        panelMetodo2 = new javax.swing.JPanel();
        lblIconoMetodo2 = new javax.swing.JLabel();
        lblNombreMetodo2 = new javax.swing.JLabel();
        rellenoMetodo2 = new javax.swing.JLabel();
        panelMetodo3 = new javax.swing.JPanel();
        lblIconoMetodo3 = new javax.swing.JLabel();
        lblNombreMetodo3 = new javax.swing.JLabel();
        rellenoMetodo3 = new javax.swing.JLabel();
        lblInstruccionesPago = new javax.swing.JLabel();
        panelPie = new javax.swing.JPanel();
        lblTotalPago = new javax.swing.JLabel();
        btnConfirmar = new tienda.paec.ui.BotonPrimario();

        setBackground(new java.awt.Color(247, 246, 244));
        setLayout(new java.awt.GridBagLayout());

        panelCabecera.setLayout(new java.awt.GridBagLayout());

        lblTituloPago.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTituloPago.setText("Panel de Pago");
        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 0;
            gridBagConstraints.gridy = 0;
            gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
            gridBagConstraints.weightx = 1.0;
            gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
            panelCabecera.add(lblTituloPago, gridBagConstraints);
        }

        lblSubtituloPago.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        lblSubtituloPago.setText("Completa tus datos y elige cómo pagar.");
        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 0;
            gridBagConstraints.gridy = 1;
            gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
            gridBagConstraints.weightx = 1.0;
            gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
            gridBagConstraints.insets = new java.awt.Insets(4, 0, 0, 0);
            panelCabecera.add(lblSubtituloPago, gridBagConstraints);
        }

        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 0;
            gridBagConstraints.gridy = 0;
            gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
            gridBagConstraints.weightx = 1.0;
            add(panelCabecera, gridBagConstraints);
        }

        panelCarta.setBackground(new java.awt.Color(255, 255, 255));
        panelCarta.setLayout(new java.awt.BorderLayout(0, 18));

        panelCuerpo.setLayout(new java.awt.GridBagLayout());

        lblSeccionDatos.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lblSeccionDatos.setText("Datos del cliente");
        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 0;
            gridBagConstraints.gridy = 0;
            gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
            gridBagConstraints.weightx = 1.0;
            gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
            panelCuerpo.add(lblSeccionDatos, gridBagConstraints);
        }

        panelDatos.setLayout(new java.awt.GridBagLayout());

        lblNombre.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblNombre.setText("Nombre completo");
        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 0;
            gridBagConstraints.gridy = 0;
            gridBagConstraints.weightx = 1.0;
            gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
            gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
            gridBagConstraints.insets = new java.awt.Insets(6, 0, 4, 16);
            panelDatos.add(lblNombre, gridBagConstraints);
        }

        lblTelefono.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblTelefono.setText("Teléfono");
        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 1;
            gridBagConstraints.gridy = 0;
            gridBagConstraints.weightx = 1.0;
            gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
            gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
            gridBagConstraints.insets = new java.awt.Insets(6, 0, 4, 0);
            panelDatos.add(lblTelefono, gridBagConstraints);
        }

        txtNombre.setPreferredSize(new java.awt.Dimension(280, 36));
        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 0;
            gridBagConstraints.gridy = 1;
            gridBagConstraints.weightx = 1.0;
            gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
            gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
            gridBagConstraints.insets = new java.awt.Insets(0, 0, 0, 16);
            panelDatos.add(txtNombre, gridBagConstraints);
        }

        txtTelefono.setPreferredSize(new java.awt.Dimension(220, 36));
        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 1;
            gridBagConstraints.gridy = 1;
            gridBagConstraints.weightx = 1.0;
            gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
            gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
            panelDatos.add(txtTelefono, gridBagConstraints);
        }

        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 0;
            gridBagConstraints.gridy = 1;
            gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
            gridBagConstraints.weightx = 1.0;
            gridBagConstraints.insets = new java.awt.Insets(8, 0, 0, 0);
            panelCuerpo.add(panelDatos, gridBagConstraints);
        }

        lblSeccionPago.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N
        lblSeccionPago.setText("Selecciona tu método de pago");
        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 0;
            gridBagConstraints.gridy = 2;
            gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
            gridBagConstraints.weightx = 1.0;
            gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
            gridBagConstraints.insets = new java.awt.Insets(22, 0, 0, 0);
            panelCuerpo.add(lblSeccionPago, gridBagConstraints);
        }

        panelMetodos.setLayout(new java.awt.GridBagLayout());

        panelMetodo1.setPreferredSize(new java.awt.Dimension(10, 96));
        panelMetodo1.setLayout(new java.awt.GridBagLayout());

        lblIconoMetodo1.setPreferredSize(new java.awt.Dimension(38, 38));
        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 0;
            gridBagConstraints.gridy = 0;
            gridBagConstraints.anchor = java.awt.GridBagConstraints.CENTER;
            panelMetodo1.add(lblIconoMetodo1, gridBagConstraints);
        }

        lblNombreMetodo1.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblNombreMetodo1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblNombreMetodo1.setText("Contra Entrega");
        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 0;
            gridBagConstraints.gridy = 1;
            gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
            gridBagConstraints.anchor = java.awt.GridBagConstraints.CENTER;
            gridBagConstraints.insets = new java.awt.Insets(10, 0, 0, 0);
            panelMetodo1.add(lblNombreMetodo1, gridBagConstraints);
        }
        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 0;
            gridBagConstraints.gridy = 2;
            gridBagConstraints.weighty = 1.0;
            panelMetodo1.add(rellenoMetodo1, gridBagConstraints);
        }

        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 0;
            gridBagConstraints.gridy = 0;
            gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
            gridBagConstraints.weightx = 1.0;
            gridBagConstraints.weighty = 1.0;
            gridBagConstraints.insets = new java.awt.Insets(0, 0, 0, 14);
            panelMetodos.add(panelMetodo1, gridBagConstraints);
        }

        panelMetodo2.setPreferredSize(new java.awt.Dimension(10, 96));
        panelMetodo2.setLayout(new java.awt.GridBagLayout());

        lblIconoMetodo2.setPreferredSize(new java.awt.Dimension(38, 38));
        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 0;
            gridBagConstraints.gridy = 0;
            gridBagConstraints.anchor = java.awt.GridBagConstraints.CENTER;
            panelMetodo2.add(lblIconoMetodo2, gridBagConstraints);
        }

        lblNombreMetodo2.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblNombreMetodo2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblNombreMetodo2.setText("Transferencia SPEI");
        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 0;
            gridBagConstraints.gridy = 1;
            gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
            gridBagConstraints.anchor = java.awt.GridBagConstraints.CENTER;
            gridBagConstraints.insets = new java.awt.Insets(10, 0, 0, 0);
            panelMetodo2.add(lblNombreMetodo2, gridBagConstraints);
        }
        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 0;
            gridBagConstraints.gridy = 2;
            gridBagConstraints.weighty = 1.0;
            panelMetodo2.add(rellenoMetodo2, gridBagConstraints);
        }

        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 1;
            gridBagConstraints.gridy = 0;
            gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
            gridBagConstraints.weightx = 1.0;
            gridBagConstraints.weighty = 1.0;
            gridBagConstraints.insets = new java.awt.Insets(0, 0, 0, 14);
            panelMetodos.add(panelMetodo2, gridBagConstraints);
        }

        panelMetodo3.setPreferredSize(new java.awt.Dimension(10, 96));
        panelMetodo3.setLayout(new java.awt.GridBagLayout());

        lblIconoMetodo3.setPreferredSize(new java.awt.Dimension(38, 38));
        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 0;
            gridBagConstraints.gridy = 0;
            gridBagConstraints.anchor = java.awt.GridBagConstraints.CENTER;
            panelMetodo3.add(lblIconoMetodo3, gridBagConstraints);
        }

        lblNombreMetodo3.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblNombreMetodo3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblNombreMetodo3.setText("Tarjeta");
        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 0;
            gridBagConstraints.gridy = 1;
            gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
            gridBagConstraints.anchor = java.awt.GridBagConstraints.CENTER;
            gridBagConstraints.insets = new java.awt.Insets(10, 0, 0, 0);
            panelMetodo3.add(lblNombreMetodo3, gridBagConstraints);
        }
        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 0;
            gridBagConstraints.gridy = 2;
            gridBagConstraints.weighty = 1.0;
            panelMetodo3.add(rellenoMetodo3, gridBagConstraints);
        }

        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 2;
            gridBagConstraints.gridy = 0;
            gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
            gridBagConstraints.weightx = 1.0;
            gridBagConstraints.weighty = 1.0;
            panelMetodos.add(panelMetodo3, gridBagConstraints);
        }

        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 0;
            gridBagConstraints.gridy = 3;
            gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
            gridBagConstraints.weightx = 1.0;
            gridBagConstraints.insets = new java.awt.Insets(10, 0, 0, 0);
            panelCuerpo.add(panelMetodos, gridBagConstraints);
        }
        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 0;
            gridBagConstraints.gridy = 4;
            gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
            gridBagConstraints.weightx = 1.0;
            gridBagConstraints.weighty = 1.0;
            gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
            gridBagConstraints.insets = new java.awt.Insets(18, 0, 0, 0);
            panelCuerpo.add(lblInstruccionesPago, gridBagConstraints);
        }

        panelCarta.add(panelCuerpo, java.awt.BorderLayout.CENTER);

        panelPie.setLayout(new java.awt.BorderLayout());

        lblTotalPago.setText("Total a pagar: $ 0.00");
        panelPie.add(lblTotalPago, java.awt.BorderLayout.WEST);

        btnConfirmar.setText("Confirmar Pago");
        panelPie.add(btnConfirmar, java.awt.BorderLayout.EAST);

        panelCarta.add(panelPie, java.awt.BorderLayout.SOUTH);

        {
            java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
            gridBagConstraints.gridx = 0;
            gridBagConstraints.gridy = 1;
            gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
            gridBagConstraints.weightx = 1.0;
            gridBagConstraints.weighty = 1.0;
            gridBagConstraints.insets = new java.awt.Insets(14, 0, 0, 0);
            add(panelCarta, gridBagConstraints);
        }
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private tienda.paec.ui.BotonPrimario btnConfirmar;
    private javax.swing.JLabel lblIconoMetodo1;
    private javax.swing.JLabel lblIconoMetodo2;
    private javax.swing.JLabel lblIconoMetodo3;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblNombreMetodo1;
    private javax.swing.JLabel lblNombreMetodo2;
    private javax.swing.JLabel lblNombreMetodo3;
    private javax.swing.JLabel lblSeccionDatos;
    private javax.swing.JLabel lblSeccionPago;
    private javax.swing.JLabel lblSubtituloPago;
    private javax.swing.JLabel lblTelefono;
    private javax.swing.JLabel lblTituloPago;
    private javax.swing.JLabel lblTotalPago;
    private javax.swing.JPanel panelCabecera;
    private javax.swing.JPanel panelCarta;
    private javax.swing.JPanel panelCuerpo;
    private javax.swing.JPanel panelDatos;
    private javax.swing.JPanel panelMetodo1;
    private javax.swing.JPanel panelMetodo2;
    private javax.swing.JPanel panelMetodo3;
    private javax.swing.JPanel panelMetodos;
    private javax.swing.JPanel panelPie;
    private javax.swing.JLabel lblInstruccionesPago;
    private javax.swing.JLabel rellenoMetodo1;
    private javax.swing.JLabel rellenoMetodo2;
    private javax.swing.JLabel rellenoMetodo3;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables
}
