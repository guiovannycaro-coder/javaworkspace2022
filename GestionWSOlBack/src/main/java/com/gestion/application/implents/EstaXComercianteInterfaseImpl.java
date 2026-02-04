package com.gestion.application.implents;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.gestion.application.Interfases.EstaXComercianteInterfases;
import com.gestion.domain.models.Comerciantes;
import com.gestion.domain.models.EstaXComerciante;
import com.gestion.domain.models.Establecimiento;
import com.gestion.domain.utils.ProcedureUtil;

public class EstaXComercianteInterfaseImpl implements EstaXComercianteInterfases{

	protected final Log log = LogFactory.getLog(this.getClass());
	
	@Override
	public List<EstaXComerciante> listadoDeEstaXComerciante() throws SQLException {
		ArrayList<EstaXComerciante> listadatos = new ArrayList<>();
		String[] parameters = {};
		ProcedureUtil.executeSelect("OL_PListarEstComerciantes", parameters, resultSet -> {
			while (resultSet.next()) {

				EstaXComerciante datos = new EstaXComerciante();
				datos.setEst_nombre(resultSet.getString(1));
				datos.setEst_telefono(resultSet.getString(2));
				datos.setEst_correo(resultSet.getString(3));
				datos.setEst_ciudad(resultSet.getInt(4));
				datos.setEst_ingreso(resultSet.getInt(5));
				datos.setEst_estado(resultSet.getString(6));
				datos.setCom_nombre(resultSet.getString(7));
				datos.setCom_telefono(resultSet.getString(8));
				datos.setCom_correo(resultSet.getString(9));
				datos.setCom_ciudad(resultSet.getInt(10));
				datos.setCom_estado(resultSet.getString(11));
				
				
				listadatos.add(datos);
			}
		});
		return listadatos;
	}

	@Override
	public String ingresarNuevoEstaXComerciante(EstaXComerciante datos) throws SQLException {
String[] parameters = { 
				""+datos.getEst_com(),
				""+datos.getCom_est()
				
		};
		ProcedureUtil.executeUpdate("OL_PInsertarEstComerciante", parameters);
		return "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue ingresado De Manera Correcta\"}";
	}


	@Override
	public EstaXComerciante buscarEstaXComercianteXNombre(String dato) throws SQLException {
		EstaXComerciante datos = new EstaXComerciante();
		String[] parameters = {dato};
		ProcedureUtil.executeSelect("OL_PBuscarEstaXComercianteXNombre", parameters, resultSet -> {
			while (resultSet.next()) {
				
				datos.setEst_nombre(resultSet.getString(1));
				datos.setEst_telefono(resultSet.getString(2));
				datos.setEst_correo(resultSet.getString(3));
				datos.setEst_ciudad(resultSet.getInt(4));
				datos.setEst_ingreso(resultSet.getInt(5));
				datos.setEst_estado(resultSet.getString(6));
				datos.setCom_nombre(resultSet.getString(7));
				datos.setCom_telefono(resultSet.getString(8));
				datos.setCom_correo(resultSet.getString(9));
				datos.setCom_ciudad(resultSet.getInt(10));
				datos.setCom_estado(resultSet.getString(11));
				
			
			}
		});
		return datos;
	}

	@Override
	public EstaXComerciante buscarEstaXComercianteXID(String dato) throws SQLException {
		EstaXComerciante datos = new EstaXComerciante();
		String[] parameters = {dato};
		ProcedureUtil.executeSelect("OL_PBuscarEstaXComercianteXID", parameters, resultSet -> {
			while (resultSet.next()) {
				datos.setEst_com(resultSet.getInt(1));
				datos.setCom_est(resultSet.getInt(2));
				
			
			}
		});
		return datos;
	}

	@Override
	public String eliminarEstaXComerciante(String datos) throws SQLException {
		String[] parameters = { datos };
		log.error("codigo del EstaXComerciante " + datos );
		ProcedureUtil.executeUpdate("OL_PEliminarEstaXComerciante", parameters);
		return "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue eliminado De Manera Correcta\"}";
	}

}
