package com.valoracion.interfases;

import java.util.List;

import com.valoraciones.Models.Establecimiento;

public interface EstablecimientoInterface {
	List<Establecimiento> devolverListaEstablecimiento() throws Exception;

	List<Establecimiento> devolverEstablecimientoById(int id)  throws Exception;

	Establecimiento buscarEstablecimientoPorDato(Establecimiento datos)  throws Exception;
	 
	String agregarEstablecimiento(Establecimiento clientes)  throws Exception;

	String actualizarEstablecimiento(Establecimiento clientes)  throws Exception;

	String eliminarEstablecimiento(int id)  throws Exception;
}
