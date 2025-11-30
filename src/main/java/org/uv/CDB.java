package org.uv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class CDB {

    private static final String URL = "jdbc:postgresql://localhost:5432/empleados";
    private static final String USER = "postgres";
    private static final String PASSWORD = "admin";

    private static Connection conexion = null;

    private CDB() {
    }

    public static Connection getConexion() {
        try {
            if (conexion == null || conexion.isClosed()) {
                Class.forName("org.postgresql.Driver");
                conexion = DriverManager.getConnection(URL, USER, PASSWORD);
            }
        } catch (SQLException | ClassNotFoundException e) {
            System.out.println("Error al conectar a la base de datos: " + e.getMessage());
        }
        return conexion;
    }

    public static void cerrarConexion() {
        try {
            if (conexion != null && !conexion.isClosed()) {
                conexion.close();
            }
        } catch (SQLException e) {
            System.out.println("Error al cerrar la conexión: " + e.getMessage());
        }
    }

}
