package com.gestion.comercio.domain.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import com.gestion.comercio.infrastructure.config.properties.Propiedad;

public class ConnectionFactory {

	private ConnectionFactory() {
	}

	public static Connection connectToBD() throws SQLException {
		String connString = Propiedad.getInstance().getBDJdbc();
		String username = Propiedad.getInstance().getBDUsuario();
		String password = Propiedad.getInstance().getBDClave();
		System.out.println(connString + " - " + username + "/" + password);
		return DriverManager.getConnection(connString, username, password);
	}

	

}
