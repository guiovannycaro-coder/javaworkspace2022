package com.valoracion.interfases;

import java.util.List;

import com.valoraciones.Models.EstablecimientoXServicio;



public interface EstablecimientoXServicioInterface {
	List<EstablecimientoXServicio> devolverListaEstablecimientoXServicio() throws Exception;

	List<EstablecimientoXServicio> devolverEstablecimientoXServicioById(int id)  throws Exception;

	EstablecimientoXServicio buscaEstablecimientoXServicioPorDato(EstablecimientoXServicio datos)  throws Exception;
	 
	String agregarEstablecimientoXServicio(EstablecimientoXServicio clientes)  throws Exception;

	String actualizarEstablecimientoXServicio(EstablecimientoXServicio clientes)  throws Exception;

	String eliminarEstablecimientoXServicio(int id)  throws Exception;
}
