package cibercafe.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * ConexionBD - Gestiona la conexión a la base de datos MySQL mediante JDBC.
 *
 * Proyecto : Sistema de Gestión CiberCafe
 * Evidencia: GA7-220501096-AA2-EV01
 */
public class ConexionBD {

    // -------------------------------------------------------
    // Parámetros de conexión
    // -------------------------------------------------------
    private static final String URL      = "jdbc:mysql://localhost:3306/cibercafe_db";
    private static final String USUARIO  = "root";
    private static final String CLAVE    = "";          // Cambiar según configuración XAMPP
    private static final String DRIVER   = "com.mysql.cj.jdbc.Driver";

    // -------------------------------------------------------
    // Constructor privado - clase utilitaria (no instanciable)
    // -------------------------------------------------------
    private ConexionBD() {}

    /**
     * Obtiene una conexión activa con la base de datos.
     *
     * @return objeto Connection listo para usarse
     * @throws SQLException si la conexión falla
     */
    public static Connection obtenerConexion() throws SQLException {
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver MySQL no encontrado: " + e.getMessage());
        }
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }

    /**
     * Cierra una conexión de forma segura (sin lanzar excepción).
     *
     * @param conexion conexión a cerrar (puede ser null)
     */
    public static void cerrarConexion(Connection conexion) {
        if (conexion != null) {
            try {
                conexion.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar conexión: " + e.getMessage());
            }
        }
    }
}
