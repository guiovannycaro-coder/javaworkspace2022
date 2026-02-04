package com.webstore.util;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import com.webstore.properties.Propiedad;

public class ConnectionFactory {
	public static Connection connectToBD() throws SQLException {
		String connDriver = Propiedad.getCurrentInstance().getBDDRIVER();
		
		String connString = Propiedad.getCurrentInstance().getBDJdbc();
		
		String username = Propiedad.getCurrentInstance().getBDUsuario();
	
		String password = Propiedad.getCurrentInstance().getBDClave();
		 try {
			Class.forName(connDriver);
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return DriverManager.getConnection(connString, username, password);
	}
}
