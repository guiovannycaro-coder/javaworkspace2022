package com.valoracion.interfases;


import java.util.List;

import com.valoraciones.Models.Valoracion;
public interface ValoracionesInterface {

	List<Valoracion> devolverListaValoracion() throws Exception;

	List<Valoracion> devolverValoracionById(int id)  throws Exception;

	Valoracion buscarValoracionPorDato(Valoracion datos)  throws Exception;
	 
	String crearValoracion(Valoracion clientes)  throws Exception;

	String actualizarValoracion(Valoracion clientes)  throws Exception;

	String eliminarValoracion(int id)  throws Exception;
}
