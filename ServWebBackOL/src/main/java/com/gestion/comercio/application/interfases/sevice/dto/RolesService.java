package com.gestion.comercio.application.interfases.sevice.dto;

import java.sql.SQLException;
import java.util.List;

import com.gestion.comercio.domain.models.Roles;

public interface RolesService {
	
	    boolean  crearRoles(Roles datos) throws SQLException;
	    List<Roles> listarTodosRoles() throws SQLException;
	    boolean actualizarRoles(Roles datos) throws SQLException;
	    boolean eliminarRoles(String integer) throws SQLException;
	    Roles buscarRolesId(Roles integer)  throws SQLException;
	    List<Roles> buscarCampoRoles(Roles filtro) throws SQLException;
	    List<Roles> buscarUsuariosNombre(String nombre) throws SQLException;

}
