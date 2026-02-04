package com.valoraciones.seguridad;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;



import com.valoraciones.util.executeQueryBD;

public class SeguridadService {

	executeQueryBD query = new executeQueryBD();
	ResultSet resulSelect;
	
	public int  validarUsuario(String usuario,String  contrasena) {
		int perfil = -1;

		String sql = "select perfil from usuarios where usuario = '" + usuario + "' and password ='"+contrasena+"'";
		try {
			resulSelect = query.executeSelectBd(sql);
			while (resulSelect.next()) {
			
				perfil = resulSelect.getInt("perfil");
				
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
		return perfil;
	}
	
	public int  getPerfil(String usuario) {
		int perfil = -1;

		String sql = "select perfil from usuarios where usuario = '" + usuario + "'";
		try {
			resulSelect = query.executeSelectBd(sql);
			while (resulSelect.next()) {
			
				perfil = resulSelect.getInt("perfil");
				
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
		return perfil;
	}
	
	public String getNombres(String usuario) {
		String nombres = "";

		String sql = "select nombres from usuarios where usuario = '" + usuario + "'";
		try {
			resulSelect = query.executeSelectBd(sql);
			while (resulSelect.next()) {
			
				nombres = resulSelect.getString("nombres");
				
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
		return nombres;
	}
}
