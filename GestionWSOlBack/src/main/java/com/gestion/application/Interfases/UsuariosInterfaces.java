package com.gestion.application.Interfases;

import java.sql.SQLException;
import java.util.List;

import com.gestion.domain.models.Usuarios;

public interface UsuariosInterfaces {
	
	List<Usuarios> devolverTodas() throws Exception;

	public Usuarios buscarUsuariosById(
			String dato) throws Exception ;



	public String agregarUsuarios(Usuarios datos) throws Exception;

	public String actualizarUsuarios(Usuarios datos) throws Exception;

	public String eliminarUsuarios(Integer iddato) throws Exception;

	public List<Usuarios> buscarUsuariosNombre(Usuarios datos) throws Exception;

	public Usuarios buscarUsuarioPorUsuario(String idusuario) throws SQLException;


}
