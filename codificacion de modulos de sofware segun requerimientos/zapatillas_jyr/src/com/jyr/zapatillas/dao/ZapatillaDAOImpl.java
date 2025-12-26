package com.jyr.zapatillas.dao;

import com.jyr.zapatillas.modelo.Zapatilla;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementación de ZapatillaDAO utilizando JDBC puro.
 * Contiene las funcionalidades de Inserción, Consulta, Actualización y Eliminación (CRUD).
 */
public class ZapatillaDAOImpl implements ZapatillaDAO {

    // Sentencias SQL (se usan nombres de columna en minúsculas según el script SQL)
    private static final String INSERT_SQL = "INSERT INTO ZAPATILLA (nombre, marca, talla, precio, stock, descripcion) VALUES (?, ?, ?, ?, ?, ?)";
    private static final String SELECT_BY_ID_SQL = "SELECT * FROM ZAPATILLA WHERE id_zapatilla = ?";
    private static final String SELECT_ALL_SQL = "SELECT * FROM ZAPATILLA";
    private static final String UPDATE_SQL = "UPDATE ZAPATILLA SET nombre = ?, marca = ?, talla = ?, precio = ?, stock = ?, descripcion = ? WHERE id_zapatilla = ?";
    private static final String DELETE_SQL = "DELETE FROM ZAPATILLA WHERE id_zapatilla = ?";

    /**
     * Mapea un ResultSet a un objeto Zapatilla.
     */
    private Zapatilla mapearZapatilla(ResultSet rs) throws SQLException {
        Zapatilla zapatilla = new Zapatilla();
        zapatilla.setIdZapatilla(rs.getInt("id_zapatilla"));
        zapatilla.setNombre(rs.getString("nombre"));
        zapatilla.setMarca(rs.getString("marca"));
        zapatilla.setTalla(rs.getDouble("talla"));
        zapatilla.setPrecio(rs.getDouble("precio"));
        zapatilla.setStock(rs.getInt("stock"));
        zapatilla.setDescripcion(rs.getString("descripcion"));
        return zapatilla;
    }

    // Nombramiento de método: camelCase
    @Override
    public boolean insertar(Zapatilla zapatilla) {
        Connection conn = null;
        PreparedStatement ps = null;
        boolean resultado = false;

        try {
            conn = ConexionDB.conectar();
            ps = conn.prepareStatement(INSERT_SQL);

            // Asignación de parámetros
            ps.setString(1, zapatilla.getNombre());
            ps.setString(2, zapatilla.getMarca());
            ps.setDouble(3, zapatilla.getTalla());
            ps.setDouble(4, zapatilla.getPrecio());
            ps.setInt(5, zapatilla.getStock());
            ps.setString(6, zapatilla.getDescripcion());

            // Ejecución
            if (ps.executeUpdate() > 0) {
                resultado = true;
            }
        } catch (SQLException e) {
            System.err.println("Error al insertar zapatilla: " + e.getMessage());
        } finally {
            // Cierre de recursos
            try {
                if (ps != null) ps.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar PreparedStatement: " + e.getMessage());
            }
            ConexionDB.cerrarConexion(conn);
        }
        return resultado;
    }

    // Nombramiento de método: camelCase
    @Override
    public Zapatilla obtenerPorId(int id) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        Zapatilla zapatilla = null;

        try {
            conn = ConexionDB.conectar();
            ps = conn.prepareStatement(SELECT_BY_ID_SQL);
            ps.setInt(1, id);
            rs = ps.executeQuery();

            if (rs.next()) {
                zapatilla = mapearZapatilla(rs);
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener zapatilla por ID: " + e.getMessage());
        } finally {
            // Cierre de recursos
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar recursos: " + e.getMessage());
            }
            ConexionDB.cerrarConexion(conn);
        }
        return zapatilla;
    }

    // Nombramiento de método: camelCase
    @Override
    public List<Zapatilla> obtenerTodos() {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        List<Zapatilla> listaZapatillas = new ArrayList<>();

        try {
            conn = ConexionDB.conectar();
            ps = conn.prepareStatement(SELECT_ALL_SQL);
            rs = ps.executeQuery();

            while (rs.next()) {
                listaZapatillas.add(mapearZapatilla(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener todas las zapatillas: " + e.getMessage());
        } finally {
            // Cierre de recursos
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar recursos: " + e.getMessage());
            }
            ConexionDB.cerrarConexion(conn);
        }
        return listaZapatillas;
    }

    // Nombramiento de método: camelCase
    @Override
    public boolean actualizar(Zapatilla zapatilla) {
        Connection conn = null;
        PreparedStatement ps = null;
        boolean resultado = false;

        try {
            conn = ConexionDB.conectar();
            ps = conn.prepareStatement(UPDATE_SQL);

            // Asignación de parámetros
            ps.setString(1, zapatilla.getNombre());
            ps.setString(2, zapatilla.getMarca());
            ps.setDouble(3, zapatilla.getTalla());
            ps.setDouble(4, zapatilla.getPrecio());
            ps.setInt(5, zapatilla.getStock());
            ps.setString(6, zapatilla.getDescripcion());
            ps.setInt(7, zapatilla.getIdZapatilla()); // ID para la cláusula WHERE

            // Ejecución
            if (ps.executeUpdate() > 0) {
                resultado = true;
            }
        } catch (SQLException e) {
            System.err.println("Error al actualizar zapatilla: " + e.getMessage());
        } finally {
            // Cierre de recursos
            try {
                if (ps != null) ps.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar PreparedStatement: " + e.getMessage());
            }
            ConexionDB.cerrarConexion(conn);
        }
        return resultado;
    }

    // Nombramiento de método: camelCase
    @Override
    public boolean eliminar(int id) {
        Connection conn = null;
        PreparedStatement ps = null;
        boolean resultado = false;

        try {
            conn = ConexionDB.conectar();
            ps = conn.prepareStatement(DELETE_SQL);
            ps.setInt(1, id);

            // Ejecución
            if (ps.executeUpdate() > 0) {
                resultado = true;
            }
        } catch (SQLException e) {
            System.err.println("Error al eliminar zapatilla: " + e.getMessage());
        } finally {
            // Cierre de recursos
            try {
                if (ps != null) ps.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar PreparedStatement: " + e.getMessage());
            }
            ConexionDB.cerrarConexion(conn);
        }
        return resultado;
    }
}
