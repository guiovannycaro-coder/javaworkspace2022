package com.valoracion.interfases;

import java.util.List;

import com.valoraciones.Models.Servicio;



public interface ServicioInterface {

	List<Servicio> devolverListaServicios() throws Exception;

	List<Servicio> devolverServicioById(int id)  throws Exception;

	ServicioInterface buscarServicioPorDato(Servicio datos)  throws Exception;
	 
	String agregarServicio(Servicio clientes)  throws Exception;

	String actualizarServicio(Servicio clientes)  throws Exception;

	String eliminarServicio(int id)  throws Exception;
}
