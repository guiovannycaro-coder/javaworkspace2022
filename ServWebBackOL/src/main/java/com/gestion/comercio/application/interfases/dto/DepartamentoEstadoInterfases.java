package com.gestion.comercio.application.interfases.dto;

import java.util.List;

import com.gestion.comercio.domain.models.DepartamentoEstado;

public interface DepartamentoEstadoInterfases {

	List<DepartamentoEstado> devolverTodas() throws Exception;

	DepartamentoEstado buscarDepartamentoEstadoById(DepartamentoEstado iddato) throws Exception;

	DepartamentoEstado buscarDepartamentoEstado(DepartamentoEstado datos) throws Exception;

	void agregarDepartamentoEstado(DepartamentoEstado datos) throws Exception;

	void actualizarDepartamentoEstado(DepartamentoEstado datos) throws Exception;

	void eliminarDepartamentoEstado(Integer iddato) throws Exception;

	List<DepartamentoEstado> buscarDepartamentoEstadoNombre(String datos) throws Exception;

	List<DepartamentoEstado> buscarPorCampos(DepartamentoEstado filtro) throws Exception;

}
