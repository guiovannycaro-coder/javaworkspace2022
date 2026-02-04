package com.gestion.comercio.application.interfases.sevice.dto;

import java.sql.SQLException;
import java.util.List;

import com.gestion.comercio.domain.models.Establecimiento;

public interface EstablecimientoService {

    boolean  crearEstablecimiento(Establecimiento datos) throws SQLException;
    List<Establecimiento> listarTodosEstablecimiento() throws SQLException;
    boolean actualizarEstablecimiento(Establecimiento datos) throws SQLException;
    boolean eliminarEstablecimiento(String integer) throws SQLException;
    Establecimiento buscarEstablecimientoId(Establecimiento integer)  throws SQLException;
    List<Establecimiento> buscarCampoEstablecimiento(Establecimiento filtro) throws SQLException;
    List<Establecimiento> buscarUsuariosNombre(String nombre) throws SQLException;
}
