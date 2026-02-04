package com.webstore.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class executeQueryBD {
	public ResultSet executeSelectBd(String sql) throws SQLException {
		try (Connection connection = ConnectionFactory.connectToBD()) {
			Statement st = connection.createStatement();
			ResultSet rs = st.executeQuery(sql);
			return rs;
		} catch (SQLException ex) {
			System.err.println("SQLException:\n " + ex + " Errror al consultar el valor");
			return null;
		}

	}

	public boolean executeUpdateBd(String sql) throws SQLException {
		boolean resultado;
		try (Connection connection = ConnectionFactory.connectToBD()) {
			PreparedStatement st = connection.prepareStatement(sql);
			st.executeUpdate();
			resultado = true;
		} catch (SQLException ex) {
			System.err.println("SQLException:\n " + ex + " Errror al actualizar el valor");
			resultado = false;
		}
		return resultado;
	}

	public long executeCountQuery(String sql, String valbusq) throws SQLException {
		long resultado = 0;

		String processedVal = valbusq.replaceAll(" ", "&"); // Si es necesario
		try (Connection connection = ConnectionFactory.connectToBD();
				PreparedStatement ps = connection.prepareStatement(sql)) {

			ps.setString(1, processedVal);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					resultado = rs.getLong(1); // Obtenemos el valor del COUNT
				}
			}
		} catch (SQLException ex) {
			System.err.println("SQLException:\n " + ex + " Error al consultar el valor");
		}
		return resultado;
	}
}
