package ar.com.universitas.dao;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 * Clase de utilidad para obtener la conexión JDBC.
 */
public class Conexion {
    private static final String URL  = "jdbc:mysql://localhost:3306/universitasJDBC?serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "123456";

    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
