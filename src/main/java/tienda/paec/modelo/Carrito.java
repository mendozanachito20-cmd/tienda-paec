package tienda.paec.modelo;

import java.util.ArrayList;
import java.util.List;

/** Carrito de compras compartido por todas las pantallas (singleton en memoria). */
public final class Carrito {

    public static final double COSTO_ENVIO = 50.0;

    private static final Carrito INSTANCIA = new Carrito();
    private final List<ItemCarrito> items = new ArrayList<>();

    private Carrito() {
    }

    public static Carrito get() {
        return INSTANCIA;
    }

    public synchronized void agregar(Producto producto, int cantidad) {
        for (ItemCarrito item : items) {
            if (item.getProducto().getIdProducto() == producto.getIdProducto()) {
                int maxima = Math.max(producto.getStock(), item.getCantidad());
                item.setCantidad(Math.min(item.getCantidad() + cantidad, maxima));
                return;
            }
        }
        int limite = Math.max(producto.getStock(), 1);
        items.add(new ItemCarrito(producto, Math.min(Math.max(cantidad, 1), limite)));
    }

    public synchronized void cambiarCantidad(int idProducto, int cantidad) {
        for (ItemCarrito item : items) {
            if (item.getProducto().getIdProducto() == idProducto) {
                int maxima = Math.max(item.getProducto().getStock(), 1);
                item.setCantidad(Math.max(1, Math.min(cantidad, maxima)));
                return;
            }
        }
    }

    public synchronized void quitar(int idProducto) {
        items.removeIf(item -> item.getProducto().getIdProducto() == idProducto);
    }

    public synchronized void vaciar() {
        items.clear();
    }

    public synchronized List<ItemCarrito> getItems() {
        return new ArrayList<>(items);
    }

    public synchronized boolean vacio() {
        return items.isEmpty();
    }

    public synchronized int contar() {
        int total = 0;
        for (ItemCarrito item : items) {
            total += item.getCantidad();
        }
        return total;
    }

    public synchronized double subtotal() {
        double total = 0;
        for (ItemCarrito item : items) {
            total += item.getSubtotal();
        }
        return total;
    }

    public synchronized double envio() {
        return items.isEmpty() ? 0 : COSTO_ENVIO;
    }

    public synchronized double total() {
        return subtotal() + envio();
    }
}
