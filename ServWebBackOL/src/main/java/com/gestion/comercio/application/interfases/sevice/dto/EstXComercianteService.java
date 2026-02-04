package com.gestion.comercio.application.interfases.sevice.dto;

import java.sql.SQLException;
import java.util.List;

import com.gestion.comercio.domain.models.EstaXComerciante;

public interface EstXComercianteService {
	 boolean  crearEstaXComerciante(EstaXComerciante datos) throws SQLException;
	    List<EstaXComerciante> listarTodosEstaXComerciante() throws SQLException;
	    boolean actualizarEstaXComerciante(EstaXComerciante datos) throws SQLException;
	    boolean eliminarEstaXComerciante(String integer) throws SQLException;
	    EstaXComerciante buscarEstaXComercianteId(EstaXComerciante integer)  throws SQLException;
	    List<EstaXComerciante> buscarEstaXComerciante(EstaXComerciante filtro) throws SQLException;
	    List<EstaXComerciante> buscarEstaXComercianteNombre(String nombre) throws SQLException;

}
