package tienda.paec.ui;

import javax.swing.JComponent;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;

/** Foto de la comunidad recortada para llenar el espacio y con esquinas redondeadas. */
public class FotoRedondeada extends JComponent {

    private String archivo;
    private int radio = 16;
    private BufferedImage imagen;

    public FotoRedondeada() {
        setPreferredSize(new Dimension(160, 100));
        setMinimumSize(getPreferredSize());
    }

    public FotoRedondeada(String archivo, int ancho, int alto) {
        this(archivo, ancho, alto, 16);
    }

    public FotoRedondeada(String archivo, int ancho, int alto, int radio) {
        this.radio = radio;
        setPreferredSize(new Dimension(ancho, alto));
        setMinimumSize(getPreferredSize());
        setArchivo(archivo);
    }

    public String getArchivo() {
        return archivo;
    }

    public void setArchivo(String archivo) {
        this.archivo = archivo;
        this.imagen = ImagenUtil.cargar(archivo, archivo);
        repaint();
    }

    public int getRadio() {
        return radio;
    }

    public void setRadio(int radio) {
        this.radio = radio;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        int ancho = getWidth();
        int alto = getHeight();
        g2.setClip(new RoundRectangle2D.Double(0, 0, ancho, alto, radio, radio));
        if (imagen == null) {
            g2.setColor(Estilos.FONDO_SUAVE);
            g2.fillRect(0, 0, ancho, alto);
            g2.dispose();
            return;
        }
        double escala = Math.max(ancho / (double) imagen.getWidth(), alto / (double) imagen.getHeight());
        int dibujoAncho = (int) Math.ceil(imagen.getWidth() * escala);
        int dibujoAlto = (int) Math.ceil(imagen.getHeight() * escala);
        g2.drawImage(imagen, (ancho - dibujoAncho) / 2, (alto - dibujoAlto) / 2, dibujoAncho, dibujoAlto, null);
        g2.dispose();
    }
}
