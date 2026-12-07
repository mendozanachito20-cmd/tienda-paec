package tienda.paec.datos;

import tienda.paec.modelo.ItemCarrito;
import tienda.paec.modelo.Pedido;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Registra una compra completa dentro de una transacción:
 * 1) INSERT en pedidos, 2) INSERT en detalle_pedido, 3) descuenta stock.
 */
public class PedidoDAO {

    public Pedido registrar(String nombreCliente, String telefono, String metodoPago,
                            List<ItemCarrito> items, double envio) throws SQLException {

        double subtotal = 0;
        for (ItemCarrito item : items) {
            subtotal += item.getSubtotal();
        }
        double total = subtotal + envio;
        String folio = "TK-" + LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));

        try (Connection con = Conexion.obtener()) {
            con.setAutoCommit(false);
            try {
                int idPedido;
                String sqlPedido = "INSERT INTO pedidos "
                        + "(folio_ticket, fecha, nombre_cliente, telefono, metodo_pago, total) "
                        + "VALUES (?, NOW(), ?, ?, ?, ?)";
                try (PreparedStatement ps = con.prepareStatement(sqlPedido, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setString(1, folio);
                    ps.setString(2, nombreCliente);
                    ps.setString(3, telefono);
                    ps.setString(4, metodoPago);
                    ps.setDouble(5, total);
                    ps.executeUpdate();
                    try (ResultSet claves = ps.getGeneratedKeys()) {
                        if (!claves.next()) {
                            throw new SQLException("No se pudo obtener el id del pedido.");
                        }
                        idPedido = claves.getInt(1);
                    }
                }

                String sqlDetalle = "INSERT INTO detalle_pedido "
                        + "(id_pedido, id_producto, cantidad, precio_unitario) VALUES (?, ?, ?, ?)";
                String sqlStock = "UPDATE productos SET stock = GREATEST(stock - ?, 0) "
                        + "WHERE id_producto = ?";
                try (PreparedStatement detalle = con.prepareStatement(sqlDetalle);
                     PreparedStatement stock = con.prepareStatement(sqlStock)) {
                    for (ItemCarrito item : items) {
                        detalle.setInt(1, idPedido);
                        detalle.setInt(2, item.getProducto().getIdProducto());
                        detalle.setInt(3, item.getCantidad());
                        detalle.setDouble(4, item.getPrecioUnitario());
                        detalle.addBatch();

                        stock.setInt(1, item.getCantidad());
                        stock.setInt(2, item.getProducto().getIdProducto());
                        stock.addBatch();
                    }
                    detalle.executeBatch();
                    stock.executeBatch();
                }

                con.commit();

                Pedido pedido = new Pedido();
                pedido.setIdPedido(idPedido);
                pedido.setFolio(folio);
                pedido.setFecha(LocalDateTime.now());
                pedido.setNombreCliente(nombreCliente);
                pedido.setTelefono(telefono);
                pedido.setMetodoPago(metodoPago);
                pedido.setSubtotal(subtotal);
                pedido.setEnvio(envio);
                pedido.setTotal(total);
                pedido.setDetalles(new ArrayList<>(items));
                return pedido;
            } catch (SQLException e) {
                con.rollback();
                throw e;
            } finally {
                con.setAutoCommit(true);
            }
        }
    }

    public List<Pedido> listarRecientes(int limite) throws SQLException {
        List<Pedido> pedidos = new ArrayList<>();
        String sql = "SELECT id_pedido, folio_ticket, fecha, nombre_cliente, telefono, metodo_pago, total "
                + "FROM pedidos ORDER BY fecha DESC LIMIT ?";
        try (Connection con = Conexion.obtener();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, limite);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Pedido p = new Pedido();
                    p.setIdPedido(rs.getInt("id_pedido"));
                    p.setFolio(rs.getString("folio_ticket"));
                    p.setFecha(rs.getTimestamp("fecha").toLocalDateTime());
                    p.setNombreCliente(rs.getString("nombre_cliente"));
                    p.setTelefono(rs.getString("telefono"));
                    p.setMetodoPago(rs.getString("metodo_pago"));
                    p.setTotal(rs.getDouble("total"));
                    pedidos.add(p);
                }
            }
        }
        return pedidos;
    }
}
