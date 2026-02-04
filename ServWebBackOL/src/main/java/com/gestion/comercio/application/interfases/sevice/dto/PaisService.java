package com.gestion.comercio.application.interfases.sevice.dto;

import java.sql.SQLException;
import java.util.List;

import com.gestion.comercio.domain.models.Pais;

public interface PaisService {
	
	
    boolean  crearPais(Pais datos) throws SQLException;
    List<Pais> listarTodosPais() throws SQLException;
    boolean actualizarPais(Pais datos) throws SQLException;
    boolean eliminarPais(String integer) throws SQLException;
    Pais buscarPaisId(Pais integer)  throws SQLException;
    List<Pais> buscarPais(Pais filtro) throws SQLException;
    List<Pais> buscarPaisNombre(String nombre) throws SQLException;

}
