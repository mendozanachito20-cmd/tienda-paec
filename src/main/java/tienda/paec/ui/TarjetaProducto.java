package tienda.paec.ui;

import tienda.paec.modelo.Producto;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.function.Consumer;

/** Tarjeta de producto del catálogo (equivalente al recuadro del boceto). */
public class TarjetaProducto extends JPanel {

    public TarjetaProducto(Producto producto, Consumer<Producto> alAgregar) {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(Estilos.BLANCO);
        setBorder(new CompoundBorder(new Estilos.BordeRedondeado(Estilos.LINEA, 16),
                new EmptyBorder(12, 12, 12, 12)));
        Dimension tamano = new Dimension(196, 316);
        setPreferredSize(tamano);
        setMinimumSize(tamano);
        setMaximumSize(tamano);

        ImagenProducto imagen = new ImagenProducto(producto.getImagenUrl(), producto.getNombre(), 172, 118);
        imagen.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(imagen);
        add(Box.createVerticalStrut(10));

        JLabel nombre = new JLabel("<html><div style='width:160px;text-align:center'>"
                + escapar(producto.getNombre()) + "</div></html>");
        nombre.setFont(Estilos.fuente(Font.BOLD, 13));
        nombre.setForeground(Estilos.TINTA);
        nombre.setAlignmentX(Component.CENTER_ALIGNMENT);
        nombre.setHorizontalAlignment(SwingConstants.CENTER);
        add(nombre);
        add(Box.createVerticalStrut(6));

        JLabel precio = new JLabel(Estilos.moneda(producto.getPrecio()));
        precio.setFont(Estilos.titulo(20));
        precio.setForeground(Estilos.TINTA);
        precio.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(precio);
        add(Box.createVerticalStrut(2));

        JLabel stock = new JLabel("Stock: " + producto.getStock());
        stock.setFont(Estilos.texto(11));
        stock.setForeground(Estilos.TINTA_SUAVE);
        stock.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(stock);
        add(Box.createVerticalGlue());

        JButton agregar = Estilos.primario("Agregar");
        agregar.setFont(Estilos.fuente(Font.BOLD, 12));
        agregar.setAlignmentX(Component.CENTER_ALIGNMENT);
        agregar.setMaximumSize(new Dimension(172, 34));
        if (producto.getStock() <= 0) {
            agregar.setText("Agotado");
            agregar.setEnabled(false);
            agregar.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
        } else {
            agregar.addActionListener(e -> alAgregar.accept(producto));
        }
        add(agregar);
    }

    private static String escapar(String texto) {
        if (texto == null) {
            return "";
        }
        return texto.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
}
