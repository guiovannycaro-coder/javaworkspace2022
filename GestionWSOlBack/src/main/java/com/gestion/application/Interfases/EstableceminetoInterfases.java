package com.gestion.application.Interfases;

import java.sql.SQLException;
import java.util.List;

import com.gestion.domain.models.Establecimiento;
import com.gestion.domain.models.Roles;


public interface EstableceminetoInterfases {

	public List<Establecimiento> listadoDeEstablecimiento() throws SQLException;

	public String ingresarNuevoEstablecimiento(Establecimiento datos) throws SQLException;

	public String editarEstablecimiento(Establecimiento datos) throws SQLException;

	public Establecimiento buscarEstablecimientoXNombre(String datos) throws SQLException ;

	public Establecimiento buscarEstablecimientoXID(String datos) throws SQLException;
	
	public String eliminarEstablecimiento(String datos) throws SQLException;

	

}
