package com.gestion.application.Interfases;

import java.sql.SQLException;
import java.util.List;

import com.gestion.domain.models.Roles;

public interface RolesInterfases {
	public List<Roles> listadoDeRoles() throws SQLException;

	public String ingresarNuevoRol(String nombre) throws SQLException;

	public String editarRol(String idrol, String estado, String nombre) throws SQLException;

	public String asociarRol(String idUsuario, String idRol) throws SQLException;

	public Roles buscarRolXNombre(String nombreRol) throws SQLException ;

	public String desasociarRol(String user, String rol) throws SQLException;

	public List<Roles> obtenerRolUsuario(String user) throws SQLException;
	
	public Roles buscarRolXID(String nombreid) throws SQLException;
	
	public String eliminarRol(String idrol) throws SQLException;

	
}
