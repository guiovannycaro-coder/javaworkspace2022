package com.gestion.comercio.application.interfases.dto;

import java.util.List;

import com.gestion.comercio.domain.models.Establecimiento;

public interface EstableceminetoInterfases {

	List<Establecimiento> devolverTodas() throws Exception;

	Establecimiento buscarEstablecimientoById(Establecimiento iddato) throws Exception;

	Establecimiento buscarEstablecimiento(Establecimiento datos) throws Exception;

	void agregarEstablecimiento(Establecimiento datos) throws Exception;

	void actualizarEstablecimiento(Establecimiento datos) throws Exception;

	void eliminarDepartamentoEstado(Integer iddato) throws Exception;

	List<Establecimiento> buscarEstablecimientoNombre(String datos) throws Exception;

	List<Establecimiento> buscarPorCampos(Establecimiento filtro) throws Exception;

}
