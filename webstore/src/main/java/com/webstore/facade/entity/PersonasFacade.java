package com.webstore.facade.entity;

import java.sql.ResultSet;
import java.sql.SQLException;

import com.webstore.models.Personas;

import com.webstore.util.executeQueryBD;

public class PersonasFacade {

	executeQueryBD query = new executeQueryBD();
	ResultSet resulSelect;
	Personas per = null;

	public Personas findPersonaBylogIdUsuario(Long idusuario) {
		String sql = "select * " 
				+ " from persona" + ""
				+ " where idpersona = '" + idusuario + "'";
		try {
			resulSelect = query.executeSelectBd(sql);

			while (resulSelect.next()) {
				per = new Personas();
				per.setIdpersona(resulSelect.getInt("idpersona"));
				per.setNombres(resulSelect.getString("nombres"));
				per.setApellidos(resulSelect.getString("apellidos"));
				per.setTipodocumento(resulSelect.getString("tipodocumento"));
				per.setNumdocumento(resulSelect.getString("numdocumento"));
				per.setNumtelefono(resulSelect.getString("num_telefono"));
				per.setEmail(resulSelect.getString("email"));
				per.setDireccion(resulSelect.getString("direccion"));
				per.setNumtelefono2(resulSelect.getString("num_telefono2"));
				per.setIdciudad(resulSelect.getInt("idciudad"));
				per.setImagen(resulSelect.getString("imagen"));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return per;

	}

}
