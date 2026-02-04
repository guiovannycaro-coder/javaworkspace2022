package com.gestion.comercio.application.interfases.dto;

import java.util.ArrayList;
import java.util.List;

import com.gestion.comercio.domain.utils.ProcedureUtil;
import com.gestion.comercio.application.interfases.dto.UsuariosInterfaces;
import com.gestion.comercio.domain.models.Usuarios;

public class UsuariosInterfaceImpl implements UsuariosInterfaces{

	@Override
	public List<Usuarios> devolverTodas() throws Exception {
	    List<Usuarios> usuarios = new ArrayList<>();
	    String[] parameters = {};

	    ProcedureUtil.executeSelect("CN_PListadoDeUsuario", parameters, resultSet -> {
	        while (resultSet.next()) {
	            Usuarios datosUsuario = new Usuarios();
	           
	            datosUsuario.setUsuId(resultSet.getInt(1)); // Cambiado de String a Integer
	            datosUsuario.setUsuNombre(resultSet.getString(2));
	            datosUsuario.setUsuUsuario(resultSet.getString(3));
	            datosUsuario.setUsuEstado(resultSet.getString(4));
	            datosUsuario.setUsuContrasena(resultSet.getString(5));
	            datosUsuario.setUsuCorreo(resultSet.getString(6));
	            datosUsuario.setUsuRol(resultSet.getString(7));
	            datosUsuario.setUsuFecha(resultSet.getDate(8));
	            usuarios.add(datosUsuario);
	        }
	    });

	    return usuarios;
	}

	@Override
	public Usuarios buscarUsuariosById(
			com.gestion.comercio.domain.models.Usuarios iddato) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Usuarios buscarUsuarios(Usuarios datos)
			throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void agregarUsuarios(Usuarios datos) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void actualizarUsuarios(Usuarios datos) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void eliminarUsuarios(Integer iddato) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<Usuarios> buscarUsuariosNombre(String datos) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Usuarios> buscarPorCampos(
			com.gestion.comercio.domain.models.Usuarios filtro) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	

}
