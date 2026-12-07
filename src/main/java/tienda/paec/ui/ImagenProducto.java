package tienda.paec.ui;

import javax.swing.JComponent;
import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Path2D;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

/**
 * Miniatura de producto: carga una URL, un archivo elegido por el usuario
 * o la foto empaquetada del catálogo; si nada existe, dibuja el marcador.
 */
public class ImagenProducto extends JComponent {

    private String url;
    private String nombre;
    private BufferedImage imagen;

    public ImagenProducto() {
        this(null, null, 172, 118);
    }

    public ImagenProducto(String url, int ancho, int alto) {
        this(url, null, ancho, alto);
    }

    public ImagenProducto(String url, String nombre, int ancho, int alto) {
        this.url = url;
        this.nombre = nombre;
        setPreferredSize(new Dimension(ancho, alto));
        setMinimumSize(getPreferredSize());
        setMaximumSize(getPreferredSize());
        recargar();
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
        recargar();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
        recargar();
    }

    private void recargar() {
        List<String> recursos = new ArrayList<>();
        String slug = ImagenUtil.slug(nombre);
        if (!slug.isEmpty()) {
            recursos.add("productos/" + slug + ".png");
        }
        if (url != null && !url.isBlank()) {
            recursos.add("productos/" + url.trim());
        }
        imagen = ImagenUtil.cargar(url, recursos.toArray(new String[0]));
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int ancho = getWidth();
        int alto = getHeight();
        g2.setColor(Estilos.FONDO_SUAVE);
        g2.fillRoundRect(0, 0, ancho, alto, 14, 14);
        if (imagen != null) {
            g2.setClip(new RoundRectangle2D.Double(0, 0, ancho, alto, 14, 14));
            double escala = Math.max(ancho / (double) imagen.getWidth(), alto / (double) imagen.getHeight());
            int w = (int) Math.ceil(imagen.getWidth() * escala);
            int h = (int) Math.ceil(imagen.getHeight() * escala);
            g2.drawImage(imagen, (ancho - w) / 2, (alto - h) / 2, w, h, null);
        } else {
            dibujarMarcador(g2, ancho, alto);
        }
        g2.dispose();
    }

    private void dibujarMarcador(Graphics2D g2, int ancho, int alto) {
        g2.setColor(new Color(0xB9B5AD));
        g2.setStroke(new BasicStroke(1.6f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        double marcoW = Math.min(ancho * 0.62, alto * 0.95);
        double marcoH = marcoW * 0.72;
        double mx = (ancho - marcoW) / 2;
        double my = (alto - marcoH) / 2;
        g2.draw(new RoundRectangle2D.Double(mx, my, marcoW, marcoH, 6, 6));
        g2.draw(new Ellipse2D.Double(mx + marcoW * 0.6, my + marcoH * 0.13, marcoW * 0.16, marcoW * 0.16));
        Path2D montana = new Path2D.Double();
        montana.moveTo(mx + marcoW * 0.08, my + marcoH * 0.82);
        montana.lineTo(mx + marcoW * 0.34, my + marcoH * 0.36);
        montana.lineTo(mx + marcoW * 0.54, my + marcoH * 0.64);
        montana.lineTo(mx + marcoW * 0.66, my + marcoH * 0.48);
        montana.lineTo(mx + marcoW * 0.92, my + marcoH * 0.82);
        montana.closePath();
        g2.draw(montana);
    }
}
