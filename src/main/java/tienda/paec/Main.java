package tienda.paec;

import tienda.paec.ui.Estilos;
import tienda.paec.vista.VentanaPrincipal;

import javax.swing.*;
import java.awt.Font;

/** Punto de entrada de la aplicación. */
public final class Main {

    private Main() {
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            UIManager.put("OptionPane.messageFont", Estilos.texto(13));
            UIManager.put("OptionPane.buttonFont", Estilos.fuente(Font.BOLD, 12));
            UIManager.put("ToolTip.font", Estilos.texto(12));
        } catch (Exception ignorado) {
            // se usa el look and feel por defecto
        }
        SwingUtilities.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }
}
