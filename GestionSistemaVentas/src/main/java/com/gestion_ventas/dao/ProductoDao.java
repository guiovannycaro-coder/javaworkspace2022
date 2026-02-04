package com.gestion_ventas.dao;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.gestion_ventas.interfases.ProductoInterface;

import com.gestion_ventas.model.Productos;
import com.gestion_ventas.util.executeQueryBD;

public class ProductoDao implements ProductoInterface{

	executeQueryBD query = new executeQueryBD();
	ResultSet resulSelect;
	
	@Override
	public List<Productos> devolverListaProductos() throws Exception {
		// TODO Auto-generated method stub
		ArrayList<Productos> list = new ArrayList<>();
		String sql = "select * from producto";
		resulSelect = query.executeSelectBd(sql);
	
		while (resulSelect.next()) {
			Productos pr = new Productos();
			pr.setPRO_ID(resulSelect.getInt("prod_nombre"));
			pr.setPRO_NOMBRES(resulSelect.getString("prod_nombres"));
			pr.setPRO_DESCRIPCION(resulSelect.getString("prod_descripcion"));
			pr.setPRO_OBSERVACION(resulSelect.getString("prod_observacion"));
			pr.setPROD_VALOR(resulSelect.getDouble("prod_valor"));
			pr.setPROD_CANTIDAD(resulSelect.getDouble("prod_cantidad"));
			pr.setPRO_ESTADO(resulSelect.getInt("prod_estado"));
			list.add(pr);
		}
		return list;
	}

	@Override
	public List<Productos> devolverProductoById(int id) throws Exception {
		ArrayList<Productos> list = new ArrayList<>();
		String sql = "select * from producto where prod_id = "+ id +"";
		resulSelect = query.executeSelectBd(sql);
		
		while (resulSelect.next()) {
			Productos pr = new Productos();
			pr.setPRO_ID(resulSelect.getInt("prod_nombre"));
			pr.setPRO_NOMBRES(resulSelect.getString("prod_nombres"));
			pr.setPRO_DESCRIPCION(resulSelect.getString("prod_descripcion"));
			pr.setPRO_OBSERVACION(resulSelect.getString("prod_observacion"));
			pr.setPROD_VALOR(resulSelect.getDouble("prod_valor"));
			pr.setPROD_CANTIDAD(resulSelect.getDouble("prod_cantidad"));
			pr.setPRO_ESTADO(resulSelect.getInt("prod_estado"));
			list.add(pr);
		}
		return list;
	}

	@Override
	public Productos buscarProductosPorDato(Productos datos) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String agregarProductos(Productos usu) throws Exception {
		String validaIngreso;
		String sql = "insert into  productos (pro_nombres,pro_descripcion,pro_observacion"
				+ ",pro_valor,pro_cantidad,pro_idtipo,pro_estado) " + "values("
						+ "'" + usu.getPRO_NOMBRES() + "','" + usu.getPRO_DESCRIPCION() + "','"
				+ usu.getPRO_OBSERVACION() + "'," + "'" + usu.getPROD_VALOR() + "'," + usu.getPROD_CANTIDAD() + ",'"
				+ usu.getPRO_ID_TIPO() + "',"+usu.getPRO_ESTADO()+" )  ";
		
		boolean rpt = query.executeUpdateBd(sql);
		if (rpt = true) {
			validaIngreso = "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue ingresado De Manera Correcta\"}";
		} else {
			validaIngreso = "{\"codigo\":\"500\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro no fue ingresado De Manera Correcta\"}";
		}
		return validaIngreso;
	}

	@Override
	public String actualizarProductos(Productos usu) throws Exception {
		String validaIngreso;
		String sql = "Update   productos SET "
				+ "pro_nombres = '" + usu.getPRO_NOMBRES() + "',"
				+ "pro_descripcion = '" + usu.getPRO_DESCRIPCION() + "',"
				+ "pro_observacion = '" + usu.getPRO_OBSERVACION() + "',"
				+ "pro_valor = '" + usu.getPROD_VALOR() + "',"
				+ "pro_cantidad = '" + usu.getPROD_CANTIDAD() + "',"
				+ "pro_idtipo = '" + usu.getPRO_ID_TIPO() + "', "
				+ "pro_estado = '" + usu.getPRO_ESTADO() + "' "

				+ " WHERE pro_id = " + usu.getPRO_ID() + " ";
		
		boolean rpt = query.executeUpdateBd(sql);
		if (rpt = true) {
			validaIngreso = "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue EDITADO De Manera Correcta\"}";
		} else {
			validaIngreso = "{\"codigo\":\"500\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro no fue EDITADO De Manera Correcta\"}";
		}
		return validaIngreso;
	}

	@Override
	public String eliminarProductos(int id) throws Exception {
		String validaIngreso;
		String sql = "Delete from productos "
				+ " WHERE pro_id = " + id + " ";

		boolean rpt = query.executeUpdateBd(sql);
		if (rpt = true) {
			validaIngreso = "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue eliminado De Manera Correcta\"}";
		} else {
			validaIngreso = "{\"codigo\":\"500\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro no fue eliminado De Manera Correcta\"}";
		}
		return validaIngreso;
	}

	
	public  Productos validarProductoById(int id) throws Exception {
		Productos pr = new Productos();
		String sql = "select * from producto where prod_id = "+ id +"";
		resulSelect = query.executeSelectBd(sql);
		while (resulSelect.next()) {
			
			pr.setPRO_ID(resulSelect.getInt("prod_nombre"));
			pr.setPRO_NOMBRES(resulSelect.getString("prod_nombres"));
			pr.setPRO_DESCRIPCION(resulSelect.getString("prod_descripcion"));
			pr.setPRO_OBSERVACION(resulSelect.getString("prod_observacion"));
			pr.setPROD_VALOR(resulSelect.getDouble("prod_valor"));
			pr.setPROD_CANTIDAD(resulSelect.getDouble("prod_cantidad"));
			pr.setPRO_ESTADO(resulSelect.getInt("prod_estado"));
			
		}
		return pr;
	}

}
