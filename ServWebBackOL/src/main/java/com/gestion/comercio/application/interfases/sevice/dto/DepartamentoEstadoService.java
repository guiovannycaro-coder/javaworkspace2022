package com.gestion.comercio.application.interfases.sevice.dto;

import java.sql.SQLException;
import java.util.List;

import com.gestion.comercio.domain.models.DepartamentoEstado;

public interface DepartamentoEstadoService {
	
    boolean  crearDepartamentoEstado(DepartamentoEstado datos) throws SQLException;
    List<DepartamentoEstado> listarTodosDepartamentoEstado() throws SQLException;
    boolean actualizarDepartamentoEstado(DepartamentoEstado datos) throws SQLException;
    boolean eliminarDepartamentoEstado(String integer) throws SQLException;
    DepartamentoEstado buscarDepartamentoEstadoId(DepartamentoEstado integer)  throws SQLException;
    List<DepartamentoEstado> buscarCampoDepartamentoEstado(DepartamentoEstado filtro) throws SQLException;
    List<DepartamentoEstado> buscarDepartamentoEstadoNombre(String nombre) throws SQLException;

}
