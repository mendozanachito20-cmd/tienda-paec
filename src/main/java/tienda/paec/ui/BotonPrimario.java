package tienda.paec.ui;

import javax.swing.JButton;
import javax.swing.border.EmptyBorder;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Botón negro tipo píldora. Es un bean con constructor sin argumentos para que
 * el Diseñador de NetBeans pueda mostrarlo y usarlo en los JPanel Form.
 */
public class BotonPrimario extends JButton {

    private boolean encima;

    public BotonPrimario() {
        this("");
    }

    public BotonPrimario(String texto) {
        super(texto);
        setFont(Estilos.fuente(Font.BOLD, 13));
        setForeground(Color.WHITE);
        setOpaque(false);
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setBorder(new EmptyBorder(10, 20, 10, 20));
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                encima = true;
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                encima = false;
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(encima ? Estilos.HOVER_OSCURO : Estilos.TINTA);
        g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 32, 32);
        g2.dispose();
        super.paintComponent(g);
    }

    @Override
    protected void paintBorder(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(Estilos.TINTA);
        g2.setStroke(new BasicStroke(1.1f));
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 32, 32);
        g2.dispose();
    }
}
