package com.gestion.application.implents;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.gestion.application.Interfases.ComercianteInterfases;
import com.gestion.domain.models.Comerciantes;
import com.gestion.domain.utils.ProcedureUtil;

public class ComerciantesInterfaceImpl implements ComercianteInterfases{

	protected final Log log = LogFactory.getLog(this.getClass());
	
	@Override
	public List<Comerciantes> listadoDeComerciantes() throws SQLException {
		ArrayList<Comerciantes> listadatos = new ArrayList<>();
		String[] parameters = {};
		ProcedureUtil.executeSelect("OL_PListarComerciantes", parameters, resultSet -> {
			while (resultSet.next()) {
				Comerciantes datos = new Comerciantes();
				datos.setCom_id(resultSet.getInt(1));
				datos.setCom_nombre(resultSet.getString(2));
				datos.setCom_telefono(resultSet.getString(3));
				datos.setCom_correo(resultSet.getString(4));
				datos.setCom_ciudad(resultSet.getInt(5));
				datos.setCom_fechareg(resultSet.getString(6));
				datos.setCom_estado(resultSet.getString(7));
				datos.setCom_fechaact(resultSet.getString(8));
				datos.setCom_usuario(resultSet.getInt(9));

				listadatos.add(datos);
			}
		});
		return listadatos;
	}

	@Override
	public String ingresarNuevoComerciantes(Comerciantes datos) throws SQLException {
	String[] parameters = { 
				
			""+datos.getCom_id(),
			datos.getCom_nombre(),
			datos.getCom_telefono(),
			datos.getCom_correo(),
			""+datos.getCom_ciudad(),
			datos.getCom_fechareg(),
			datos.getCom_estado(),
			datos.getCom_fechaact(),
			""+datos.getCom_usuario()
		};
		ProcedureUtil.executeUpdate("OL_PInsertarComerciantes", parameters);
		return "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue ingresado De Manera Correcta\"}";
	}

	@Override
	public String editarComerciantes(Comerciantes datos) throws SQLException {
		String[] parameters = { 
				
				""+datos.getCom_id(),
				datos.getCom_nombre(),
				datos.getCom_telefono(),
				datos.getCom_correo(),
				""+datos.getCom_ciudad(),
				datos.getCom_fechareg(),
				datos.getCom_estado(),
				datos.getCom_fechaact(),
				""+datos.getCom_usuario()
			};
			ProcedureUtil.executeUpdate("OL_PEditarComerciantes", parameters);
			return "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue editado De Manera Correcta\"}";
	}

	@Override
	public Comerciantes buscarComerciantesXNombre(String dato) throws SQLException {
		Comerciantes datos = new Comerciantes();
		String[] parameters = { dato};
		ProcedureUtil.executeSelect("OL_PBuscarComerciantesXNombre", parameters, resultSet -> {
			while (resultSet.next()) {
				
				datos.setCom_id(resultSet.getInt(1));
				datos.setCom_nombre(resultSet.getString(2));
				datos.setCom_telefono(resultSet.getString(3));
				datos.setCom_correo(resultSet.getString(4));
				datos.setCom_ciudad(resultSet.getInt(5));
				datos.setCom_fechareg(resultSet.getString(6));
				datos.setCom_estado(resultSet.getString(7));
				datos.setCom_fechaact(resultSet.getString(8));
				datos.setCom_usuario(resultSet.getInt(9));

			}
		});
		return datos;
	}

	@Override
	public Comerciantes buscarComerciantesXID(String dato) throws SQLException {
		Comerciantes datos = new Comerciantes();
		String[] parameters = { dato};
		ProcedureUtil.executeSelect("OL_PBuscarComerciantesXID", parameters, resultSet -> {
			while (resultSet.next()) {
				
				datos.setCom_id(resultSet.getInt(1));
				datos.setCom_nombre(resultSet.getString(2));
				datos.setCom_telefono(resultSet.getString(3));
				datos.setCom_correo(resultSet.getString(4));
				datos.setCom_ciudad(resultSet.getInt(5));
				datos.setCom_fechareg(resultSet.getString(6));
				datos.setCom_estado(resultSet.getString(7));
				datos.setCom_fechaact(resultSet.getString(8));
				datos.setCom_usuario(resultSet.getInt(9));

			}
		});
		return datos;
	}

	@Override
	public String eliminarComerciantes(String datos) throws SQLException {
		String[] parameters = { datos };
		log.error("codigo del Comerciantes" + datos );
		ProcedureUtil.executeUpdate("OL_PEliminarComerciantes", parameters);
		return "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue eliminado De Manera Correcta\"}";
	}

}
