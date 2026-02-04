package com.webstore.facade.entity;

import java.sql.SQLException;



import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;

import com.webstore.util.executeQueryBD;
import com.webstore.interfases.UsuariosInterface;
import com.webstore.models.Usuarios;
public class UsuarioFacade implements UsuariosInterface{

	executeQueryBD query = new executeQueryBD();
	ResultSet resulSelect;
	
	Usuarios us = null;
	
	@Override
	public Usuarios validarUsuario(String usuario,String  contrasena)  {
		ArrayList<Usuarios> list = new ArrayList<>();
	
		String sql = "select * from usuario where username = '" + usuario + "' and contrasena ='"+contrasena+"'";
		try {
		resulSelect = query.executeSelectBd(sql);
		
		while (resulSelect.next()) {
			 us = new Usuarios();
			us.setIdUsuario(resulSelect.getInt("idusuario"));
			us.setIdPersona(resulSelect.getInt("idpersona"));
			us.setUserName(resulSelect.getString("username"));
			us.setContrasena(resulSelect.getString("contrasena"));
			us.setIsActivo(Boolean.parseBoolean("is_activo"));
			us.setIdPerfil(resulSelect.getString("idperfil"));
			
			
			
		}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return us;
	}
	
	@Override
	public Usuarios  findBylogId(Long idusuario){
	
		String sql = "select * from usuario where idusuario = '" + idusuario + "' and cambiarcontrasena = true";
		try {
		resulSelect = query.executeSelectBd(sql);
		
		while (resulSelect.next()) {
			 us = new Usuarios();
			us.setIdUsuario(resulSelect.getInt("idusuario"));
			us.setIdPersona(resulSelect.getInt("idpersona"));
			us.setUserName(resulSelect.getString("username"));
			us.setContrasena(resulSelect.getString("contrasena"));
			us.setIsActivo(Boolean.parseBoolean("is_activo"));
			us.setIdPerfil(resulSelect.getString("idperfil"));
			
			
			
		}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return us;
		
	}
	
	@Override
	public int  getPerfil(String usuario) {
		int perfil = -1;

		String sql = "select perfil from usuarios where usuario = '" + usuario + "'";
		try {
			resulSelect = query.executeSelectBd(sql);
			while (resulSelect.next()) {
			
				perfil = resulSelect.getInt("perfil");
				
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
		return perfil;
	}
	
	@Override
	public String getNombres(String usuario) {
		String nombres = "";

		String sql = "select nombres from usuarios where usuario = '" + usuario + "'";
		try {
			resulSelect = query.executeSelectBd(sql);
			while (resulSelect.next()) {
			
				nombres = resulSelect.getString("nombres");
				
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
		return nombres;
	}


	@Override
	public List<Usuarios> devolverListaUsuarios() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}


	@Override
	public List<Usuarios> devolverUsuariosById(int id) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}


	@Override
	public UsuariosInterface buscarUsuariosPorDato(Usuarios datos) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}


	@Override
	public String agregarUsuarios(Usuarios clientes) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}


	@Override
	public String actualizarUsuarios(Usuarios clientes) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}


	@Override
	public String eliminarUsuarios(int id) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}
}
