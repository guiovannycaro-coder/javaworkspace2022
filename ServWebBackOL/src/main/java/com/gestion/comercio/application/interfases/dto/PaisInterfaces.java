package com.gestion.comercio.application.interfases.dto;

import java.util.List;

import com.gestion.comercio.domain.models.Pais;

public interface PaisInterfaces {

	List<Pais> devolverTodas() throws Exception;

	Pais buscarPaisById(Pais iddato) throws Exception;

	Pais buscarPais(Pais datos) throws Exception;

	void agregarPais(Pais datos) throws Exception;

	void actualizarPais(Pais datos) throws Exception;

	void eliminarPais(Integer iddato) throws Exception;

	List<Pais> buscarPaisNombre(String datos) throws Exception;

	List<Pais> buscarPorCampos(Pais filtro) throws Exception;

}
