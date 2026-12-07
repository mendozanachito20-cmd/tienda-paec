package tienda.paec.datos;

import tienda.paec.modelo.Producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/** Acceso a la tabla productos. */
public class ProductoDAO {

    public List<Producto> listar(String categoria) throws SQLException {
        boolean filtrar = categoria != null
                && !categoria.isBlank()
                && !categoria.equalsIgnoreCase("Todas");
        String sql = "SELECT id_producto, nombre, descripcion, precio, stock, categoria, imagen_url "
                + "FROM productos"
                + (filtrar ? " WHERE categoria = ?" : "")
                + " ORDER BY categoria, nombre";

        List<Producto> lista = new ArrayList<>();
        try (Connection con = Conexion.obtener();
             PreparedStatement ps = con.prepareStatement(sql)) {
            if (filtrar) {
                ps.setString(1, categoria);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapear(rs));
                }
            }
        }
        return lista;
    }

    public void insertar(Producto producto) throws SQLException {
        String sql = "INSERT INTO productos (nombre, descripcion, precio, stock, categoria, imagen_url) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = Conexion.obtener();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, producto.getNombre());
            ps.setString(2, producto.getDescripcion());
            ps.setDouble(3, producto.getPrecio());
            ps.setInt(4, producto.getStock());
            ps.setString(5, producto.getCategoria());
            ps.setString(6, producto.getImagenUrl());
            ps.executeUpdate();
        }
    }

    public void actualizarStock(int idProducto, int nuevoStock) throws SQLException {
        try (Connection con = Conexion.obtener();
             PreparedStatement ps = con.prepareStatement(
                     "UPDATE productos SET stock = ? WHERE id_producto = ?")) {
            ps.setInt(1, Math.max(nuevoStock, 0));
            ps.setInt(2, idProducto);
            ps.executeUpdate();
        }
    }

    public List<String> categorias() throws SQLException {
        List<String> categorias = new ArrayList<>();
        try (Connection con = Conexion.obtener();
             PreparedStatement ps = con.prepareStatement(
                     "SELECT DISTINCT categoria FROM productos ORDER BY categoria");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                categorias.add(rs.getString("categoria"));
            }
        }
        return categorias;
    }

    private Producto mapear(ResultSet rs) throws SQLException {
        return new Producto(
                rs.getInt("id_producto"),
                rs.getString("nombre"),
                rs.getString("descripcion"),
                rs.getDouble("precio"),
                rs.getInt("stock"),
                rs.getString("categoria"),
                rs.getString("imagen_url"));
    }
}
