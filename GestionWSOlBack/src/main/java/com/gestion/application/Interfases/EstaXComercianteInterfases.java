package com.gestion.application.Interfases;

import java.sql.SQLException;
import java.util.List;


import com.gestion.domain.models.EstaXComerciante;
import com.gestion.domain.models.Roles;

public interface EstaXComercianteInterfases {

	public List<EstaXComerciante> listadoDeEstaXComerciante() throws SQLException;

	public String ingresarNuevoEstaXComerciante(EstaXComerciante datos) throws SQLException;



	public EstaXComerciante buscarEstaXComercianteXNombre(String datos) throws SQLException ;

	public EstaXComerciante buscarEstaXComercianteXID(String datos) throws SQLException;
	
	public String eliminarEstaXComerciante(String datos) throws SQLException;

}
