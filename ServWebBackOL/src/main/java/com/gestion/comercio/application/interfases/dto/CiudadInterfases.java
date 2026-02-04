package com.gestion.comercio.application.interfases.dto;

import java.util.List;

import com.gestion.comercio.domain.models.Ciudades;

public interface CiudadInterfases {

	List<Ciudades> devolverTodas() throws Exception;

	Ciudades buscarCiudadesById(Ciudades iddato) throws Exception;

	Ciudades buscarCiudades(Ciudades datos) throws Exception;

	void agregarCiudades(Ciudades datos) throws Exception;

	void actualizarCiudades(Ciudades datos) throws Exception;

	void eliminarCiudades(Integer iddato) throws Exception;

	List<Ciudades> buscarCiudadesNombre(String datos) throws Exception;

	List<Ciudades> buscarPorCampos(Ciudades filtro) throws Exception;

}
