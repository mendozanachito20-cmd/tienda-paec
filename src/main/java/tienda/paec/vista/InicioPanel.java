package tienda.paec.vista;

import tienda.paec.ui.Estilos;
import tienda.paec.ui.FotoRedondeada;
import tienda.paec.ui.Iconos;

import javax.swing.JPanel;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import java.awt.Cursor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.LinkedHashMap;
import java.util.Map;

/** Página principal (inicio): banner y categorías, como en el boceto. */
public class InicioPanel extends JPanel {

    private final Map<String, JPanel> tiles = new LinkedHashMap<>();
    private VentanaPrincipal ventana;

    public InicioPanel() {
        initComponents();
        configurar();
    }

    public InicioPanel(VentanaPrincipal ventana) {
        this();
        conectar(ventana);
    }

    public void conectar(VentanaPrincipal ventana) {
        this.ventana = ventana;
    }

    private void configurar() {
        setBorder(javax.swing.BorderFactory.createEmptyBorder(18, 28, 18, 28));
        lblTitulo.setFont(Estilos.fuente(1, 30));
        lblSubtitulo.setFont(Estilos.fuente(0, 14));
        lblCategorias.setFont(Estilos.fuente(1, 18));
        lblNombreTextiles.setFont(Estilos.fuente(1, 13));
        lblNombreBordados.setFont(Estilos.fuente(1, 13));
        lblNombreGorras.setFont(Estilos.fuente(1, 13));
        lblNombreGuantes.setFont(Estilos.fuente(1, 13));
        lblNombreChalecos.setFont(Estilos.fuente(1, 13));
        panelImagen.setPreferredSize(new java.awt.Dimension(430, 250));
        lblIconoTextiles.setPreferredSize(new java.awt.Dimension(34, 34));
        lblIconoBordados.setPreferredSize(new java.awt.Dimension(34, 34));
        lblIconoGorras.setPreferredSize(new java.awt.Dimension(34, 34));
        lblIconoGuantes.setPreferredSize(new java.awt.Dimension(34, 34));
        lblIconoChalecos.setPreferredSize(new java.awt.Dimension(34, 34));
        setBackground(Estilos.FONDO);

        panelPortada.setBackground(Estilos.BLANCO);
        panelPortada.setBorder(new CompoundBorder(new Estilos.BordeRedondeado(Estilos.LINEA, 18),
                new EmptyBorder(24, 24, 24, 28)));

        panelImagen.setOpaque(false);

        panelTexto.setOpaque(false);
        lblTitulo.setForeground(Estilos.TINTA);
        lblSubtitulo.setForeground(Estilos.TINTA_SUAVE);
        lblCategorias.setForeground(Estilos.TINTA);

        btnComprar.addActionListener(e -> {
            if (ventana != null) {
                ventana.mostrar("catalogo");
            }
        });

        tiles.put("Textiles", tileTextiles);
        tiles.put("Bordados", tileBordados);
        tiles.put("Gorras", tileGorras);
        tiles.put("Guantes", tileGuantes);
        tiles.put("Chalecos", tileChalecos);
        for (Map.Entry<String, JPanel> entrada : tiles.entrySet()) {
            prepararTile(entrada.getValue(), entrada.getKey());
        }

        lblIconoTextiles.setIcon(Iconos.categoria("Textiles", 34, Estilos.TINTA));
        lblIconoBordados.setIcon(Iconos.categoria("Bordados", 34, Estilos.TINTA));
        lblIconoGorras.setIcon(Iconos.categoria("Gorras", 34, Estilos.TINTA));
        lblIconoGuantes.setIcon(Iconos.categoria("Guantes", 34, Estilos.TINTA));
        lblIconoChalecos.setIcon(Iconos.categoria("Chalecos", 34, Estilos.TINTA));
    }

