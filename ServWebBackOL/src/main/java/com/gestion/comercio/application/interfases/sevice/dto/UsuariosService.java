package com.gestion.comercio.application.interfases.sevice.dto;

import java.sql.SQLException;
import java.util.List;

import com.gestion.comercio.domain.models.Usuarios;

public interface UsuariosService {

	     boolean  crearUsuarios(Usuarios datos) ;
	    List<Usuarios> listarTodosUsuarios() ;
	    boolean actualizarUsuarios(Usuarios datos) ;
	    boolean eliminarUsuarios(String integer) ;
	    Usuarios buscarUsuariosId(Usuarios integer) ;
	    List<Usuarios> buscarCampoUsuarios(Usuarios filtro) ;
	    List<Usuarios> buscarUsuariosNombre(String nombre) ;
}
