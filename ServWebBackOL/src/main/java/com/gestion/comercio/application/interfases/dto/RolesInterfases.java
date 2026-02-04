package com.gestion.comercio.application.interfases.dto;

import java.util.List;

import com.gestion.comercio.domain.models.Roles;

public interface RolesInterfases {
	List<Roles> devolverTodas() throws Exception;

	Roles buscarRolesById(Roles iddato) throws Exception;

	Roles buscarRoles(Roles datos) throws Exception;

	void agregarRoles(Roles datos) throws Exception;

	void actualizarRoles(Roles datos) throws Exception;

	void eliminarRoles(Integer iddato) throws Exception;

	List<Roles> buscarRolesNombre(String datos) throws Exception;

	List<Roles> buscarPorCampos(Roles filtro) throws Exception;
}
