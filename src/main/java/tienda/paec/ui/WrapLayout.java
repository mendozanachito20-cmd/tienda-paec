package tienda.paec.ui;

import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Insets;

/** FlowLayout que ajusta el ancho al contenedor y calcula bien el alto (grilla del catálogo). */
public class WrapLayout extends FlowLayout {

    public WrapLayout(int align, int hgap, int vgap) {
        super(align, hgap, vgap);
    }

    @Override
    public Dimension preferredLayoutSize(Container target) {
        return layoutSize(target, true);
    }

    @Override
    public Dimension minimumLayoutSize(Container target) {
        Dimension minimum = layoutSize(target, false);
        minimum.width -= (getHgap() + 1);
        return minimum;
    }

    private Dimension layoutSize(Container target, boolean preferred) {
        synchronized (target.getTreeLock()) {
            int targetWidth = target.getSize().width;
            Container contenedor = target;
            if (targetWidth == 0) {
                contenedor = target.getParent();
                targetWidth = contenedor == null ? Integer.MAX_VALUE : contenedor.getSize().width;
                if (targetWidth == 0) {
                    targetWidth = Integer.MAX_VALUE;
                }
            }
            int hgap = getHgap();
            int vgap = getVgap();
            Insets insets = target.getInsets();
            int espacioHorizontal = insets.left + insets.right + hgap * 2;
            int anchoMaximo = targetWidth - espacioHorizontal;

            Dimension dimensiones = new Dimension(0, 0);
            int anchoFila = 0;
            int altoFila = 0;
            int miembros = target.getComponentCount();
            for (int i = 0; i < miembros; i++) {
                Component componente = target.getComponent(i);
                if (componente.isVisible()) {
                    Dimension d = preferred ? componente.getPreferredSize() : componente.getMinimumSize();
                    if (anchoFila + d.width > anchoMaximo) {
                        agregarFila(dimensiones, anchoFila, altoFila);
                        anchoFila = 0;
                        altoFila = 0;
                    }
                    if (anchoFila != 0) {
                        anchoFila += hgap;
                    }
                    anchoFila += d.width;
                    altoFila = Math.max(altoFila, d.height);
                }
            }
            agregarFila(dimensiones, anchoFila, altoFila);
            dimensiones.width += espacioHorizontal;
            dimensiones.height += insets.top + insets.bottom + vgap * 2;

            Container scrollPane = SwingUtilities.getAncestorOfClass(JScrollPane.class, target);
            if (scrollPane != null && target.isValid()) {
                dimensiones.width -= (hgap + 1);
            }
            return dimensiones;
        }
    }

    private void agregarFila(Dimension dimensiones, int anchoFila, int altoFila) {
        dimensiones.width = Math.max(dimensiones.width, anchoFila);
        if (dimensiones.height > 0) {
            dimensiones.height += getVgap();
        }
        dimensiones.height += altoFila;
    }
}
