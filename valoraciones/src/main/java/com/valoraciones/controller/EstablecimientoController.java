package com.valoraciones.controller;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.valoracion.interfases.EstablecimientoInterface;
import com.valoraciones.Models.Establecimiento;
import com.valoraciones.Models.Servicio;
import com.valoraciones.util.executeQueryBD;

public class EstablecimientoController implements EstablecimientoInterface{

	executeQueryBD query = new executeQueryBD();
	ResultSet resulSelect;

	@Override
	public List<Establecimiento> devolverListaEstablecimiento() throws Exception {
		ArrayList<Establecimiento> list = new ArrayList<>();
		String sql = "select * from establecimiento";
		resulSelect = query.executeSelectBd(sql);
		while (resulSelect.next()) {
			Establecimiento us = new Establecimiento();
			us.setIdEstablecimiento(resulSelect.getInt("id"));
			us.setNombre(resulSelect.getString("nombre"));
			us.setDireccion(resulSelect.getString("direccion"));
			us.setTelefono(resulSelect.getString("telefono"));
			list.add(us);
		}
		return list;
	}

	@Override
	public List<Establecimiento> devolverEstablecimientoById(int id) throws Exception {
		ArrayList<Establecimiento> list = new ArrayList<>();
		String sql = "select * from establecimiento where id = "+id+"";
		resulSelect = query.executeSelectBd(sql);
		while (resulSelect.next()) {
			Establecimiento us = new Establecimiento();
			us.setIdEstablecimiento(resulSelect.getInt("id"));
			us.setNombre(resulSelect.getString("nombre"));
			us.setDireccion(resulSelect.getString("direccion"));
			us.setTelefono(resulSelect.getString("telefono"));
			list.add(us);
		}
		return list;
	}

	@Override
	public Establecimiento buscarEstablecimientoPorDato(Establecimiento datos) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String agregarEstablecimiento(Establecimiento est) throws Exception {
		String validaIngreso;
		String sql = "insert into  establecimiento (nombre,direccion,telefono"
				+ ") " + "values("
						+ "'" + est.getNombre() + "','" + est.getDireccion() + "','" + est.getTelefono() + "') ";
	
		
		
		boolean rpt = query.executeUpdateBd(sql);
		if (rpt = true) {
			validaIngreso = "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue ingresado De Manera Correcta\"}";
		} else {
			validaIngreso = "{\"codigo\":\"500\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro no fue ingresado De Manera Correcta\"}";
		}
		return validaIngreso;
	}

	@Override
	public String actualizarEstablecimiento(Establecimiento est) throws Exception {
		String validaIngreso;
		String sql = "Update   establecmiento SET "
				+ "nombre = '" + est.getNombre() + "',"
				+ "direccione = '" + est.getDireccion() + "',"
						+ "telefono = '" + est.getTelefono() + "'"
				+ " WHERE id = " + est.getIdEstablecimiento() + " ";
		
		boolean rpt = query.executeUpdateBd(sql);
		if (rpt = true) {
			validaIngreso = "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue EDITADO De Manera Correcta\"}";
		} else {
			validaIngreso = "{\"codigo\":\"500\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro no fue EDITADO De Manera Correcta\"}";
		}
		return validaIngreso;
	}

	@Override
	public String eliminarEstablecimiento(int id) throws Exception {
		String validaIngreso;
		String sql = "Delete from  establecimiento "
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
