package com.gestion.application.Interfases;

import java.sql.SQLException;
import java.util.List;

import com.gestion.domain.models.Comerciantes;

import com.gestion.domain.models.Roles;

public interface ComercianteInterfases {

	public List<Comerciantes> listadoDeComerciantes() throws SQLException;

	public String ingresarNuevoComerciantes(Comerciantes datos) throws SQLException;

	public String editarComerciantes(Comerciantes datos) throws SQLException;

	public Comerciantes buscarComerciantesXNombre(String datos) throws SQLException ;

	public Comerciantes buscarComerciantesXID(String datos) throws SQLException;
	
	public String eliminarComerciantes(String datos) throws SQLException;

}
