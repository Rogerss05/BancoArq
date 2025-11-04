package com.cajero.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionMySQL {

    private Connection cnn;

    // ¡¡IMPORTANTE!! Ajusta estos valores
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    // Apuntamos a la nueva BD [cite: 2]
    private static final String URL = "jdbc:mysql://localhost:3306/cajero_db"; 
    private static final String USER = "root"; 
    private static final String PASSWORD = "Enchiladaverde5$";

    public Connection open() throws SQLException {
        try {
            Class.forName(DRIVER);
            cnn = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            System.err.println("Error: Driver de MySQL no encontrado.");
            throw new SQLException("Error al cargar el driver de BD.", e);
        } catch (SQLException e) {
            System.err.println("Error al conectar a la BD: " + e.getMessage());
            throw e;
        }
        return cnn;
    }

    public void close() {
        if (cnn != null) {
            try {
                cnn.close();
            } catch (SQLException e) {
                System.err.println("Error al cerrar la BD: " + e.getMessage());
            }
        }
    }

    public Connection getConnection() {
        return cnn;
    }
}