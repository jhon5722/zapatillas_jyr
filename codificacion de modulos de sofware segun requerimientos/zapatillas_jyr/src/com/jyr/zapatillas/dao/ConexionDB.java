package com.jyr.zapatillas.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase de utilidad para gestionar la conexión a la base de datos MySQL usando JDBC.
 * Cumple con el estándar de nombramiento de clases.
 */
public class ConexionDB {

    // Constantes para la conexión (se asume un entorno local de desarrollo)
    private static final String URL = "jdbc:mysql://localhost:3306/zapatillas_jyr_db";
    private static final String USUARIO = "root"; // Usuario por defecto de MySQL
    private static final String CLAVE = "password"; // Clave por defecto (debe ser cambiada en producción)

    /**
     * Establece y retorna una conexión a la base de datos.
     * @return Objeto Connection si la conexión es exitosa, null en caso contrario.
     */
    // Nombramiento de método: camelCase
    public static Connection conectar() {
        Connection conexion = null;
        try {
            // Cargar el driver de MySQL (opcional en versiones recientes de JDBC)
            // Class.forName("com.mysql.cj.jdbc.Driver");

            // Establecer la conexión
            conexion = DriverManager.getConnection(URL, USUARIO, CLAVE);
            // System.out.println("Conexión exitosa a la base de datos.");
        } catch (SQLException e) {
            System.err.println("Error al conectar a la base de datos:");
            System.err.println("SQL State: " + e.getSQLState());
            System.err.println("Message: " + e.getMessage());
            // En un entorno real, se debería lanzar una excepción personalizada.
        }
        return conexion;
    }

    /**
     * Cierra la conexión a la base de datos.
     * @param conexion La conexión a cerrar.
     */
    // Nombramiento de método: camelCase
    public static void cerrarConexion(Connection conexion) {
        if (conexion != null) {
            try {
                conexion.close();
                // System.out.println("Conexión cerrada.");
            } catch (SQLException e) {
                System.err.println("Error al cerrar la conexión: " + e.getMessage());
            }
        }
    }
}
