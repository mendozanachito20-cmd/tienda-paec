package tienda.paec.datos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Conexión JDBC con MySQL de XAMPP.
 * Si tu MySQL tiene contraseña o usas otro puerto, cambia los valores aquí.
 */
public final class Conexion {

    private static final String URL =
            "jdbc:mysql://localhost:3306/tienda_paec"
            + "?useSSL=false"
            + "&allowPublicKeyRetrieval=true"
            + "&serverTimezone=America/Mexico_City"
            + "&characterEncoding=UTF-8";
    private static final String USUARIO = "root";
    private static final String CONTRASENA = "";

    private Conexion() {
    }

    public static Connection obtener() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CONTRASENA);
    }
}
