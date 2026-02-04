package com.gestion_ventas.interfases;

import java.util.List;

import com.gestion_ventas.model.Factura;



public interface FacturasInterface {

	List<Factura> devolverListaFactura() throws Exception;

	List<Factura> devolverFacturaById(int id)  throws Exception;

	Factura buscarFacturaPorDato(Factura datos)  throws Exception;
	 
	String agregarFacturas(Factura clientes)  throws Exception;

	String actualizarFactura(Factura clientes)  throws Exception;

	String eliminarFactura(int id)  throws Exception;
	
	Factura   validarFacturaById(int id)  throws Exception;

}
