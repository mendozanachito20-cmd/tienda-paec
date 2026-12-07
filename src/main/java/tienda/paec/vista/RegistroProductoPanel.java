package tienda.paec.vista;

import tienda.paec.datos.ProductoDAO;
import tienda.paec.modelo.Producto;
import tienda.paec.ui.Estilos;

import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.Dimension;
import java.awt.Image;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.sql.SQLException;

/** Formulario de administración: registra una nueva artesanía en la tabla productos. */
public class RegistroProductoPanel extends JPanel {

    private final ProductoDAO productoDAO = new ProductoDAO();
    private VentanaPrincipal ventana;
    private File archivoImagen;

    public RegistroProductoPanel() {
        initComponents();
        configurar();
    }

    public RegistroProductoPanel(VentanaPrincipal ventana) {
        this();
        conectar(ventana);
    }

    public void conectar(VentanaPrincipal ventana) {
        this.ventana = ventana;
    }

    private void configurar() {
        setBorder(javax.swing.BorderFactory.createEmptyBorder(18, 28, 18, 28));
        lblTituloRegistro.setFont(Estilos.fuente(1, 24));
        lblDescripcionRegistro.setFont(Estilos.fuente(0, 13));
        lblCampoNombreProducto.setFont(Estilos.fuente(1, 13));
        lblCampoCategoria.setFont(Estilos.fuente(1, 13));
        lblCampoPrecio.setFont(Estilos.fuente(1, 13));
        lblCampoStock.setFont(Estilos.fuente(1, 13));
        lblCampoImagen.setFont(Estilos.fuente(1, 13));
        lblCampoDescripcion.setFont(Estilos.fuente(1, 13));
        panelCartaRegistro.setPreferredSize(new java.awt.Dimension(700, 500));
        txtNombreProducto.setPreferredSize(new java.awt.Dimension(360, 34));
        cmbCategoria.setPreferredSize(new java.awt.Dimension(360, 34));
        txtPrecio.setPreferredSize(new java.awt.Dimension(360, 34));
        spinnerStock.setPreferredSize(new java.awt.Dimension(360, 34));
        txtImagenProducto.setPreferredSize(new java.awt.Dimension(150, 34));
        scrollDescripcion.setPreferredSize(new java.awt.Dimension(360, 84));
        setBackground(Estilos.FONDO);
        panelCartaRegistro.setBackground(Estilos.BLANCO);
        panelCartaRegistro.setBorder(Estilos.tarjeta());

        lblTituloRegistro.setForeground(Estilos.TINTA);
        lblDescripcionRegistro.setForeground(Estilos.TINTA_SUAVE);
        lblCampoNombreProducto.setForeground(Estilos.TINTA);
        lblCampoCategoria.setForeground(Estilos.TINTA);
        lblCampoPrecio.setForeground(Estilos.TINTA);
        lblCampoStock.setForeground(Estilos.TINTA);
        lblCampoImagen.setForeground(Estilos.TINTA);
        lblCampoDescripcion.setForeground(Estilos.TINTA);

        Estilos.aplicarCampo(txtNombreProducto);
        Estilos.aplicarCampo(txtPrecio);
        Estilos.aplicarCampo(txtImagenProducto);
        txtImagenProducto.setEditable(false);
        txtImagenProducto.setFocusable(false);
        txtImagenProducto.setBackground(Estilos.FONDO_SUAVE);
        Estilos.aplicarArea(txtDescripcion);
        scrollDescripcion.setBorder(null);
        scrollDescripcion.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scrollDescripcion.setOpaque(false);
        scrollDescripcion.getViewport().setOpaque(false);

        panelImagenSeleccion.setOpaque(false);
        lblVistaPreviaImagen.setOpaque(true);
        lblVistaPreviaImagen.setBackground(Estilos.FONDO_SUAVE);
        lblVistaPreviaImagen.setFont(Estilos.texto(11));
        lblVistaPreviaImagen.setForeground(Estilos.TINTA_SUAVE);
        lblVistaPreviaImagen.setBorder(new Estilos.BordeRedondeado(Estilos.LINEA, 10));
        lblVistaPreviaImagen.setPreferredSize(new java.awt.Dimension(96, 60));
        btnSeleccionarImagen.setFont(Estilos.fuente(1, 12));
        btnSeleccionarImagen.addActionListener(e -> elegirImagen());

        cmbCategoria.setEditable(true);
        cmbCategoria.setFont(Estilos.texto(14));
        cmbCategoria.setForeground(Estilos.TINTA);
        cmbCategoria.setBackground(Estilos.BLANCO);
        cmbCategoria.setModel(new DefaultComboBoxModel<>(new String[]{"Textiles", "Bordados", "Gorras", "Guantes", "Chalecos"}));
        if (cmbCategoria.getEditor().getEditorComponent() instanceof JTextField campoCombo) {
            campoCombo.setForeground(Estilos.TINTA);
            campoCombo.setBackground(Estilos.BLANCO);
            campoCombo.setCaretColor(Estilos.TINTA);
            campoCombo.setSelectionColor(new java.awt.Color(0xD6E4FF));
            campoCombo.setSelectedTextColor(Estilos.TINTA);
        }

        spinnerStock.setModel(new SpinnerNumberModel(1, 0, 9999, 1));
        spinnerStock.setFont(Estilos.texto(13));
        if (spinnerStock.getEditor() instanceof JSpinner.DefaultEditor editor) {
            editor.getTextField().setFont(Estilos.texto(13));
            editor.getTextField().setForeground(Estilos.TINTA);
            editor.getTextField().setBackground(Estilos.BLANCO);
            editor.getTextField().setCaretColor(Estilos.TINTA);
        }

        btnLimpiar.addActionListener(e -> limpiar());
        btnGuardarProducto.addActionListener(e -> guardar());
    }

