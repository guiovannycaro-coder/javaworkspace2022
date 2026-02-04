package com.gestion.application.implents;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.gestion.application.Interfases.RolesInterfases;
import com.gestion.domain.models.Roles;
import com.gestion.domain.utils.ProcedureUtil;


public class RolesInterfasesImpl implements RolesInterfases{

	protected final Log log = LogFactory.getLog(this.getClass());

	
	
	@Override
	public List<Roles> listadoDeRoles() throws SQLException {
		ArrayList<Roles> listaroles = new ArrayList<>();
		String[] parameters = {};
		ProcedureUtil.executeSelect("OL_PListarRoles", parameters, resultSet -> {
			while (resultSet.next()) {
				Roles datosRol = new Roles();
				datosRol.setRol_ID(resultSet.getInt(1));
				datosRol.setRol_NOMBRE(resultSet.getString(2));
				datosRol.setRol_ESTADO(resultSet.getString(3));
				listaroles.add(datosRol);
			}
		});
		return listaroles;
	}

	@Override
	public String ingresarNuevoRol(String nombre) throws SQLException {
		String estado = "ACTIVO";
		String[] parameters = { nombre, estado };
		ProcedureUtil.executeUpdate("OL_PInsertarRol", parameters);
		return "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue ingresado De Manera Correcta\"}";
	}

	@Override
	public String editarRol(String idrol, String estado, String nombre) throws SQLException {
		String[] parameters = { idrol, estado, nombre };
		log.error("codigo del rol " + idrol + " nuevo estado " + estado + " nombre rol " + nombre);
		ProcedureUtil.executeUpdate("OL_PEditarRol", parameters);
		return "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue editado De Manera Correcta\"}";
	}



	@Override
    public Roles buscarRolXNombre(String nombreRol) throws SQLException {
		Roles datosRoles = new Roles();
		String[] parameters = { nombreRol };
		ProcedureUtil.executeSelect("OL_PBuscarRolNombre", parameters, resultSet -> {
			while (resultSet.next()) {
				datosRoles.setRol_ID(resultSet.getInt(1));
				datosRoles.setRol_NOMBRE(resultSet.getString(2));
				datosRoles.setRol_ESTADO(resultSet.getString(3));
			}
		});
		return datosRoles;
	}
	
	@Override
    public Roles buscarRolXID(String nombreid) throws SQLException {
		Roles datosRoles = new Roles();
		String[] parameters = { nombreid };
		ProcedureUtil.executeSelect("OL_PBuscarRolById", parameters, resultSet -> {
			while (resultSet.next()) {
				datosRoles.setRol_ID(resultSet.getInt(1));
				datosRoles.setRol_NOMBRE(resultSet.getString(2));
				datosRoles.setRol_ESTADO(resultSet.getString(3));
			}
		});
		return datosRoles;
	}
	
	
	
	
	@Override
	public String eliminarRol(String idrol) throws SQLException {
		String[] parameters = { idrol };
		log.error("codigo del rol " + idrol );
		ProcedureUtil.executeUpdate("OL_PEliminarRol", parameters);
		return "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue eliminado De Manera Correcta\"}";
	}
	
	
	@Override
	public String asociarRol(String idUsuario, String idRol) throws SQLException {
		
		log.error("id usuario" + idUsuario);
		String[] parameters = { idUsuario, idRol };
		log.error("id rol " + idRol + " id usuario " + idUsuario);
		ProcedureUtil.executeUpdate("OL_PAsociarRol", parameters);
		return "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue Asociado De Manera\"}";
	}

	@Override
	public String desasociarRol(String user, String rol) throws SQLException {
		String[] parameters = { user, rol };
		ProcedureUtil.executeUpdate("OL_PDesaAsociarRol", parameters);
		return "{\"codigo\":\"200\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro fue DesAsociado De Manera\"}";
	}

	@Override
	public List<Roles> obtenerRolUsuario(String user) throws SQLException {
		log.error("todos usuario a consultar rol " + user);
		List<Roles> listaRol = new ArrayList<>();
		String[] parameters = { user };
		ProcedureUtil.executeSelect("OL_PObtenerTodosRolUsuario", parameters, resultSet -> {
			while (resultSet.next()) {
				Roles datosRol = new Roles();
		
				datosRol.setRol_ID(resultSet.getInt(1));
				datosRol.setRol_NOMBRE(resultSet.getString(2));
				datosRol.setRol_ESTADO(resultSet.getString(3));
	
				listaRol.add(datosRol);
			}
		});
		return listaRol;
	}

}
