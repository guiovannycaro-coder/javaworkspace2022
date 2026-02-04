package com.gestion.application.implents;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.gestion.domain.utils.ProcedureUtil;
import com.gestion.application.Interfases.UsuariosInterfaces;
import com.gestion.domain.models.Roles;
import com.gestion.domain.models.Usuarios;

public class UsuariosInterfaceImpl implements UsuariosInterfaces{

	@Override
	public List<Usuarios> devolverTodas() throws Exception {
	    List<Usuarios> usuarios = new ArrayList<>();
	    String[] parameters = {};

	    ProcedureUtil.executeSelect("OL_PListadoDeUsuario", parameters, resultSet -> {
	        while (resultSet.next()) {
	            Usuarios datosUsuario = new Usuarios();
	           
	            datosUsuario.setUsuId(resultSet.getInt(1)); // Cambiado de String a Integer
	            datosUsuario.setUsuNombre(resultSet.getString(2));
	            datosUsuario.setUsuEstado(resultSet.getString(3));
	            datosUsuario.setUsuContrasena(resultSet.getString(4));
	            datosUsuario.setUsuCorreo(resultSet.getString(5));
	            datosUsuario.setUsuFecha(resultSet.getDate(6));
	            datosUsuario.setUsuRol(resultSet.getString(7));
	            usuarios.add(datosUsuario);
	        }
	    });

	    return usuarios;
	}
	
	@Override
	public Usuarios buscarUsuarioPorUsuario(String idusuario) throws SQLException {
		Usuarios datosUsuarios = new Usuarios();
		
		String[] parameters = { idusuario };
		ProcedureUtil.executeSelect("OP_PBuscarUsuarioPorUsuario", parameters, resultSet -> {
			while (resultSet.next()) {
				datosUsuarios.setUsuId(resultSet.getInt(1));
				datosUsuarios.setUsuNombre(resultSet.getString(2));
				datosUsuarios.setUsuEstado(resultSet.getString(3));
				datosUsuarios.setUsuRol(resultSet.getString(4));
				datosUsuarios.setUsuUsuario(resultSet.getString(5));
			}
		});
		return datosUsuarios;
	}

	@Override
	public String agregarUsuarios(Usuarios datos) throws Exception {
	
		String[] parameters = { datos.getUsuNombre(),datos.getUsuEstado(),datos.getUsuContrasena(),datos.getUsuCorreo() };
		ProcedureUtil.executeUpdate("OL_PInsertarUsuario", parameters);
		return "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue ingresado De Manera Correcta\"}";
		
	}

	@Override
	public String actualizarUsuarios(Usuarios datos) throws Exception {
		String[] parameters = {""+datos.getUsuId(), datos.getUsuNombre(),datos.getUsuEstado(),datos.getUsuContrasena(),datos.getUsuCorreo() };
		ProcedureUtil.executeUpdate("OL_PEditarUsuario", parameters);
		return "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue editado De Manera Correcta\"}";
		
		
	}

	@Override
	public String eliminarUsuarios(Integer iddato) throws Exception {
		String[] parameters = {""+iddato };
		ProcedureUtil.executeUpdate("OL_PEliminarUsuario", parameters);
		return "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue eliminado De Manera Correcta\"}";
		
		
	}
	
	@Override
	public Usuarios buscarUsuariosById(
			String dato) throws Exception {
	Usuarios datosUsuarios = new Usuarios();
		
		String[] parameters = { ""+dato };
		ProcedureUtil.executeSelect("OP_PBuscarUsuarioPorID", parameters, resultSet -> {
			while (resultSet.next()) {
				datosUsuarios.setUsuId(resultSet.getInt(1));
				datosUsuarios.setUsuNombre(resultSet.getString(2));
				datosUsuarios.setUsuEstado(resultSet.getString(3));
				datosUsuarios.setUsuRol(resultSet.getString(4));
				datosUsuarios.setUsuUsuario(resultSet.getString(5));
			}
		});
		return datosUsuarios;
	}

	@Override
	public List<Usuarios> buscarUsuariosNombre(Usuarios datos) throws Exception {
		  List<Usuarios> usuarios = new ArrayList<>();
		
		
		String[] parameters = { ""+datos.getUsuNombre() };
		ProcedureUtil.executeSelect("OP_PBuscarUsuarioPorNombre", parameters, resultSet -> {
			while (resultSet.next()) {
				Usuarios datosUsuarios = new Usuarios();
				datosUsuarios.setUsuId(resultSet.getInt(1));
				datosUsuarios.setUsuNombre(resultSet.getString(2));
				datosUsuarios.setUsuEstado(resultSet.getString(3));
				datosUsuarios.setUsuRol(resultSet.getString(4));
				datosUsuarios.setUsuUsuario(resultSet.getString(5));
				usuarios.add(datosUsuarios);
			}
		});
		return usuarios;
	}





	
	

}
