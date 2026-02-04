package com.gestion.application.implents;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.gestion.application.Interfases.EstableceminetoInterfases;
import com.gestion.domain.models.Establecimiento;

import com.gestion.domain.utils.ProcedureUtil;



public class EstablecimientoInterfaceImpl implements EstableceminetoInterfases{

	protected final Log log = LogFactory.getLog(this.getClass());

	@Override
	public List<Establecimiento> listadoDeEstablecimiento() throws SQLException {
		ArrayList<Establecimiento> listadatos = new ArrayList<>();
		String[] parameters = {};
		ProcedureUtil.executeSelect("OL_PListarEstablecimientos", parameters, resultSet -> {
			while (resultSet.next()) {
				Establecimiento datos = new Establecimiento();
				datos.setEst_id(resultSet.getInt(1));
				datos.setEst_nombre(resultSet.getString(2));
				datos.setEst_telefono(resultSet.getString(3));
				datos.setEst_correo(resultSet.getString(4));
				datos.setEst_ciudad(resultSet.getInt(5));
				datos.setEst_fechreg(resultSet.getString(6));
				datos.setEst_ingreso(resultSet.getInt(7));
				datos.setEst_estado(resultSet.getString(8));
				datos.setEst_fechact(resultSet.getString(9));
				datos.setEst_usuario(resultSet.getInt(10));
				listadatos.add(datos);
			}
		});
		return listadatos;
	}

	@Override
	public String ingresarNuevoEstablecimiento(Establecimiento datos) throws SQLException {
		
		String[] parameters = { 
				
				""+datos.getEst_id(),
				datos.getEst_nombre(),
				datos.getEst_telefono(),
				datos.getEst_correo(),
				""+datos.getEst_ciudad(),
				datos.getEst_fechreg(),
				""+datos.getEst_ingreso(),
				datos.getEst_estado(),
				datos.getEst_fechact(),
				""+datos.getEst_usuario()
				
		};
		ProcedureUtil.executeUpdate("OL_PInsertarEstablecimiento", parameters);
		return "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue ingresado De Manera Correcta\"}";
	}

	@Override
	public String editarEstablecimiento(Establecimiento datos) throws SQLException {
String[] parameters = { 
				
				""+datos.getEst_id(),
				datos.getEst_nombre(),
				datos.getEst_telefono(),
				datos.getEst_correo(),
				""+datos.getEst_ciudad(),
				datos.getEst_fechreg(),
				""+datos.getEst_ingreso(),
				datos.getEst_estado(),
				datos.getEst_fechact(),
				""+datos.getEst_usuario()
				
		};
		ProcedureUtil.executeUpdate("OL_PEditarEstablecimiento", parameters);
		return "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue editado De Manera Correcta\"}";
	}

	@Override
	public Establecimiento buscarEstablecimientoXNombre(String dato) throws SQLException {
		Establecimiento datos = new Establecimiento();
		String[] parameters = { dato };
		ProcedureUtil.executeSelect("OL_PBuscarEstablecimientoNombre", parameters, resultSet -> {
			while (resultSet.next()) {
				datos.setEst_id(resultSet.getInt(1));
				datos.setEst_nombre(resultSet.getString(2));
				datos.setEst_telefono(resultSet.getString(3));
				datos.setEst_correo(resultSet.getString(4));
				datos.setEst_ciudad(resultSet.getInt(5));
				datos.setEst_fechreg(resultSet.getString(6));
				datos.setEst_ingreso(resultSet.getInt(7));
				datos.setEst_estado(resultSet.getString(8));
				datos.setEst_fechact(resultSet.getString(9));
				datos.setEst_usuario(resultSet.getInt(10));
			}
		});
		return datos;
	}

	@Override
	public Establecimiento buscarEstablecimientoXID(String dato) throws SQLException {
		Establecimiento datos = new Establecimiento();
		String[] parameters = { dato };
		ProcedureUtil.executeSelect("OL_PBuscarEstablecimientoID", parameters, resultSet -> {
			while (resultSet.next()) {
				datos.setEst_id(resultSet.getInt(1));
				datos.setEst_nombre(resultSet.getString(2));
				datos.setEst_telefono(resultSet.getString(3));
				datos.setEst_correo(resultSet.getString(4));
				datos.setEst_ciudad(resultSet.getInt(5));
				datos.setEst_fechreg(resultSet.getString(6));
				datos.setEst_ingreso(resultSet.getInt(7));
				datos.setEst_estado(resultSet.getString(8));
				datos.setEst_fechact(resultSet.getString(9));
				datos.setEst_usuario(resultSet.getInt(10));
			}
		});
		return datos;
	}

	@Override
	public String eliminarEstablecimiento(String datos) throws SQLException {
		String[] parameters = { datos };
		log.error("codigo del ESTABLECIMIENTO " + datos );
		ProcedureUtil.executeUpdate("OL_PEliminarEstablecimiento", parameters);
		return "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue eliminado De Manera Correcta\"}";
	}

}
