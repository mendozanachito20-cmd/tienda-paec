package tienda.paec.vista;

import tienda.paec.datos.ContactoDAO;
import tienda.paec.modelo.Contacto;
import tienda.paec.ui.Estilos;
import tienda.paec.ui.FotoRedondeada;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
import java.util.List;

/** Nosotros / Contacto: registra personas en la tabla contactos y las lista. */
public class ContactosPanel extends JPanel {

    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final ContactoDAO contactoDAO = new ContactoDAO();
    private DefaultTableModel modelo;
    private JTable tabla;
    private VentanaPrincipal ventana;

    public ContactosPanel() {
        initComponents();
        configurar();
    }

    public ContactosPanel(VentanaPrincipal ventana) {
        this();
        conectar(ventana);
    }

    public void conectar(VentanaPrincipal ventana) {
        this.ventana = ventana;
    }

    private void configurar() {
        setBorder(javax.swing.BorderFactory.createEmptyBorder(18, 28, 18, 28));
        lblTituloContacto.setFont(Estilos.fuente(1, 24));
        lblDescripcionContacto.setFont(Estilos.fuente(0, 13));
        lblFormTitulo.setFont(Estilos.fuente(1, 15));
        lblCampoNombre.setFont(Estilos.fuente(1, 12));
        lblCampoCorreo.setFont(Estilos.fuente(1, 12));
        lblCampoTelefono.setFont(Estilos.fuente(1, 12));
        lblCampoMensaje.setFont(Estilos.fuente(1, 12));
        lblPersonasRegistradas.setFont(Estilos.fuente(1, 15));
        lblEstadoContacto.setFont(Estilos.fuente(0, 12));
        panelFormulario.setPreferredSize(new java.awt.Dimension(400, 10));
        panelListado.setPreferredSize(new java.awt.Dimension(10, 10));
        txtNombre.setPreferredSize(new java.awt.Dimension(10, 38));
        txtCorreo.setPreferredSize(new java.awt.Dimension(10, 38));
        txtTelefono.setPreferredSize(new java.awt.Dimension(10, 38));
        scrollMensaje.setPreferredSize(new java.awt.Dimension(10, 92));
        setBackground(Estilos.FONDO);
        lblTituloContacto.setForeground(Estilos.TINTA);
        lblDescripcionContacto.setForeground(Estilos.TINTA_SUAVE);
        lblFormTitulo.setForeground(Estilos.TINTA);
        lblCampoNombre.setForeground(Estilos.TINTA_SUAVE);
        lblCampoCorreo.setForeground(Estilos.TINTA_SUAVE);
        lblCampoTelefono.setForeground(Estilos.TINTA_SUAVE);
        lblCampoMensaje.setForeground(Estilos.TINTA_SUAVE);
        lblPersonasRegistradas.setForeground(Estilos.TINTA);
        lblEstadoContacto.setForeground(Estilos.TINTA_SUAVE);

        panelFormulario.setBackground(Estilos.BLANCO);
        panelFormulario.setBorder(Estilos.tarjeta());
        panelListado.setBackground(Estilos.BLANCO);
        panelListado.setBorder(Estilos.tarjeta());

        Estilos.aplicarCampo(txtNombre);
        Estilos.aplicarCampo(txtCorreo);
        Estilos.aplicarCampo(txtTelefono);
        Estilos.aplicarArea(txtMensaje);
        scrollMensaje.setBorder(null);
        scrollMensaje.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scrollMensaje.setOpaque(false);
        scrollMensaje.getViewport().setOpaque(false);

        modelo = new DefaultTableModel(new Object[]{"Nombre", "Correo", "Teléfono", "Mensaje", "Fecha"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        tabla = new JTable(modelo);
        tabla.setRowHeight(28);
        tabla.setFont(Estilos.texto(13));
        tabla.setFillsViewportHeight(true);
        tabla.setGridColor(new Color(0xEDEBE7));
        tabla.setSelectionBackground(Estilos.FONDO_SUAVE);
        tabla.setSelectionForeground(Estilos.TINTA);
        tabla.getTableHeader().setFont(Estilos.fuente(Font.BOLD, 12));
        tabla.getTableHeader().setBackground(Estilos.FONDO_SUAVE);
        tabla.setAutoResizeMode(JTable.AUTO_RESIZE_SUBSEQUENT_COLUMNS);
        scrollTabla.setViewportView(tabla);
        scrollTabla.setBorder(null);
        scrollTabla.setOpaque(false);
        scrollTabla.getViewport().setOpaque(false);

        btnEnviarContacto.addActionListener(e -> enviar());
    }

    public void recargar() {
        modelo.setRowCount(0);
        try {
            List<Contacto> contactos = contactoDAO.listar();
            for (Contacto c : contactos) {
                modelo.addRow(new Object[]{
                        c.getNombre(),
                        c.getCorreo() == null ? "" : c.getCorreo(),
                        c.getTelefono() == null ? "" : c.getTelefono(),
                        c.getMensaje() == null ? "" : c.getMensaje(),
                        c.getFecha() == null ? "" : c.getFecha().format(FORMATO_FECHA)
                });
            }
            lblEstadoContacto.setText(contactos.size() + " persona(s) registrada(s) en la base de datos.");
            lblEstadoContacto.setForeground(Estilos.TINTA_SUAVE);
        } catch (SQLException e) {
            lblEstadoContacto.setText("No se pudo leer la tabla contactos: verifica MySQL en XAMPP (" + e.getMessage() + ").");
            lblEstadoContacto.setForeground(new Color(0xB42318));
        }
    }

    private void enviar() {
        String nombreTexto = txtNombre.getText().trim();
        if (nombreTexto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Escribe tu nombre para registrarte.");
            return;
        }
        try {
            contactoDAO.registrar(nombreTexto, txtCorreo.getText().trim(),
                    txtTelefono.getText().trim(), txtMensaje.getText().trim());
            JOptionPane.showMessageDialog(this, "¡Gracias, " + nombreTexto + "! Tus datos se guardaron.");
            txtNombre.setText("");
            txtCorreo.setText("");
            txtTelefono.setText("");
            txtMensaje.setText("");
            recargar();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "No se pudo guardar el contacto:\n" + e.getMessage(),
                    "Error de base de datos", JOptionPane.ERROR_MESSAGE);
        }
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        panelCabeceraContacto = new javax.swing.JPanel();
        lblTituloContacto = new javax.swing.JLabel();
        lblDescripcionContacto = new javax.swing.JLabel();
        fotoCabecera = new tienda.paec.ui.FotoRedondeada();
        panelFormulario = new javax.swing.JPanel();
        lblFormTitulo = new javax.swing.JLabel();
        lblCampoNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblCampoCorreo = new javax.swing.JLabel();
        txtCorreo = new javax.swing.JTextField();
        lblCampoTelefono = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JTextField();
        lblCampoMensaje = new javax.swing.JLabel();
        scrollMensaje = new javax.swing.JScrollPane();
        txtMensaje = new javax.swing.JTextArea();
        btnEnviarContacto = new tienda.paec.ui.BotonPrimario();
        rellenoFormulario = new javax.swing.JLabel();
        panelListado = new javax.swing.JPanel();
        lblPersonasRegistradas = new javax.swing.JLabel();
        scrollTabla = new javax.swing.JScrollPane();
        lblEstadoContacto = new javax.swing.JLabel();

        setBackground(new java.awt.Color(247, 246, 244));
        setLayout(new java.awt.GridBagLayout());

        panelCabeceraContacto.setLayout(new java.awt.GridBagLayout());

        lblTituloContacto.setText("Nosotros / Contacto");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        panelCabeceraContacto.add(lblTituloContacto, gridBagConstraints);

        lblDescripcionContacto.setText("<html>Somos una tienda de artesanías de La Concepción de los Baños. Déjanos tus datos y te contactamos.</html>");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 0, 0, 0);
        panelCabeceraContacto.add(lblDescripcionContacto, gridBagConstraints);

        fotoCabecera.setArchivo("portada-iglesia.png");
        fotoCabecera.setPreferredSize(new java.awt.Dimension(210, 210));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridheight = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHEAST;
        gridBagConstraints.insets = new java.awt.Insets(0, 24, 0, 0);
        panelCabeceraContacto.add(fotoCabecera, gridBagConstraints);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.weightx = 1.0;
        add(panelCabeceraContacto, gridBagConstraints);

        panelFormulario.setBackground(new java.awt.Color(255, 255, 255));
        panelFormulario.setLayout(new java.awt.GridBagLayout());

        lblFormTitulo.setText("Regístrate");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        panelFormulario.add(lblFormTitulo, gridBagConstraints);

        lblCampoNombre.setText("Nombre");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(12, 0, 4, 0);
        panelFormulario.add(lblCampoNombre, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        panelFormulario.add(txtNombre, gridBagConstraints);

        lblCampoCorreo.setText("Correo electrónico");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 4, 0);
        panelFormulario.add(lblCampoCorreo, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        panelFormulario.add(txtCorreo, gridBagConstraints);

        lblCampoTelefono.setText("Teléfono");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 4, 0);
        panelFormulario.add(lblCampoTelefono, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 6;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        panelFormulario.add(txtTelefono, gridBagConstraints);

        lblCampoMensaje.setText("Mensaje");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 7;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 4, 0);
        panelFormulario.add(lblCampoMensaje, gridBagConstraints);

        scrollMensaje.setBorder(null);
        scrollMensaje.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scrollMensaje.setOpaque(false);

        txtMensaje.setColumns(20);
        txtMensaje.setLineWrap(true);
        txtMensaje.setRows(4);
        txtMensaje.setWrapStyleWord(true);
        scrollMensaje.setViewportView(txtMensaje);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 8;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        panelFormulario.add(scrollMensaje, gridBagConstraints);

        btnEnviarContacto.setText("Enviar mensaje");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 9;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(14, 0, 0, 0);
        panelFormulario.add(btnEnviarContacto, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 10;
        gridBagConstraints.weighty = 1.0;
        panelFormulario.add(rellenoFormulario, gridBagConstraints);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTH;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(14, 0, 0, 0);
        add(panelFormulario, gridBagConstraints);

        panelListado.setBackground(new java.awt.Color(255, 255, 255));
        panelListado.setLayout(new java.awt.BorderLayout());

        lblPersonasRegistradas.setText("Personas registradas");
        panelListado.add(lblPersonasRegistradas, java.awt.BorderLayout.NORTH);

        scrollTabla.setBorder(null);
        scrollTabla.setOpaque(false);
        panelListado.add(scrollTabla, java.awt.BorderLayout.CENTER);

        lblEstadoContacto.setText(" ");
        panelListado.add(lblEstadoContacto, java.awt.BorderLayout.SOUTH);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(14, 18, 0, 0);
        add(panelListado, gridBagConstraints);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private tienda.paec.ui.BotonPrimario btnEnviarContacto;
    private tienda.paec.ui.FotoRedondeada fotoCabecera;
    private javax.swing.JLabel lblCampoCorreo;
    private javax.swing.JLabel lblCampoMensaje;
    private javax.swing.JLabel lblCampoNombre;
    private javax.swing.JLabel lblCampoTelefono;
    private javax.swing.JLabel lblDescripcionContacto;
    private javax.swing.JLabel lblEstadoContacto;
    private javax.swing.JLabel lblFormTitulo;
    private javax.swing.JLabel lblPersonasRegistradas;
    private javax.swing.JLabel lblTituloContacto;
    private javax.swing.JPanel panelCabeceraContacto;
    private javax.swing.JPanel panelFormulario;
    private javax.swing.JPanel panelListado;
    private javax.swing.JLabel rellenoFormulario;
    private javax.swing.JScrollPane scrollMensaje;
    private javax.swing.JScrollPane scrollTabla;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextArea txtMensaje;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables
}
