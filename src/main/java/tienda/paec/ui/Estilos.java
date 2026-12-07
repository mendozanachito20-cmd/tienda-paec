package tienda.paec.ui;

import javax.swing.*;
import javax.swing.border.AbstractBorder;
import javax.swing.border.Border;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.util.Locale;

/** Paleta de colores, fuentes y fábrica de componentes con el estilo del boceto. */
public final class Estilos {

    public static final Color TINTA = new Color(0x1C1C1E);
    public static final Color TINTA_SUAVE = new Color(0x6E6E73);
    public static final Color FONDO = new Color(0xF7F6F4);
    public static final Color BLANCO = Color.WHITE;
    public static final Color LINEA = new Color(0xD9D7D2);
    public static final Color HOVER_OSCURO = new Color(0x3A3A3C);
    public static final Color FONDO_SUAVE = new Color(0xF1EFEC);

    private Estilos() {
    }

    public static Font fuente(int estilo, int tam) {
        return new Font("Segoe UI", estilo, tam);
    }

    public static Font titulo(int tam) {
        return fuente(Font.BOLD, tam);
    }

    public static Font texto(int tam) {
        return fuente(Font.PLAIN, tam);
    }

    public static String moneda(double valor) {
        return "$" + String.format(Locale.US, "%,.2f", valor);
    }

    public static JButton primario(String texto) {
        return new BotonPrimario(texto);
    }

    public static JButton secundario(String texto) {
        return new BotonSecundario(texto);
    }

    /** Aplica el aspecto de campo de texto a un JTextField creado por el Diseñador. */
    public static void aplicarCampo(JTextField campo) {
        campo.setFont(texto(14));
        campo.setForeground(TINTA);
        campo.setBackground(BLANCO);
        campo.setCaretColor(TINTA);
        campo.setSelectionColor(new Color(0xD6E4FF));
        campo.setSelectedTextColor(TINTA);
        campo.setDisabledTextColor(TINTA_SUAVE);
        campo.setOpaque(true);
        campo.setBorder(new CompoundBorder(new BordeRedondeado(LINEA, 10),
                new EmptyBorder(6, 12, 6, 12)));
    }

    public static JTextField campo() {
        JTextField campo = new JTextField();
        aplicarCampo(campo);
        return campo;
    }

    /** Aplica el aspecto de área de texto a un JTextArea creado por el Diseñador. */
    public static void aplicarArea(JTextArea area) {
        area.setFont(texto(14));
        area.setForeground(TINTA);
        area.setBackground(BLANCO);
        area.setCaretColor(TINTA);
        area.setSelectionColor(new Color(0xD6E4FF));
        area.setSelectedTextColor(TINTA);
        area.setOpaque(true);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setBorder(new CompoundBorder(new BordeRedondeado(LINEA, 10),
                new EmptyBorder(6, 12, 6, 12)));
    }

    public static JTextArea area() {
        JTextArea area = new JTextArea(4, 20);
        aplicarArea(area);
        return area;
    }

    public static Border tarjeta() {
        return new CompoundBorder(new BordeRedondeado(LINEA, 16, 16), new EmptyBorder(16, 16, 16, 16));
    }

    public static JPanel panelCarta() {
        JPanel panel = new JPanel();
        panel.setBackground(BLANCO);
        panel.setBorder(tarjeta());
        return panel;
    }

    public static JLabel etiqueta(String texto, Font fuente, Color color) {
        JLabel label = new JLabel(texto);
        label.setFont(fuente);
        label.setForeground(color);
        return label;
    }

    public static JScrollPane scroll(Component vista) {
        JScrollPane scroll = new JScrollPane(vista);
        scroll.setBorder(null);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        return scroll;
    }

    /** Texto gris de ayuda dentro del campo, sin necesidad de librerías externas. */
    public static void placeholder(JTextField campo, String texto) {
        campo.putClientProperty("placeholder", texto);
        campo.setForeground(TINTA_SUAVE);
        campo.setText(texto);
        campo.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (esPlaceholder(campo)) {
                    campo.setText("");
                    campo.setForeground(TINTA);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (campo.getText().isBlank()) {
                    campo.setForeground(TINTA_SUAVE);
                    campo.setText(texto);
                }
            }
        });
    }

    public static String textoReal(JTextField campo) {
        return esPlaceholder(campo) ? "" : campo.getText().trim();
    }

    private static boolean esPlaceholder(JTextField campo) {
        Object placeholder = campo.getClientProperty("placeholder");
        return placeholder != null
                && campo.getForeground().equals(TINTA_SUAVE)
                && campo.getText().equals(placeholder);
    }

    // ---------------------------------------------------------- borde redondeado
    public static final class BordeRedondeado extends AbstractBorder {

        private final Color color;
        private final int radio;
        private final int margen;

        public BordeRedondeado(Color color, int radio, int margen) {
            this.color = color;
            this.radio = radio;
            this.margen = margen;
        }

        public BordeRedondeado(Color color, int radio) {
            this(color, radio, 0);
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int ancho, int alto) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.setStroke(new BasicStroke(1.1f));
            g2.drawRoundRect(x, y, ancho - 1, alto - 1, radio, radio);
            g2.dispose();
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(margen, margen, margen, margen);
        }

        @Override
        public Insets getBorderInsets(Component c, Insets insets) {
            insets.set(margen, margen, margen, margen);
            return insets;
        }

        @Override
        public boolean isBorderOpaque() {
            return false;
        }
    }
}
