package com.gestion.comercio.application.interfases.dto;

import java.util.List;

import com.gestion.comercio.domain.models.Comerciantes;

public interface ComercianteInterfases {

	List<Comerciantes> devolverTodas() throws Exception;

	Comerciantes buscarComerciantesById(Comerciantes iddato) throws Exception;

	Comerciantes buscarComerciantes(Comerciantes datos) throws Exception;

	void agregarComerciantes(Comerciantes datos) throws Exception;

	void actualizarComerciantes(Comerciantes datos) throws Exception;

	void eliminarComerciantes(Integer iddato) throws Exception;

	List<Comerciantes> buscarComerciantesNombre(String datos) throws Exception;

	List<Comerciantes> buscarPorCampos(Comerciantes filtro) throws Exception;

}
