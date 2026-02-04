package com.gestion_ventas.interfases;

import java.util.List;

import com.gestion_ventas.model.DetalleFactura;
import com.gestion_ventas.model.Factura;

public interface DetalleFacturaInterface {
	List<DetalleFactura> devolverListaDetalleFactura() throws Exception;

	List<DetalleFactura> devolverDetalleFacturaById(int id)  throws Exception;

	DetalleFactura buscarDetalleFacturaPorDato(DetalleFactura datos)  throws Exception;
	 
	String agregarDetalleFactura(DetalleFactura clientes)  throws Exception;

	String actualizarDetalleFactura(DetalleFactura clientes)  throws Exception;

	String eliminarDetalleFactura(int id)  throws Exception;
	
	DetalleFactura   validarDetalleFacturaById(int id)  throws Exception;
}
