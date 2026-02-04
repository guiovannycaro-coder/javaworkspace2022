package com.gestion.comercio.application.interfases.sevice.dto;

import java.sql.SQLException;
import java.util.List;

import com.gestion.comercio.domain.models.Comerciantes;

public interface ComercianteService {
	

    boolean  crearComerciantes(Comerciantes datos) throws SQLException;
    List<Comerciantes> listarTodosComerciantes() throws SQLException;
    boolean actualizarComerciantes(Comerciantes datos) throws SQLException;
    boolean eliminarComerciantes(String integer) throws SQLException;
    Comerciantes buscarComerciantesId(Comerciantes integer)  throws SQLException;
    List<Comerciantes> buscarCampoComerciantes(Comerciantes filtro) throws SQLException;
    List<Comerciantes> buscarComerciantesNombre(String nombre) throws SQLException;

}
