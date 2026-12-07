package tienda.paec.datos;

import tienda.paec.modelo.Contacto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/** Acceso a la tabla contactos (personas registradas). */
public class ContactoDAO {

    public void registrar(String nombre, String correo, String telefono, String mensaje) throws SQLException {
        String sql = "INSERT INTO contactos (nombre, correo, telefono, mensaje) VALUES (?, ?, ?, ?)";
        try (Connection con = Conexion.obtener();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setString(2, correo);
            ps.setString(3, telefono);
            ps.setString(4, mensaje);
            ps.executeUpdate();
        }
    }

    public List<Contacto> listar() throws SQLException {
        List<Contacto> lista = new ArrayList<>();
        String sql = "SELECT id_contacto, nombre, correo, telefono, mensaje, fecha "
                + "FROM contactos ORDER BY fecha DESC LIMIT 100";
        try (Connection con = Conexion.obtener();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Contacto c = new Contacto();
                c.setIdContacto(rs.getInt("id_contacto"));
                c.setNombre(rs.getString("nombre"));
                c.setCorreo(rs.getString("correo"));
                c.setTelefono(rs.getString("telefono"));
                c.setMensaje(rs.getString("mensaje"));
                c.setFecha(rs.getTimestamp("fecha").toLocalDateTime());
                lista.add(c);
            }
        }
        return lista;
    }
}
