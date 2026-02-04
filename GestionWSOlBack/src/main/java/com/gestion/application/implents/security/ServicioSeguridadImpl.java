package com.gestion.application.implents.security;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.http.ResponseEntity;

import com.gestion.application.Interfases.ServicioSeguridad;
import com.gestion.domain.models.CambioClave;
import com.gestion.domain.models.Roles;
import com.gestion.domain.models.Usuarios;
import com.gestion.domain.utils.ProcedureUtil;

public class ServicioSeguridadImpl implements ServicioSeguridad {

	@Override
	public Usuarios autenticacion(Usuarios datos) throws Exception {
		Usuarios user = new Usuarios();
		

		
		String[] parameters = { datos.getUsuCorreo(), datos.getUsuContrasena() };
		
		ProcedureUtil.executeSelect("OL_PValidarUsuario", parameters, resultSet -> {
			while (resultSet.next()) {
				user.setUsuNombre(resultSet.getString(1));
				user.setUsuRol(resultSet.getString(2));
			
			}
		});
		return user ;
	}

	@Override
	public ResponseEntity<?> authenticate(Usuarios datos) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Roles> getRoles(String username) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String extendToken(String oldToken) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String generateToken(String username, List<Roles> rol, List<String> datosRecursos) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean logOut(String token) {
		// TODO Auto-generated method stub
		return false;
	}

	

}
