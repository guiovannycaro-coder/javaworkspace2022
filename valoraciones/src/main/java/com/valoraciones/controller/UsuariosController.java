package com.valoraciones.controller;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.valoracion.interfases.UsuariosInterface;
import com.valoraciones.Models.Usuarios;
import com.valoraciones.util.executeQueryBD;

public class UsuariosController implements   UsuariosInterface{
	
	
	executeQueryBD query = new executeQueryBD();
	ResultSet resulSelect;

	@Override
	public List<Usuarios> devolverListaUsuarios() throws Exception {
		ArrayList<Usuarios> list = new ArrayList<>();
		String sql = "select * from usuarios";
		resulSelect = query.executeSelectBd(sql);
		while (resulSelect.next()) {
			Usuarios us = new Usuarios();
			us.setIdUsuario(resulSelect.getInt("id"));
			us.setUsuario(resulSelect.getString("usuario"));
			us.setNombres(resulSelect.getString("nombres"));
			us.setCorreo(resulSelect.getString("correo"));
			us.setPerfil(resulSelect.getInt("perfil"));
			us.setPassword(resulSelect.getString("password"));	
			list.add(us);
		}
		return list;
	}

	@Override
	public List<Usuarios> devolverUsuariosById(int id) throws Exception {
		ArrayList<Usuarios> list = new ArrayList<>();
		String sql = "select * from usuarios where id="+id+"";
		resulSelect = query.executeSelectBd(sql);
		while (resulSelect.next()) {
			Usuarios us = new Usuarios();
			us.setIdUsuario(resulSelect.getInt("id"));
			us.setUsuario(resulSelect.getString("usuario"));
			us.setNombres(resulSelect.getString("nombres"));
			us.setCorreo(resulSelect.getString("correo"));
			us.setPerfil(resulSelect.getInt("perfil"));
			us.setPassword(resulSelect.getString("password"));	
			list.add(us);
		}
		return list;
	}

	@Override
	public UsuariosInterface buscarUsuariosPorDato(Usuarios datos) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String agregarUsuarios(Usuarios usu) throws Exception {
		String validaIngreso;
		String sql = "insert into  usuarios (usuario,nombres,correo"
				+ ",perfil,password) " + "values("
						+ "'" + usu.getUsuario() + "','" + usu.getNombres() + "','"
				+ usu.getCorreo() + "'," + "'" + usu.getPerfil() + "'," + usu.getPassword()+")  ";
		
		
		boolean rpt = query.executeUpdateBd(sql);
		if (rpt = true) {
			validaIngreso = "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue ingresado De Manera Correcta\"}";
		} else {
			validaIngreso = "{\"codigo\":\"500\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro no fue ingresado De Manera Correcta\"}";
		}
		return validaIngreso;
	}

	@Override
	public String actualizarUsuarios(Usuarios usu) throws Exception {
		String validaIngreso;
		String sql = "Update   usuarios SET "
				+ "usuario = '" + usu.getUsuario() + "',"
				+ "nombres = '" + usu.getNombres() + "',"
				+ "correo = '" + usu.getCorreo() + "',"
				+ "perfil = '" + usu.getPerfil() + "'"
				+ " WHERE id = " + usu.getIdUsuario() + " ";
		
		boolean rpt = query.executeUpdateBd(sql);
		if (rpt = true) {
			validaIngreso = "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue EDITADO De Manera Correcta\"}";
		} else {
			validaIngreso = "{\"codigo\":\"500\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro no fue EDITADO De Manera Correcta\"}";
		}
		return validaIngreso;
	}

	@Override
	public String eliminarUsuarios(int id) throws Exception {
		String validaIngreso;
		String sql = "Delete from  usuarios "
				+ " WHERE usu_id = " + id + " ";

		boolean rpt = query.executeUpdateBd(sql);
		if (rpt = true) {
			validaIngreso = "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue eliminado De Manera Correcta\"}";
		} else {
			validaIngreso = "{\"codigo\":\"500\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro no fue eliminado De Manera Correcta\"}";
		}
		return validaIngreso;
	}

}
