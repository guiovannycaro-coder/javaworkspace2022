package com.gestion_ventas.dao;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.gestion_ventas.interfases.TipoProductoInterface;
import com.gestion_ventas.model.TipoProducto;
import com.gestion_ventas.util.executeQueryBD;

public class TipoProductoDao implements   TipoProductoInterface{

	executeQueryBD query = new executeQueryBD();
	ResultSet resulSelect;
	@Override
	public List<TipoProducto> devolverListaTipoProducto() throws Exception {
		
		ArrayList<TipoProducto> list = new ArrayList<>();
		String sql = "select * from tipoProducto";
		resulSelect = query.executeSelectBd(sql);
		
		while (resulSelect.next()) {
			TipoProducto td = new TipoProducto();
			td.setTIPOPR_ID(resulSelect.getInt("tprod_id"));
			td.setTIPOPR_NOMBRE(resulSelect.getString("tprod_nombre"));
			td.setTIPOPR_DESCRIPCION(resulSelect.getString("tprod_descripcion"));
			
			list.add(td);
		}
		return list;
	}

	@Override
	public List<TipoProducto> devolverTipoProductoById(int id) throws Exception {
		
		ArrayList<TipoProducto> list = new ArrayList<>();
		String sql = "select * from tipoProducto where tprod_id = "+id+"";
		resulSelect = query.executeSelectBd(sql);
		
		while (resulSelect.next()) {
			TipoProducto td = new TipoProducto();
			td.setTIPOPR_ID(resulSelect.getInt("tprod_id"));
			td.setTIPOPR_NOMBRE(resulSelect.getString("tprod_nombre"));
			td.setTIPOPR_DESCRIPCION(resulSelect.getString("tprod_descripcion"));
			
			list.add(td);
		}
		return list;
	}

	@Override
	public TipoProducto buscarTipoProductoPorDato(TipoProducto datos) throws Exception {
		// TODO Auto-generated method stub
		TipoProducto list = null ;
		String sql = "select * from tipoProducto where tprod_id = "+datos+"";
		resulSelect = query.executeSelectBd(sql);
		
		while (resulSelect.next()) {
			TipoProducto td = new TipoProducto();
			td.setTIPOPR_ID(resulSelect.getInt("tprod_id"));
			td.setTIPOPR_NOMBRE(resulSelect.getString("tprod_nombre"));
			td.setTIPOPR_DESCRIPCION(resulSelect.getString("tprod_descripcion"));
			
			list = td;
		}
		return list;
	}

	@Override
	public String agregarTipoProducto(TipoProducto tp) throws Exception {
		String validaIngreso;
		String sql = "insert into  tipoProducto (tprod_nombres,tprod_descripcion) "
			    + " values ('" + tp.getTIPOPR_NOMBRE() + "','" + tp.getTIPOPR_DESCRIPCION() + "')  ";
		
		boolean rpt = query.executeUpdateBd(sql);
		if (rpt = true) {
			validaIngreso = "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue ingresado De Manera Correcta\"}";
		} else {
			validaIngreso = "{\"codigo\":\"500\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro no fue ingresado De Manera Correcta\"}";
		}
		return validaIngreso;
	}

	@Override
	public String actualizarTipoProducto(TipoProducto tp) throws Exception {
		
		String validaIngreso;
		String sql = "Update   tipoProducto SET "
				+ "tprod_nombres = '" + tp.getTIPOPR_NOMBRE() + "',"
				+ "tprod_descripcion = '" + tp.getTIPOPR_DESCRIPCION() + "'"
				+ " WHERE tprod_id = " + tp.getTIPOPR_ID() + " ";
		
		boolean rpt = query.executeUpdateBd(sql);
		if (rpt = true) {
			validaIngreso = "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue EDITADO De Manera Correcta\"}";
		} else {
			validaIngreso = "{\"codigo\":\"500\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro no fue EDITADO De Manera Correcta\"}";
		}
		return validaIngreso;
	}

	@Override
	public String eliminarTipoProducto(int id) throws Exception {
		String validaIngreso;
		String sql = "Delete from  tipoProducto "
				+ " WHERE tprod_id = " + id + " ";

		boolean rpt = query.executeUpdateBd(sql);
		if (rpt = true) {
			validaIngreso = "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue eliminado De Manera Correcta\"}";
		} else {
			validaIngreso = "{\"codigo\":\"500\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro no fue eliminado De Manera Correcta\"}";
		}
		return validaIngreso;
	}

}
