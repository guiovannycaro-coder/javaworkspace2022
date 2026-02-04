package com.valoraciones.util;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import com.valoracion.config.properties.Propiedad;

public class ConnectionFactory {

	public static Connection connectToBD() throws SQLException {
		 Connection con= null;
		String connDriver = Propiedad.getCurrentInstance().getBDDRIVER();
	
		String connString = Propiedad.getCurrentInstance().getBDJdbc();
		
		String username = Propiedad.getCurrentInstance().getBDUsuario();
	
		String password = Propiedad.getCurrentInstance().getBDClave();
		
		 try {
			Class.forName(connDriver);
			 con = DriverManager.getConnection(connString, username, password);
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			 System.err.println("Error al conectar" + e.getMessage());
		}
		
		return con;
	}
}
