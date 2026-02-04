package com.valoracion.interfases;

import java.util.List;

import com.valoraciones.Models.Usuarios;

public interface UsuariosInterface {

	List<Usuarios> devolverListaUsuarios() throws Exception;

	List<Usuarios> devolverUsuariosById(int id)  throws Exception;

	UsuariosInterface buscarUsuariosPorDato(Usuarios datos)  throws Exception;
	 
	String agregarUsuarios(Usuarios clientes)  throws Exception;

	String actualizarUsuarios(Usuarios clientes)  throws Exception;

	String eliminarUsuarios(int id)  throws Exception;
}
