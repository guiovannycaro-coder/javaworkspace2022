package com.valoraciones.controller;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.valoracion.interfases.EstablecimientoXServicioInterface;
import com.valoraciones.Models.EstablecimientoXServicio;
import com.valoraciones.Models.Servicio;
import com.valoraciones.util.executeQueryBD;

public class EstablecimientoXServicioController implements EstablecimientoXServicioInterface{

	
	executeQueryBD query = new executeQueryBD();
	ResultSet resulSelect;
	
	
	
	@Override
	public List<EstablecimientoXServicio> devolverListaEstablecimientoXServicio() throws Exception {
		ArrayList<EstablecimientoXServicio> list = new ArrayList<>();
		String sql = "select * from establecimientoxservicio";
		resulSelect = query.executeSelectBd(sql);
		while (resulSelect.next()) {
			EstablecimientoXServicio us = new EstablecimientoXServicio();
			
			us.setIdEstablecimientoServicio(resulSelect.getInt("idEstablecimientoServicio"));
			us.setIdEstablecimiento(resulSelect.getInt("idEstablecimiento"));
			us.setIdValoracion(resulSelect.getInt("idValoracion"));
			
			list.add(us);
		}
		return list;
	}

	@Override
	public List<EstablecimientoXServicio> devolverEstablecimientoXServicioById(int id) throws Exception {
		ArrayList<EstablecimientoXServicio> list = new ArrayList<>();
		String sql = "select * from establecimientoxservicio where id = "+id+"";
		resulSelect = query.executeSelectBd(sql);
		while (resulSelect.next()) {
			EstablecimientoXServicio us = new EstablecimientoXServicio();
		
			us.setIdEstablecimientoServicio(resulSelect.getInt("idEstablecimientoServicio"));
			us.setIdEstablecimiento(resulSelect.getInt("idEstablecimiento"));
			us.setIdValoracion(resulSelect.getInt("idValoracion"));
			
			list.add(us);
		}
		return list;
	}

	@Override
	public EstablecimientoXServicio buscaEstablecimientoXServicioPorDato(EstablecimientoXServicio datos)
			throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String agregarEstablecimientoXServicio(EstablecimientoXServicio est) throws Exception {
		String validaIngreso;
		String sql = "insert into  establecimientoxservicio (idEstablecimiento,idValoracion"
				+ ") " + "values("
						+ "'" + est.getIdEstablecimiento() + "','" + est.getIdValoracion() + "') ";
	
		
		
		boolean rpt = query.executeUpdateBd(sql);
		if (rpt = true) {
			validaIngreso = "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue ingresado De Manera Correcta\"}";
		} else {
			validaIngreso = "{\"codigo\":\"500\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro no fue ingresado De Manera Correcta\"}";
		}
		return validaIngreso;
	}

	@Override
	public String actualizarEstablecimientoXServicio(EstablecimientoXServicio est) throws Exception {
		String validaIngreso;
		String sql = "Update   establecimientoxservicio SET "
				+ "idEstablecimiento = '" + est.getIdEstablecimiento() + "',"
				+ "idValoracion = '" + est.getIdValoracion() + "'"
				+ " WHERE id = " + est.getIdEstablecimientoServicio() + " ";
		
		boolean rpt = query.executeUpdateBd(sql);
		if (rpt = true) {
			validaIngreso = "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue EDITADO De Manera Correcta\"}";
		} else {
			validaIngreso = "{\"codigo\":\"500\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro no fue EDITADO De Manera Correcta\"}";
		}
		return validaIngreso;
	}

	@Override
	public String eliminarEstablecimientoXServicio(int id) throws Exception {
		String validaIngreso;
		String sql = "Delete from  establecimientoxservicio "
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
