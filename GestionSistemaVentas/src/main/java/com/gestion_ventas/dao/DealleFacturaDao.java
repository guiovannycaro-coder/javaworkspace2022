package com.gestion_ventas.dao;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.gestion_ventas.interfases.DetalleFacturaInterface;
import com.gestion_ventas.model.DetalleFactura;
import com.gestion_ventas.model.Productos;
import com.gestion_ventas.util.executeQueryBD;

public class DealleFacturaDao implements DetalleFacturaInterface{

	
	executeQueryBD query = new executeQueryBD();
	ResultSet resulSelect;
	
	@Override
	public List<DetalleFactura> devolverListaDetalleFactura() throws Exception {
		// TODO Auto-generated method stub
		ArrayList<DetalleFactura> list = new ArrayList<>();
		String sql = "select * from detalleFactura";
		resulSelect = query.executeSelectBd(sql);
	
		while (resulSelect.next()) {
			DetalleFactura pr = new DetalleFactura();
			pr.setDETFACT_ID(resulSelect.getInt("detfact_id"));
			pr.setDETFACT_CLIE_ID(resulSelect.getInt("detfact_clie_id"));
			pr.setFACT_ID(resulSelect.getInt("detfact_fact_id"));
			pr.setDETFACT_PROD_ID(resulSelect.getInt("detfact_prod_id"));
			pr.setDETFACT_CANTIDAD(resulSelect.getDouble("detfact_cantidad"));
			pr.setDETFACT_PRECIO(resulSelect.getDouble("detfact_precio"));
		
			list.add(pr);
		}
		return list;
	}

	@Override
	public List<DetalleFactura> devolverDetalleFacturaById(int id) throws Exception {
		ArrayList<DetalleFactura> list = new ArrayList<>();
		String sql = "select * from detalleFactura where detfact_id = "+ id +"";
		resulSelect = query.executeSelectBd(sql);
		
		while (resulSelect.next()) {
			DetalleFactura pr = new DetalleFactura();
			pr.setDETFACT_ID(resulSelect.getInt("detfact_id"));
			pr.setDETFACT_CLIE_ID(resulSelect.getInt("detfact_clie_id"));
			pr.setFACT_ID(resulSelect.getInt("detfact_fact_id"));
			pr.setDETFACT_PROD_ID(resulSelect.getInt("detfact_prod_id"));
			pr.setDETFACT_CANTIDAD(resulSelect.getDouble("detfact_cantidad"));
			pr.setDETFACT_PRECIO(resulSelect.getDouble("detfact_precio"));
		
			list.add(pr);
		}
		return list;
	}

	@Override
	public DetalleFactura buscarDetalleFacturaPorDato(DetalleFactura datos) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String agregarDetalleFactura(DetalleFactura usu) throws Exception {
		String validaIngreso;
		String sql = "insert into  detalleFactura (detfact_clie_id,detfact_fact_id,detfact_prod_id"
				+ ",detfact_cantidad,detfact_precio) " + "values("
						+ "'" + usu.getDETFACT_CLIE_ID() + "','" + usu.getFACT_ID() + "','"
				+ usu.getDETFACT_PROD_ID() + "'," + "'" + usu.getDETFACT_CANTIDAD() + "'," + usu.getDETFACT_PRECIO() + "'"
				+")  ";
		
		boolean rpt = query.executeUpdateBd(sql);
		if (rpt = true) {
			validaIngreso = "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue ingresado De Manera Correcta\"}";
		} else {
			validaIngreso = "{\"codigo\":\"500\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro no fue ingresado De Manera Correcta\"}";
		}
		return validaIngreso;
	}

	@Override
	public String actualizarDetalleFactura(DetalleFactura usu) throws Exception {
		String validaIngreso;
		String sql = "Update   detalleFactura SET "
				+ "detfact_clie_id = '" + usu.getDETFACT_CLIE_ID() + "',"
				+ "detfact_fact_id = '" + usu.getFACT_ID() + "',"
				+ "detfact_prod_id = '" + usu.getDETFACT_PROD_ID() + "',"
				+ "detfact_cantidad = '" + usu.getDETFACT_CANTIDAD() + "',"
				+ "detfact_precio = '" + usu.getDETFACT_PRECIO() + "'"
				
				+ " WHERE detfact_id = " + usu.getDETFACT_ID() + " ";
		
		boolean rpt = query.executeUpdateBd(sql);
		if (rpt = true) {
			validaIngreso = "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue EDITADO De Manera Correcta\"}";
		} else {
			validaIngreso = "{\"codigo\":\"500\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro no fue EDITADO De Manera Correcta\"}";
		}
		return validaIngreso;
	}

	@Override
	public String eliminarDetalleFactura(int id) throws Exception {
		String validaIngreso;
		String sql = "Delete from  detalleFactura "
				+ " WHERE detfact_id = " + id + " ";

		boolean rpt = query.executeUpdateBd(sql);
		if (rpt = true) {
			validaIngreso = "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue eliminado De Manera Correcta\"}";
		} else {
			validaIngreso = "{\"codigo\":\"500\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro no fue eliminado De Manera Correcta\"}";
		}
		return validaIngreso;
	}
	

	
	public  DetalleFactura validarDetalleFacturaById(int id) throws Exception {
		DetalleFactura pr = new DetalleFactura();
		String sql = "select * from detalleFactura where detfact_id = "+ id +"";
		resulSelect = query.executeSelectBd(sql);
		while (resulSelect.next()) {
			
			pr.setDETFACT_ID(resulSelect.getInt("detfact_id"));
			pr.setDETFACT_CLIE_ID(resulSelect.getInt("detfact_clie_id"));
			pr.setFACT_ID(resulSelect.getInt("detfact_fact_id"));
			pr.setDETFACT_PROD_ID(resulSelect.getInt("detfact_prod_id"));
			pr.setDETFACT_CANTIDAD(resulSelect.getDouble("detfact_cantidad"));
			pr.setDETFACT_PRECIO(resulSelect.getDouble("detfact_precio"));
			
		}
		return pr;
	}


}