    private void guardar() {
        String nombreTexto = txtNombreProducto.getText().trim();
        if (nombreTexto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Escribe el nombre de la artesanía.");
            return;
        }
        double precioValor;
        try {
            precioValor = Double.parseDouble(txtPrecio.getText().trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El precio debe ser un número, por ejemplo: 150 o 150.50");
            return;
        }
        if (precioValor <= 0) {
            JOptionPane.showMessageDialog(this, "El precio debe ser mayor que cero.");
            return;
        }
        Object itemCategoria = cmbCategoria.getEditor().getItem();
        String categoriaTexto = itemCategoria == null ? "" : itemCategoria.toString().trim();
        if (categoriaTexto.isEmpty()) {
            categoriaTexto = "Textiles";
        }

        Producto producto = new Producto(0, nombreTexto, txtDescripcion.getText().trim(), precioValor,
                (Integer) spinnerStock.getValue(), categoriaTexto,
                archivoImagen == null ? "" : archivoImagen.getAbsolutePath());
        try {
            productoDAO.insertar(producto);
            JOptionPane.showMessageDialog(this, "Artesanía registrada en la base de datos.");
            limpiar();
            if (ventana != null) {
                ventana.mostrar("catalogo");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "No se pudo guardar la artesanía:\n" + e.getMessage(),
                    "Error de base de datos", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiar() {
        txtNombreProducto.setText("");
        txtPrecio.setText("");
        txtImagenProducto.setText("");
        archivoImagen = null;
        lblVistaPreviaImagen.setIcon(null);
        lblVistaPreviaImagen.setText("Sin imagen");
        txtDescripcion.setText("");
        spinnerStock.setValue(1);
        cmbCategoria.setSelectedItem("Textiles");
        txtNombreProducto.requestFocusInWindow();
    }

    private void elegirImagen() {
        JFileChooser selector = new JFileChooser();
        selector.setDialogTitle("Selecciona la foto de la artesanía");
        selector.setFileFilter(new FileNameExtensionFilter(
                "Imágenes (png, jpg, jpeg, gif)", "png", "jpg", "jpeg", "gif"));
        if (selector.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        File origen = selector.getSelectedFile();
        try {
            File carpeta = new File(System.getProperty("user.home"), "PAEC-imagenes");
            if (!carpeta.isDirectory() && !carpeta.mkdirs()) {
                throw new IOException("No se pudo crear la carpeta " + carpeta.getAbsolutePath());
            }
            String nombreArchivo = origen.getName();
            String extension = nombreArchivo.contains(".")
                    ? nombreArchivo.substring(nombreArchivo.lastIndexOf('.'))
                    : ".png";
            File destino = new File(carpeta, "artesania-" + System.currentTimeMillis()
                    + extension.toLowerCase());
            Files.copy(origen.toPath(), destino.toPath(), StandardCopyOption.REPLACE_EXISTING);
            archivoImagen = destino;
            txtImagenProducto.setText(destino.getName());
            mostrarVistaPrevia(destino);
        } catch (Exception error) {
            JOptionPane.showMessageDialog(this, "No se pudo cargar la imagen:\n" + error.getMessage(),
                    "Imagen de la artesanía", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void mostrarVistaPrevia(File archivoFoto) {
        ImageIcon icono = new ImageIcon(archivoFoto.getAbsolutePath());
        if (icono.getIconWidth() <= 0) {
            return;
        }
        Image escalada = icono.getImage().getScaledInstance(92, 68, Image.SCALE_SMOOTH);
        lblVistaPreviaImagen.setIcon(new ImageIcon(escalada));
        lblVistaPreviaImagen.setText("");
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        panelCabeceraRegistro = new javax.swing.JPanel();
        lblTituloRegistro = new javax.swing.JLabel();
        lblDescripcionRegistro = new javax.swing.JLabel();
        panelCartaRegistro = new javax.swing.JPanel();
        panelFormularioRegistro = new javax.swing.JPanel();
        lblCampoNombreProducto = new javax.swing.JLabel();
        txtNombreProducto = new javax.swing.JTextField();
        lblCampoCategoria = new javax.swing.JLabel();
        cmbCategoria = new javax.swing.JComboBox();
        lblCampoPrecio = new javax.swing.JLabel();
        txtPrecio = new javax.swing.JTextField();
        lblCampoStock = new javax.swing.JLabel();
        spinnerStock = new javax.swing.JSpinner();
        lblCampoImagen = new javax.swing.JLabel();
        panelImagenSeleccion = new javax.swing.JPanel();
        lblVistaPreviaImagen = new javax.swing.JLabel();
        txtImagenProducto = new javax.swing.JTextField();
        btnSeleccionarImagen = new tienda.paec.ui.BotonSecundario();
        lblCampoDescripcion = new javax.swing.JLabel();
        scrollDescripcion = new javax.swing.JScrollPane();
        txtDescripcion = new javax.swing.JTextArea();
        panelAccionesRegistro = new javax.swing.JPanel();
        rellenoAcciones = new javax.swing.JLabel();
        btnLimpiar = new tienda.paec.ui.BotonSecundario();
        btnGuardarProducto = new tienda.paec.ui.BotonPrimario();

        setBackground(new java.awt.Color(247, 246, 244));
        setLayout(new java.awt.GridBagLayout());

        panelCabeceraRegistro.setLayout(new java.awt.GridBagLayout());

        lblTituloRegistro.setText("Registrar artesanía");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        panelCabeceraRegistro.add(lblTituloRegistro, gridBagConstraints);

        lblDescripcionRegistro.setText("Agrega un nuevo producto al catálogo; se guarda en la tabla productos.");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 0, 0, 0);
        panelCabeceraRegistro.add(lblDescripcionRegistro, gridBagConstraints);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        add(panelCabeceraRegistro, gridBagConstraints);

        panelCartaRegistro.setBackground(new java.awt.Color(255, 255, 255));
        panelCartaRegistro.setLayout(new java.awt.BorderLayout());

        panelFormularioRegistro.setLayout(new java.awt.GridBagLayout());

        lblCampoNombreProducto.setText("Nombre de la artesanía");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(7, 0, 7, 14);
        panelFormularioRegistro.add(lblCampoNombreProducto, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(7, 0, 7, 0);
        panelFormularioRegistro.add(txtNombreProducto, gridBagConstraints);

        lblCampoCategoria.setText("Categoría");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(7, 0, 7, 14);
        panelFormularioRegistro.add(lblCampoCategoria, gridBagConstraints);

        cmbCategoria.setEditable(true);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(7, 0, 7, 0);
        panelFormularioRegistro.add(cmbCategoria, gridBagConstraints);

        lblCampoPrecio.setText("Precio (MXN)");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(7, 0, 7, 14);
        panelFormularioRegistro.add(lblCampoPrecio, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(7, 0, 7, 0);
        panelFormularioRegistro.add(txtPrecio, gridBagConstraints);

        lblCampoStock.setText("Stock inicial");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(7, 0, 7, 14);
        panelFormularioRegistro.add(lblCampoStock, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(7, 0, 7, 0);
        panelFormularioRegistro.add(spinnerStock, gridBagConstraints);

        lblCampoImagen.setText("Imagen (opcional)");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(7, 0, 7, 14);
        panelFormularioRegistro.add(lblCampoImagen, gridBagConstraints);

        panelImagenSeleccion.setOpaque(false);
        panelImagenSeleccion.setLayout(new java.awt.GridBagLayout());

        lblVistaPreviaImagen.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblVistaPreviaImagen.setText("Sin imagen");
        lblVistaPreviaImagen.setPreferredSize(new java.awt.Dimension(96, 96));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 0, 10);
        panelImagenSeleccion.add(lblVistaPreviaImagen, gridBagConstraints);

        txtImagenProducto.setEditable(false);
        txtImagenProducto.setFocusable(false);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        panelImagenSeleccion.add(txtImagenProducto, gridBagConstraints);

        btnSeleccionarImagen.setText("Elegir imagen…");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.insets = new java.awt.Insets(0, 10, 0, 0);
        panelImagenSeleccion.add(btnSeleccionarImagen, gridBagConstraints);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(7, 0, 7, 0);
        panelFormularioRegistro.add(panelImagenSeleccion, gridBagConstraints);

        lblCampoDescripcion.setText("Descripción");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.EAST;
        gridBagConstraints.insets = new java.awt.Insets(7, 0, 7, 14);
        panelFormularioRegistro.add(lblCampoDescripcion, gridBagConstraints);

        scrollDescripcion.setBorder(null);
        scrollDescripcion.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scrollDescripcion.setOpaque(false);

        txtDescripcion.setColumns(20);
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setRows(4);
        txtDescripcion.setWrapStyleWord(true);
        scrollDescripcion.setViewportView(txtDescripcion);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(7, 0, 7, 0);
        panelFormularioRegistro.add(scrollDescripcion, gridBagConstraints);

        panelCartaRegistro.add(panelFormularioRegistro, java.awt.BorderLayout.CENTER);

        panelAccionesRegistro.setLayout(new java.awt.GridBagLayout());
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 0, 10);
        panelAccionesRegistro.add(rellenoAcciones, gridBagConstraints);

        btnLimpiar.setText("Limpiar");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 0, 10);
        panelAccionesRegistro.add(btnLimpiar, gridBagConstraints);

        btnGuardarProducto.setText("Guardar artesanía");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 0;
        panelAccionesRegistro.add(btnGuardarProducto, gridBagConstraints);

        panelCartaRegistro.add(panelAccionesRegistro, java.awt.BorderLayout.SOUTH);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weighty = 1.0;
        add(panelCartaRegistro, gridBagConstraints);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private tienda.paec.ui.BotonPrimario btnGuardarProducto;
    private tienda.paec.ui.BotonSecundario btnLimpiar;
    private tienda.paec.ui.BotonSecundario btnSeleccionarImagen;
    private javax.swing.JComboBox cmbCategoria;
    private javax.swing.JLabel lblCampoCategoria;
    private javax.swing.JLabel lblCampoDescripcion;
    private javax.swing.JLabel lblCampoImagen;
    private javax.swing.JLabel lblCampoNombreProducto;
    private javax.swing.JLabel lblCampoPrecio;
    private javax.swing.JLabel lblCampoStock;
    private javax.swing.JLabel lblDescripcionRegistro;
    private javax.swing.JLabel lblTituloRegistro;
    private javax.swing.JLabel lblVistaPreviaImagen;
    private javax.swing.JPanel panelAccionesRegistro;
    private javax.swing.JPanel panelCabeceraRegistro;
    private javax.swing.JPanel panelCartaRegistro;
    private javax.swing.JPanel panelFormularioRegistro;
    private javax.swing.JPanel panelImagenSeleccion;
    private javax.swing.JLabel rellenoAcciones;
    private javax.swing.JScrollPane scrollDescripcion;
    private javax.swing.JSpinner spinnerStock;
    private javax.swing.JTextArea txtDescripcion;
    private javax.swing.JTextField txtImagenProducto;
    private javax.swing.JTextField txtNombreProducto;
    private javax.swing.JTextField txtPrecio;
    // End of variables declaration//GEN-END:variables
}
