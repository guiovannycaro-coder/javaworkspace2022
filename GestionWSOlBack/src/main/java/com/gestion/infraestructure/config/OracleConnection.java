package com.gestion.infraestructure.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class OracleConnection {

    public static void main(String[] args) {
        // Datos de conexión
        String jdbcUrl = "jdbc:oracle:thin:@localhost:1521/XEPDB1"; // Cambia XEPDB1 por tu Service Name
        String username = "OLD_CN";  // Usuario de la base de datos
        String password = "Admin123";  // Contraseña de la base de datos

        // Establecer la conexión
        try {
            Connection connection = DriverManager.getConnection(jdbcUrl, username, password);
            System.out.println("Conexión exitosa a la base de datos Oracle!");

            // Aquí puedes agregar el código para realizar consultas

            connection.close();
        } catch (SQLException e) {
            System.out.println("Error al conectar a la base de datos: " + e.getMessage());
        }
    }
}