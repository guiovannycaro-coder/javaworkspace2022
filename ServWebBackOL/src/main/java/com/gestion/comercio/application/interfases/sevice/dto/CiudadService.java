package com.gestion.comercio.application.interfases.sevice.dto;

import java.sql.SQLException;
import java.util.List;

import com.gestion.comercio.domain.models.Ciudades;

public interface CiudadService {
	
    boolean  crearCiudades(Ciudades datos) throws SQLException;
    List<Ciudades> listarTodosCiudades() throws SQLException;
    boolean actualizarCiudades(Ciudades datos) throws SQLException;
    boolean eliminarCiudades(String integer) throws SQLException;
    Ciudades buscarCiudadesId(Ciudades integer)  throws SQLException;
    List<Ciudades> buscarCampoCiudades(Ciudades filtro) throws SQLException;
    List<Ciudades> buscarCiudadesNombre(String nombre) throws SQLException;

}
