package com.valoraciones.controller;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.valoracion.interfases.ValoracionesInterface;

import com.valoraciones.Models.Valoracion;
import com.valoraciones.util.executeQueryBD;

public class ValoracionController implements   ValoracionesInterface{

	executeQueryBD query = new executeQueryBD();
	ResultSet resulSelect;
	
	@Override
	public List<Valoracion> devolverListaValoracion() throws Exception {
		
		ArrayList<Valoracion> list = new ArrayList<>();
		String sql = "select * from valoraciones";
		resulSelect = query.executeSelectBd(sql);
		while (resulSelect.next()) {
			Valoracion us = new Valoracion();
			us.setIdValoracion(resulSelect.getInt("id"));
			us.setIdCliente(resulSelect.getInt("idcliente"));
			us.setIdServicio(resulSelect.getInt("idservicio"));
			us.setPuntuacion(resulSelect.getInt("puntuacion"));
			
			list.add(us);
		}
		return list;
	}

	@Override
	public List<Valoracion> devolverValoracionById(int id) throws Exception {
		ArrayList<Valoracion> list = new ArrayList<>();
		String sql = "select * from valoraciones where id ="+id+"";
		resulSelect = query.executeSelectBd(sql);
		while (resulSelect.next()) {
			Valoracion us = new Valoracion();
			us.setIdValoracion(resulSelect.getInt("id"));
			us.setIdCliente(resulSelect.getInt("idcliente"));
			us.setIdServicio(resulSelect.getInt("idservicio"));
			us.setPuntuacion(resulSelect.getInt("puntuacion"));
			
			list.add(us);
		}
		return list;
	}

	@Override
	public Valoracion buscarValoracionPorDato(Valoracion datos) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String crearValoracion(Valoracion val) throws Exception {
		String validaIngreso;
		String sql = "insert into  valoraciones (idcliente,idservicio"
				+ ",puntuacion) " + "values("
						+ "'" + val.getIdCliente() + "','" + val.getIdServicio() + "','"
				+ val.getPuntuacion() + "' )  ";
		
		
		boolean rpt = query.executeUpdateBd(sql);
		if (rpt = true) {
			validaIngreso = "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue ingresado De Manera Correcta\"}";
		} else {
			validaIngreso = "{\"codigo\":\"500\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro no fue ingresado De Manera Correcta\"}";
		}
		return validaIngreso;
	}

	@Override
	public String actualizarValoracion(Valoracion val) throws Exception {
		String validaIngreso;
		String sql = "Update   valoraciones SET "
				+ "idcliente = '" + val.getIdCliente() + "',"
				+ "idservicio = '" + val.getIdServicio() + "',"
				+ "puntuacion = '" + val.getPuntuacion() + "'"	
				+ " WHERE id = " + val.getIdValoracion() + " ";
		
		boolean rpt = query.executeUpdateBd(sql);
		if (rpt = true) {
			validaIngreso = "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue EDITADO De Manera Correcta\"}";
		} else {
			validaIngreso = "{\"codigo\":\"500\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro no fue EDITADO De Manera Correcta\"}";
		}
		return validaIngreso;
	}

	@Override
	public String eliminarValoracion(int id) throws Exception {
		String validaIngreso;
		String sql = "Delete from  valoraciones "
				+ " WHERE id = " + id + " ";

		boolean rpt = query.executeUpdateBd(sql);
		if (rpt = true) {
			validaIngreso = "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue eliminado De Manera Correcta\"}";
		} else {
			validaIngreso = "{\"codigo\":\"500\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro no fue eliminado De Manera Correcta\"}";
		}
		return validaIngreso;
	}

}
