package tienda.paec.ui;

import javax.swing.Icon;
import java.awt.*;
import java.awt.geom.*;
import java.util.function.Consumer;

/** Íconos vectoriales dibujados con Graphics2D (sin imágenes externas). */
public final class Iconos {

    private Iconos() {
    }

    public static Icon dibujo(int tam, Color color, Consumer<Graphics2D> trazo) {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.translate(x, y);
                double escala = tam / 32.0;
                g2.scale(escala, escala);
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(color);
                g2.setStroke(new BasicStroke(1.8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                trazo.accept(g2);
                g2.dispose();
            }

            @Override
            public int getIconWidth() {
                return tam;
            }

            @Override
            public int getIconHeight() {
                return tam;
            }
        };
    }

    /** Logotipo: roseta de 8 pétalos como en el boceto. */
    public static Icon logo(int tam) {
        return dibujo(tam, Estilos.TINTA, g2 -> {
            for (int i = 0; i < 8; i++) {
                Graphics2D pétalo = (Graphics2D) g2.create();
                pétalo.rotate(Math.toRadians(i * 45), 16, 16);
                pétalo.draw(new Ellipse2D.Double(13.5, 3.5, 5, 11));
                pétalo.dispose();
            }
            g2.fill(new Ellipse2D.Double(14, 14, 4, 4));
        });
    }

    public static Icon categoria(String nombre, int tam, Color color) {
        return switch (nombre == null ? "" : nombre.toLowerCase()) {
            case "textiles" -> dibujo(tam, color, Iconos::camisa);
            case "bordados" -> dibujo(tam, color, Iconos::flor);
            case "gorras" -> dibujo(tam, color, Iconos::gorra);
            case "guantes" -> dibujo(tam, color, Iconos::guante);
            case "chalecos" -> dibujo(tam, color, Iconos::chaleco);
            default -> dibujo(tam, color, Iconos::flor);
        };
    }

    public static Icon lupa(int tam) {
        return dibujo(tam, Estilos.TINTA, g2 -> {
            g2.draw(new Ellipse2D.Double(7, 7, 13, 13));
            g2.draw(new Line2D.Double(18.5, 18.5, 26, 26));
        });
    }

    public static Icon carrito(int tam) {
        return dibujo(tam, Estilos.TINTA, g2 -> {
            g2.draw(new Line2D.Double(4, 6, 8, 6));
            g2.draw(new Line2D.Double(8, 6, 10.5, 18));
            Path2D cesta = new Path2D.Double();
            cesta.moveTo(9, 9);
            cesta.lineTo(27, 9);
            cesta.lineTo(24, 18);
            cesta.lineTo(11, 18);
            cesta.closePath();
            g2.draw(cesta);
            g2.fill(new Ellipse2D.Double(11, 22, 3.5, 3.5));
            g2.fill(new Ellipse2D.Double(20.5, 22, 3.5, 3.5));
        });
    }

    public static Icon basura(int tam) {
        return dibujo(tam, Estilos.TINTA_SUAVE, g2 -> {
            g2.draw(new Line2D.Double(8, 9, 24, 9));
            g2.draw(new Line2D.Double(13, 9, 13.5, 5.5));
            g2.draw(new Line2D.Double(19, 9, 18.5, 5.5));
            g2.draw(new Line2D.Double(13.5, 5.5, 18.5, 5.5));
            Path2D cuerpo = new Path2D.Double();
            cuerpo.moveTo(10, 9);
            cuerpo.lineTo(22, 9);
            cuerpo.lineTo(20.5, 26);
            cuerpo.lineTo(11.5, 26);
            cuerpo.closePath();
            g2.draw(cuerpo);
            g2.draw(new Line2D.Double(14, 12.5, 14.5, 22.5));
            g2.draw(new Line2D.Double(18, 12.5, 17.5, 22.5));
        });
    }

