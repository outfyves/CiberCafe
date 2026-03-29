package cibercafe.dao;

import cibercafe.conexion.ConexionBD;
import cibercafe.modelo.Cliente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * ClienteDAO - Clase de acceso a datos para la entidad Cliente.
 * Implementa las operaciones CRUD (Crear, Consultar, Actualizar, Eliminar)
 * usando JDBC sobre MySQL.
 *
 * Proyecto : Sistema de Gestión CiberCafe
 * Evidencia: GA7-220501096-AA2-EV01
 */
public class ClienteDAO {

    // -------------------------------------------------------
    // Sentencias SQL preparadas
    // -------------------------------------------------------
    private static final String SQL_INSERTAR =
        "INSERT INTO clientes (nombre, apellido, cedula, correo, telefono) VALUES (?,?,?,?,?)";

    private static final String SQL_CONSULTAR_TODOS =
        "SELECT id_cliente, nombre, apellido, cedula, correo, telefono FROM clientes ORDER BY apellido";

    private static final String SQL_CONSULTAR_POR_ID =
        "SELECT id_cliente, nombre, apellido, cedula, correo, telefono FROM clientes WHERE id_cliente = ?";

    private static final String SQL_ACTUALIZAR =
        "UPDATE clientes SET nombre=?, apellido=?, cedula=?, correo=?, telefono=? WHERE id_cliente=?";

    private static final String SQL_ELIMINAR =
        "DELETE FROM clientes WHERE id_cliente = ?";

    // -------------------------------------------------------
    // INSERTAR
    // -------------------------------------------------------
    /**
     * Inserta un nuevo cliente en la base de datos.
     *
     * @param cliente objeto Cliente con los datos a insertar
     * @return true si la inserción fue exitosa
     */
    public boolean insertar(Cliente cliente) {
        Connection conexion = null;
        boolean resultado = false;

        try {
            conexion = ConexionBD.obtenerConexion();
            PreparedStatement ps = conexion.prepareStatement(SQL_INSERTAR);

            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getApellido());
            ps.setString(3, cliente.getCedula());
            ps.setString(4, cliente.getCorreo());
            ps.setString(5, cliente.getTelefono());

            int filasAfectadas = ps.executeUpdate();
            resultado = (filasAfectadas > 0);

        } catch (SQLException e) {
            System.err.println("Error al insertar cliente: " + e.getMessage());
        } finally {
            ConexionBD.cerrarConexion(conexion);
        }
        return resultado;
    }

    // -------------------------------------------------------
    // CONSULTAR TODOS
    // -------------------------------------------------------
    /**
     * Obtiene la lista completa de clientes registrados.
     *
     * @return Lista de objetos Cliente
     */
    public List<Cliente> consultarTodos() {
        Connection conexion = null;
        List<Cliente> listaClientes = new ArrayList<>();

        try {
            conexion = ConexionBD.obtenerConexion();
            Statement st = conexion.createStatement();
            ResultSet rs = st.executeQuery(SQL_CONSULTAR_TODOS);

            while (rs.next()) {
                Cliente c = mapearCliente(rs);
                listaClientes.add(c);
            }

        } catch (SQLException e) {
            System.err.println("Error al consultar clientes: " + e.getMessage());
        } finally {
            ConexionBD.cerrarConexion(conexion);
        }
        return listaClientes;
    }

    // -------------------------------------------------------
    // CONSULTAR POR ID
    // -------------------------------------------------------
    /**
     * Busca un cliente específico por su ID.
     *
     * @param idCliente identificador del cliente
     * @return objeto Cliente o null si no existe
     */
    public Cliente consultarPorId(int idCliente) {
        Connection conexion = null;
        Cliente cliente = null;

        try {
            conexion = ConexionBD.obtenerConexion();
            PreparedStatement ps = conexion.prepareStatement(SQL_CONSULTAR_POR_ID);
            ps.setInt(1, idCliente);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                cliente = mapearCliente(rs);
            }

        } catch (SQLException e) {
            System.err.println("Error al consultar cliente por ID: " + e.getMessage());
        } finally {
            ConexionBD.cerrarConexion(conexion);
        }
        return cliente;
    }

    // -------------------------------------------------------
    // ACTUALIZAR
    // -------------------------------------------------------
    /**
     * Actualiza los datos de un cliente existente.
     *
     * @param cliente objeto Cliente con los nuevos datos (debe tener idCliente)
     * @return true si la actualización fue exitosa
     */
    public boolean actualizar(Cliente cliente) {
        Connection conexion = null;
        boolean resultado = false;

        try {
            conexion = ConexionBD.obtenerConexion();
            PreparedStatement ps = conexion.prepareStatement(SQL_ACTUALIZAR);

            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getApellido());
            ps.setString(3, cliente.getCedula());
            ps.setString(4, cliente.getCorreo());
            ps.setString(5, cliente.getTelefono());
            ps.setInt(6,    cliente.getIdCliente());

            int filasAfectadas = ps.executeUpdate();
            resultado = (filasAfectadas > 0);

        } catch (SQLException e) {
            System.err.println("Error al actualizar cliente: " + e.getMessage());
        } finally {
            ConexionBD.cerrarConexion(conexion);
        }
        return resultado;
    }

    // -------------------------------------------------------
    // ELIMINAR
    // -------------------------------------------------------
    /**
     * Elimina un cliente de la base de datos por su ID.
     *
     * @param idCliente identificador del cliente a eliminar
     * @return true si la eliminación fue exitosa
     */
    public boolean eliminar(int idCliente) {
        Connection conexion = null;
        boolean resultado = false;

        try {
            conexion = ConexionBD.obtenerConexion();
            PreparedStatement ps = conexion.prepareStatement(SQL_ELIMINAR);
            ps.setInt(1, idCliente);

            int filasAfectadas = ps.executeUpdate();
            resultado = (filasAfectadas > 0);

        } catch (SQLException e) {
            System.err.println("Error al eliminar cliente: " + e.getMessage());
        } finally {
            ConexionBD.cerrarConexion(conexion);
        }
        return resultado;
    }

    // -------------------------------------------------------
    // Método privado auxiliar - Mapear ResultSet a Cliente
    // -------------------------------------------------------
    private Cliente mapearCliente(ResultSet rs) throws SQLException {
        return new Cliente(
            rs.getInt("id_cliente"),
            rs.getString("nombre"),
            rs.getString("apellido"),
            rs.getString("cedula"),
            rs.getString("correo"),
            rs.getString("telefono")
        );
    }
}
