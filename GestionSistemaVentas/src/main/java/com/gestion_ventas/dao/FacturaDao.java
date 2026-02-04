package com.gestion_ventas.dao;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.gestion_ventas.interfases.FacturasInterface;

import com.gestion_ventas.model.Factura;
import com.gestion_ventas.util.executeQueryBD;

import io.swagger.annotations.ApiModelProperty;

public class FacturaDao implements FacturasInterface{

	executeQueryBD query = new executeQueryBD();
	ResultSet resulSelect;
	
	@Override
	public List<Factura> devolverListaFactura() throws Exception {
		// TODO Auto-generated method stub
		ArrayList<Factura> list = new ArrayList<>();
		String sql = "select * from Factura";
		resulSelect = query.executeSelectBd(sql);
	
		while (resulSelect.next()) {
			Factura pr = new Factura();
			pr.setFAC_ID(resulSelect.getInt("fact_id"));
			pr.setFAC_CLIE_ID(resulSelect.getInt("fact_clie_id"));
			pr.setFAC_TELEFONO(resulSelect.getString("fact_telefono"));
			pr.setFAC_DIRECCION(resulSelect.getString("fact_direccion"));
			pr.setFAC_CLIE_ID(resulSelect.getInt("fact_cli_id"));
			pr.setFAC_CORREO(resulSelect.getString("fact_correo"));
			
			pr.setFAC_SUBTOTAL(resulSelect.getInt("fact_subtotal"));
			pr.setFAC_IVA(resulSelect.getDouble("fact_iva"));
			pr.setFAC_TOTAL(resulSelect.getDouble("fact_total"));

			list.add(pr);
		}
		return list;
	}

	@Override
	public List<Factura> devolverFacturaById(int id) throws Exception {
		ArrayList<Factura> list = new ArrayList<>();
		String sql = "select * from Factura where fact_id = "+ id +"";
		resulSelect = query.executeSelectBd(sql);
		
		while (resulSelect.next()) {
			Factura pr = new Factura();
			pr.setFAC_ID(resulSelect.getInt("fact_id"));
			pr.setFAC_CLIE_ID(resulSelect.getInt("fact_clie_id"));
			pr.setFAC_TELEFONO(resulSelect.getString("fact_telefono"));
			pr.setFAC_DIRECCION(resulSelect.getString("fact_direccion"));
		
			pr.setFAC_CORREO(resulSelect.getString("fact_correo"));
			
			pr.setFAC_SUBTOTAL(resulSelect.getInt("fact_subtotal"));
			pr.setFAC_IVA(resulSelect.getDouble("fact_iva"));
			pr.setFAC_TOTAL(resulSelect.getDouble("fact_total"));

		
			list.add(pr);
		}
		return list;
	}

	@Override
	public Factura buscarFacturaPorDato(Factura datos) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String agregarFacturas(Factura usu) throws Exception {
		String validaIngreso;
		String sql = "insert into  Factura (fact_clie_id,fact_telefono,fact_direccion"
				+ ",fact_correo,fact_subtotal,fact_iva,fact_total) " + "values("
						+ "'" + usu.getFAC_CLIE_ID() + "','" + usu.getFAC_TELEFONO() + "','"
				+ usu.getFAC_DIRECCION() + "'," + "'" + usu.getFAC_CORREO() + "'," + usu.getFAC_SUBTOTAL() + "',"
			    + usu.getFAC_IVA() + "'," + "'" + usu.getFAC_TOTAL() +  "'"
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
	public String actualizarFactura(Factura usu) throws Exception {
		String validaIngreso;
		String sql = "Update   Factura SET "
				+ "fact_clie_id = '" + usu.getFAC_CLIE_ID() + "',"
				+ "fact_telefono = '" + usu.getFAC_TELEFONO() + "',"
				+ "fact_direccion = '" + usu.getFAC_DIRECCION() + "',"
				+ "fact_correo = '" + usu.getFAC_CORREO() + "',"
				+ "fact_subtotal = '" + usu.getFAC_SUBTOTAL() + "'"
				+ "fact_iva = '" + usu.getFAC_IVA() + "'"
				+ "fact_total = '" + usu.getFAC_TOTAL() + "'"
				+ " WHERE fact_id = " + usu.getFAC_ID() + " ";
		
		boolean rpt = query.executeUpdateBd(sql);
		if (rpt = true) {
			validaIngreso = "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue EDITADO De Manera Correcta\"}";
		} else {
			validaIngreso = "{\"codigo\":\"500\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro no fue EDITADO De Manera Correcta\"}";
		}
		return validaIngreso;
	}

	@Override
	public String eliminarFactura(int id) throws Exception {
		String validaIngreso;
		String sql = "Delete from  Factura "
				+ " WHERE fact_id = " + id + " ";

		boolean rpt = query.executeUpdateBd(sql);
		if (rpt = true) {
			validaIngreso = "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue eliminado De Manera Correcta\"}";
		} else {
			validaIngreso = "{\"codigo\":\"500\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro no fue eliminado De Manera Correcta\"}";
		}
		return validaIngreso;
	}

	@Override
	public Factura validarFacturaById(int id) throws Exception {
		Factura pr = new Factura();
		String sql = "select * from Factura where fact_id = "+ id +"";
		resulSelect = query.executeSelectBd(sql);
		while (resulSelect.next()) {
			
			
			pr.setFAC_ID(resulSelect.getInt("fact_id"));
			pr.setFAC_CLIE_ID(resulSelect.getInt("fact_clie_id"));
			pr.setFAC_TELEFONO(resulSelect.getString("fact_telefono"));
			pr.setFAC_DIRECCION(resulSelect.getString("fact_direccion"));
			pr.setFAC_CLIE_ID(resulSelect.getInt("fact_cli_id"));
			pr.setFAC_CORREO(resulSelect.getString("fact_correo"));
			
			pr.setFAC_SUBTOTAL(resulSelect.getInt("fact_subtotal"));
			pr.setFAC_IVA(resulSelect.getDouble("fact_iva"));
			pr.setFAC_TOTAL(resulSelect.getDouble("fact_total"));

			
		}
		return pr;
	}

}
