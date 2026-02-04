package com.valoraciones.controller;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.valoracion.interfases.ServicioInterface;
import com.valoraciones.Models.Servicio;
import com.valoraciones.Models.Valoracion;
import com.valoraciones.util.executeQueryBD;

public class ServicioController implements ServicioInterface{

	executeQueryBD query = new executeQueryBD();
	ResultSet resulSelect;
	
	@Override
	public List<Servicio> devolverListaServicios() throws Exception {
		
		ArrayList<Servicio> list = new ArrayList<>();
		String sql = "select * from servicios";
		resulSelect = query.executeSelectBd(sql);
		while (resulSelect.next()) {
			Servicio us = new Servicio();
			us.setIdServicio(resulSelect.getInt("id"));
			us.setDetalle(resulSelect.getString("detalle"));
			us.setNombre(resulSelect.getString("nombre"));
			
			list.add(us);
		}
		return list;
	}

	@Override
	public List<Servicio> devolverServicioById(int id) throws Exception {
		ArrayList<Servicio> list = new ArrayList<>();
		String sql = "select * from servicios where id = "+id+"";
		resulSelect = query.executeSelectBd(sql);
		while (resulSelect.next()) {
			Servicio us = new Servicio();
			us.setIdServicio(resulSelect.getInt("id"));
			us.setDetalle(resulSelect.getString("detalle"));
			us.setNombre(resulSelect.getString("nombre"));
			
			list.add(us);
		}
		return list;
	}

	@Override
	public ServicioInterface buscarServicioPorDato(Servicio datos) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String agregarServicio(Servicio ser) throws Exception {
		String validaIngreso;
		String sql = "insert into  servicios (nombre,detalle"
				+ ") " + "values("
						+ "'" + ser.getNombre() + "','" + ser.getDetalle() + "') ";
	
		
		
		boolean rpt = query.executeUpdateBd(sql);
		if (rpt = true) {
			validaIngreso = "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue ingresado De Manera Correcta\"}";
		} else {
			validaIngreso = "{\"codigo\":\"500\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro no fue ingresado De Manera Correcta\"}";
		}
		return validaIngreso;
	}

	@Override
	public String actualizarServicio(Servicio ser) throws Exception {
		String validaIngreso;
		String sql = "Update   servicios SET "
				+ "nombre = '" + ser.getNombre() + "',"
				+ "detalle = '" + ser.getDetalle() + "'"
			
				+ " WHERE id = " + ser.getIdServicio() + " ";
		
		boolean rpt = query.executeUpdateBd(sql);
		if (rpt = true) {
			validaIngreso = "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue EDITADO De Manera Correcta\"}";
		} else {
			validaIngreso = "{\"codigo\":\"500\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro no fue EDITADO De Manera Correcta\"}";
		}
		return validaIngreso;
	}

	@Override
	public String eliminarServicio(int id) throws Exception {
		String validaIngreso;
		String sql = "Delete from  servicios "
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