    public static Icon check(int tam, Color color) {
        return dibujo(tam, color, g2 -> {
            g2.draw(new Ellipse2D.Double(4, 4, 24, 24));
            g2.setStroke(new BasicStroke(2.4f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            Path2D chulo = new Path2D.Double();
            chulo.moveTo(10, 16.5);
            chulo.lineTo(14.5, 21);
            chulo.lineTo(22, 11);
            g2.draw(chulo);
        });
    }

    public static Icon caja(int tam) {
        return dibujo(tam, Estilos.TINTA, g2 -> {
            g2.draw(new Rectangle2D.Double(8, 13, 16, 13));
            g2.draw(new Line2D.Double(8, 13, 16, 7));
            g2.draw(new Line2D.Double(24, 13, 16, 7));
            g2.draw(new Line2D.Double(16, 7, 16, 13));
            g2.draw(new Line2D.Double(8, 13, 6, 12));
            g2.draw(new Line2D.Double(24, 13, 26, 12));
        });
    }

    public static Icon banco(int tam) {
        return dibujo(tam, Estilos.TINTA, g2 -> {
            g2.draw(new Line2D.Double(5, 13, 16, 5));
            g2.draw(new Line2D.Double(27, 13, 16, 5));
            g2.draw(new Line2D.Double(5, 13, 27, 13));
            for (double x : new double[]{9.5, 14, 18.5, 23}) {
                g2.draw(new Line2D.Double(x, 15.5, x, 23));
            }
            g2.draw(new Line2D.Double(5, 25.5, 27, 25.5));
        });
    }

    public static Icon tarjeta(int tam) {
        return dibujo(tam, Estilos.TINTA, g2 -> {
            g2.draw(new RoundRectangle2D.Double(4, 9, 24, 15, 4, 4));
            g2.draw(new Line2D.Double(4, 14.5, 28, 14.5));
            g2.fill(new Rectangle2D.Double(7.5, 18, 6, 3));
        });
    }

    // ----------------------------------------------------- trazos individuales
    private static void camisa(Graphics2D g2) {
        Path2D camisa = new Path2D.Double();
        camisa.moveTo(12, 5);
        camisa.lineTo(16, 8);
        camisa.lineTo(20, 5);
        camisa.lineTo(27, 8);
        camisa.lineTo(24, 14);
        camisa.lineTo(21, 12);
        camisa.lineTo(21, 27);
        camisa.lineTo(11, 27);
        camisa.lineTo(11, 12);
        camisa.lineTo(8, 14);
        camisa.lineTo(5, 8);
        camisa.closePath();
        g2.draw(camisa);
    }

    private static void flor(Graphics2D g2) {
        for (int i = 0; i < 5; i++) {
            double angulo = Math.toRadians(-90 + i * 72);
            double cx = 16 + 6.5 * Math.cos(angulo);
            double cy = 16 + 6.5 * Math.sin(angulo);
            g2.draw(new Ellipse2D.Double(cx - 4.5, cy - 4.5, 9, 9));
        }
        g2.fill(new Ellipse2D.Double(14, 14, 4, 4));
    }

    private static void gorra(Graphics2D g2) {
        g2.draw(new Arc2D.Double(7, 8, 18, 16, 0, 180, Arc2D.OPEN));
        g2.fill(new RoundRectangle2D.Double(3, 16.5, 18, 3.5, 3, 3));
        g2.fill(new Ellipse2D.Double(14.5, 5.5, 3, 3));
    }

    private static void guante(Graphics2D g2) {
        g2.draw(new RoundRectangle2D.Double(10, 6, 12, 19, 10, 10));
        g2.draw(new RoundRectangle2D.Double(6, 11, 7, 9, 6, 6));
        g2.draw(new Line2D.Double(10, 22, 22, 22));
    }

    private static void chaleco(Graphics2D g2) {
        Path2D chaleco = new Path2D.Double();
        chaleco.moveTo(11, 4);
        chaleco.lineTo(14.5, 7);
        chaleco.lineTo(17.5, 7);
        chaleco.lineTo(21, 4);
        chaleco.lineTo(25, 7);
        chaleco.lineTo(24, 27);
        chaleco.lineTo(18.5, 27);
        chaleco.lineTo(16, 14);
        chaleco.lineTo(13.5, 27);
        chaleco.lineTo(8, 27);
        chaleco.lineTo(7, 7);
        chaleco.closePath();
        g2.draw(chaleco);
    }
}
