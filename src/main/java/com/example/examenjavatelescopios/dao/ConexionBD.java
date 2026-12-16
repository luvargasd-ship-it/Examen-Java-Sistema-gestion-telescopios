package com.example.examenjavatelescopios.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL = "jdbc:mysql://localhost:3306/gestion_telescopios";
    private static final String USER = "root";
    private static final String PASS = "";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public static void cerrarConexion(Connection con) {
        if (con != null) {
            try {
                if (!con.isClosed()) {
                    con.close();
            }
        } catch (SQLException e) {
                System.out.println("Error al cerrar conexión: " + e.getMessage());
            }
        }
    }


public static void main (String[] args) {
    try (Connection con = getConnection()) {
        System.out.println("!Conexion exitosa a gestion_telescopios!");
    } catch (SQLException e) {
        System.out.println("Error de conexión: " + e.getMessage());
    }
}}
