package tienda.paec.modelo;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/** Pedido confirmado; se guarda en las tablas pedidos + detalle_pedido. */
public class Pedido {

    private int idPedido;
    private String folio;
    private LocalDateTime fecha;
    private String nombreCliente;
    private String telefono;
    private String metodoPago;
    private double subtotal;
    private double envio;
    private double total;
    private List<ItemCarrito> detalles = new ArrayList<>();

    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public String getFolio() {
        return folio;
    }

    public void setFolio(String folio) {
        this.folio = folio;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    public double getEnvio() {
        return envio;
    }

    public void setEnvio(double envio) {
        this.envio = envio;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public List<ItemCarrito> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<ItemCarrito> detalles) {
        this.detalles = detalles;
    }
}
