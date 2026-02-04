package com.gestion.comercio.application.interfases.dto;

import java.util.List;

import com.gestion.comercio.domain.models.EstaXComerciante;

public interface EstaXComercianteInterfases {

	List<EstaXComerciante> devolverTodas() throws Exception;

	EstaXComerciante buscarEstaXComercianteById(EstaXComerciante IDdato) throws Exception;

	EstaXComerciante buscarEstaXComerciante(EstaXComerciante datos) throws Exception;

	void agregarEstaXComerciante(EstaXComerciante datos) throws Exception;

	void actualizarEstaXComerciante(EstaXComerciante datos) throws Exception;

	void eliminarEstaXComerciante(Integer iddato) throws Exception;

	List<EstaXComerciante> buscarEstaXComercianteNombre(String datos) throws Exception;

	List<EstaXComerciante> buscarPorCampos(EstaXComerciante filtro) throws Exception;

}
