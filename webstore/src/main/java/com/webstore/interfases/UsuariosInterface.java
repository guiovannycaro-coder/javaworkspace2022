package com.webstore.interfases;

import java.util.List;


import com.webstore.models.Usuarios;

public interface UsuariosInterface {
	
	List<Usuarios> devolverListaUsuarios() throws Exception;

	List<Usuarios> devolverUsuariosById(int id)  throws Exception;

	UsuariosInterface buscarUsuariosPorDato(Usuarios datos)  throws Exception;
	 
	String agregarUsuarios(Usuarios clientes)  throws Exception;

	String actualizarUsuarios(Usuarios clientes)  throws Exception;

	String eliminarUsuarios(int id)  throws Exception;
	
	public Usuarios validarUsuario(String usuario,String  contrasena);
	
	public Usuarios  findBylogId(Long idusuario);
	
	public int  getPerfil(String usuario);
	
	public String getNombres(String usuario);
	
}
