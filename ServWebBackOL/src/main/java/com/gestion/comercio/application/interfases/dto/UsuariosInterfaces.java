package com.gestion.comercio.application.interfases.dto;

import java.util.List;

import com.gestion.comercio.domain.models.Usuarios;

public interface UsuariosInterfaces {
	
	List<Usuarios> devolverTodas() throws Exception;

	Usuarios buscarUsuariosById(Usuarios iddato) throws Exception;

	Usuarios buscarUsuarios(Usuarios datos) throws Exception;

	void agregarUsuarios(Usuarios datos) throws Exception;

	void actualizarUsuarios(Usuarios datos) throws Exception;

	void eliminarUsuarios(Integer iddato) throws Exception;

	List<Usuarios> buscarUsuariosNombre(String datos) throws Exception;

	List<Usuarios> buscarPorCampos(Usuarios filtro) throws Exception;

}