    private void prepararTile(JPanel tile, String categoria) {
        tile.setBackground(Estilos.BLANCO);
        tile.setBorder(new CompoundBorder(new Estilos.BordeRedondeado(Estilos.LINEA, 14),
                new EmptyBorder(16, 10, 16, 10)));
        tile.setCursor(new Cursor(Cursor.HAND_CURSOR));
        tile.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (ventana != null) {
                    ventana.abrirCategoria(categoria);
                }
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                tile.setBackground(Estilos.FONDO_SUAVE);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                tile.setBackground(Estilos.BLANCO);
            }
        });
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        panelPortada = new javax.swing.JPanel();
        panelImagen = new javax.swing.JPanel();
        fotoPortada = new tienda.paec.ui.FotoRedondeada();
        panelTexto = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        lblSubtitulo = new javax.swing.JLabel();
        btnComprar = new tienda.paec.ui.BotonPrimario();
        rellenoTexto = new javax.swing.JLabel();
        panelCategorias = new javax.swing.JPanel();
        lblCategorias = new javax.swing.JLabel();
        panelTiles = new javax.swing.JPanel();
        tileTextiles = new javax.swing.JPanel();
        lblIconoTextiles = new javax.swing.JLabel();
        lblNombreTextiles = new javax.swing.JLabel();
        rellenoTile1 = new javax.swing.JLabel();
        tileBordados = new javax.swing.JPanel();
        lblIconoBordados = new javax.swing.JLabel();
        lblNombreBordados = new javax.swing.JLabel();
        rellenoTile2 = new javax.swing.JLabel();
        tileGorras = new javax.swing.JPanel();
        lblIconoGorras = new javax.swing.JLabel();
        lblNombreGorras = new javax.swing.JLabel();
        rellenoTile3 = new javax.swing.JLabel();
        tileGuantes = new javax.swing.JPanel();
        lblIconoGuantes = new javax.swing.JLabel();
        lblNombreGuantes = new javax.swing.JLabel();
        rellenoTile4 = new javax.swing.JLabel();
        tileChalecos = new javax.swing.JPanel();
        lblIconoChalecos = new javax.swing.JLabel();
        lblNombreChalecos = new javax.swing.JLabel();
        rellenoTile5 = new javax.swing.JLabel();
        rellenoCategorias = new javax.swing.JLabel();
        rellenoInicio = new javax.swing.JLabel();

        setBackground(new java.awt.Color(247, 246, 244));
        setLayout(new java.awt.GridBagLayout());

        panelPortada.setBackground(new java.awt.Color(255, 255, 255));
        panelPortada.setLayout(new java.awt.GridBagLayout());

        panelImagen.setPreferredSize(new java.awt.Dimension(430, 430));
        panelImagen.setLayout(new java.awt.GridBagLayout());

        fotoPortada.setArchivo("portada-iglesia.png");
        fotoPortada.setPreferredSize(new java.awt.Dimension(430, 430));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        panelImagen.add(fotoPortada, gridBagConstraints);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridheight = 4;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 0, 28);
        panelPortada.add(panelImagen, gridBagConstraints);

        panelTexto.setLayout(new java.awt.GridBagLayout());

        lblTitulo.setText("<html>Artesanías de<br>La Concepción de los Baños</html>");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        panelTexto.add(lblTitulo, gridBagConstraints);

        lblSubtitulo.setText("<html>Piezas hechas a mano por artesanos de la región: textiles, bordados, gorras, guantes y chalecos.</html>");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(10, 0, 0, 0);
        panelTexto.add(lblSubtitulo, gridBagConstraints);

        btnComprar.setText("Comprar ahora");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.insets = new java.awt.Insets(20, 0, 0, 0);
        panelTexto.add(btnComprar, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.weighty = 1.0;
        panelTexto.add(rellenoTexto, gridBagConstraints);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridheight = 4;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        panelPortada.add(panelTexto, gridBagConstraints);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        add(panelPortada, gridBagConstraints);

        panelCategorias.setLayout(new java.awt.GridBagLayout());

        lblCategorias.setText("Categorías");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 5;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = 1.0;
        panelCategorias.add(lblCategorias, gridBagConstraints);

        panelTiles.setLayout(new java.awt.GridBagLayout());

        tileTextiles.setBackground(new java.awt.Color(255, 255, 255));
        tileTextiles.setLayout(new java.awt.GridBagLayout());
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        tileTextiles.add(lblIconoTextiles, gridBagConstraints);

        lblNombreTextiles.setText("Textiles");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.insets = new java.awt.Insets(8, 0, 0, 0);
        tileTextiles.add(lblNombreTextiles, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weighty = 1.0;
        tileTextiles.add(rellenoTile1, gridBagConstraints);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 0, 14);
        panelTiles.add(tileTextiles, gridBagConstraints);

        tileBordados.setBackground(new java.awt.Color(255, 255, 255));
        tileBordados.setLayout(new java.awt.GridBagLayout());
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        tileBordados.add(lblIconoBordados, gridBagConstraints);

        lblNombreBordados.setText("Bordados");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.insets = new java.awt.Insets(8, 0, 0, 0);
        tileBordados.add(lblNombreBordados, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weighty = 1.0;
        tileBordados.add(rellenoTile2, gridBagConstraints);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 0, 14);
        panelTiles.add(tileBordados, gridBagConstraints);

        tileGorras.setBackground(new java.awt.Color(255, 255, 255));
        tileGorras.setToolTipText("");
        tileGorras.setLayout(new java.awt.GridBagLayout());
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        tileGorras.add(lblIconoGorras, gridBagConstraints);

        lblNombreGorras.setText("Gorras");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.insets = new java.awt.Insets(8, 0, 0, 0);
        tileGorras.add(lblNombreGorras, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weighty = 1.0;
        tileGorras.add(rellenoTile3, gridBagConstraints);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 0, 14);
        panelTiles.add(tileGorras, gridBagConstraints);

        tileGuantes.setBackground(new java.awt.Color(255, 255, 255));
        tileGuantes.setLayout(new java.awt.GridBagLayout());
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        tileGuantes.add(lblIconoGuantes, gridBagConstraints);

        lblNombreGuantes.setText("Guantes");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.insets = new java.awt.Insets(8, 0, 0, 0);
        tileGuantes.add(lblNombreGuantes, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weighty = 1.0;
        tileGuantes.add(rellenoTile4, gridBagConstraints);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 0, 14);
        panelTiles.add(tileGuantes, gridBagConstraints);

        tileChalecos.setBackground(new java.awt.Color(255, 255, 255));
        tileChalecos.setLayout(new java.awt.GridBagLayout());
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        tileChalecos.add(lblIconoChalecos, gridBagConstraints);

        lblNombreChalecos.setText("Chalecos");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.insets = new java.awt.Insets(8, 0, 0, 0);
        tileChalecos.add(lblNombreChalecos, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weighty = 1.0;
        tileChalecos.add(rellenoTile5, gridBagConstraints);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 4;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        panelTiles.add(tileChalecos, gridBagConstraints);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.gridwidth = 5;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(12, 0, 0, 0);
        panelCategorias.add(panelTiles, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.gridwidth = 5;
        gridBagConstraints.weighty = 1.0;
        panelCategorias.add(rellenoCategorias, gridBagConstraints);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(22, 0, 0, 0);
        add(panelCategorias, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weighty = 1.0;
        add(rellenoInicio, gridBagConstraints);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private tienda.paec.ui.BotonPrimario btnComprar;
    private tienda.paec.ui.FotoRedondeada fotoPortada;
    private javax.swing.JLabel lblCategorias;
    private javax.swing.JLabel lblIconoBordados;
    private javax.swing.JLabel lblIconoChalecos;
    private javax.swing.JLabel lblIconoGorras;
    private javax.swing.JLabel lblIconoGuantes;
    private javax.swing.JLabel lblIconoTextiles;
    private javax.swing.JLabel lblNombreBordados;
    private javax.swing.JLabel lblNombreChalecos;
    private javax.swing.JLabel lblNombreGorras;
    private javax.swing.JLabel lblNombreGuantes;
    private javax.swing.JLabel lblNombreTextiles;
    private javax.swing.JLabel lblSubtitulo;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel panelCategorias;
    private javax.swing.JPanel panelImagen;
    private javax.swing.JPanel panelPortada;
    private javax.swing.JPanel panelTexto;
    private javax.swing.JPanel panelTiles;
    private javax.swing.JLabel rellenoCategorias;
    private javax.swing.JLabel rellenoInicio;
    private javax.swing.JLabel rellenoTexto;
    private javax.swing.JLabel rellenoTile1;
    private javax.swing.JLabel rellenoTile2;
    private javax.swing.JLabel rellenoTile3;
    private javax.swing.JLabel rellenoTile4;
    private javax.swing.JLabel rellenoTile5;
    private javax.swing.JPanel tileBordados;
    private javax.swing.JPanel tileChalecos;
    private javax.swing.JPanel tileGorras;
    private javax.swing.JPanel tileGuantes;
    private javax.swing.JPanel tileTextiles;
    // End of variables declaration//GEN-END:variables
}
