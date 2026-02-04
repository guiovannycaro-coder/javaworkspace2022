package com.gestion.infraestructure.controllers;


import java.util.Collections;
import java.util.List;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.gestion.application.implents.RolesInterfasesImpl;
import com.gestion.domain.models.Roles;
import com.gestion.domain.utils.ExceptionUtil;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

@RestController
@RequestMapping("/gestionol/AppAdmin/Roles")
@Api(value = "Administracion de Roles")
public class RolesController {

	protected final Log log = LogFactory.getLog(this.getClass());
	
	protected final RolesInterfasesImpl servicio = new RolesInterfasesImpl();
	
	@GetMapping(value = "/listarRoles")
	@ApiOperation(value = "Listado De Roles", response = Roles.class, notes = "Lista Los Roles en el Sistema")
	@ApiResponses({ @ApiResponse(code = 200, message = "Se lista los   de manera correcta", response = Roles.class),
			@ApiResponse(code = 400, message = "Bad Request.El Rol Ingresado Esta Mal Digitado(String)", response = Roles.class),
			@ApiResponse(code = 500, message = "Error del sistema inesperado", response = Roles.class),
			@ApiResponse(code = 403, message = "Acceso denegado", response = Roles.class),
			@ApiResponse(code = 401, message = "No existen Datos Asociados a Ese Rol", response = Roles.class),
			@ApiResponse(code = 404, message = "No existen Datos Asociados a Ese Rol", response = Roles.class), })
	public List<Roles> listadoRoles() {
		try {
			
			return servicio.listadoDeRoles();
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return Collections.emptyList();
		}
	}
	
	@GetMapping(value = "/crearRol")
	@ApiOperation(value = "Creacion De Roles", response = Roles.class, notes = "Se Crean Los Roles en el Sistema")
	@ApiResponses({ @ApiResponse(code = 200, message = "Se Creo el Rol   de manera correcta", response = Roles.class),
			@ApiResponse(code = 400, message = "Bad Request.El Rol Ingresado Esta Mal Digitado(String)", response = Roles.class),
			@ApiResponse(code = 500, message = "Error del sistema inesperado", response = Roles.class),
			@ApiResponse(code = 403, message = "Acceso denegado", response = Roles.class),
			@ApiResponse(code = 401, message = "No existen Datos Asociados a Ese Rol", response = Roles.class),
			@ApiResponse(code = 404, message = "No existen Datos Asociados a Ese Rol", response = Roles.class), })
	@ApiImplicitParams({
			@ApiImplicitParam(name = "nombre", required = true, paramType = "query", dataType = "String", value = "Nombre del Rol", defaultValue = "XXXX"), })
	public String crearRol(
			@ApiParam(name = "nombre", value = "Recibe el nombre del usuario", required = true) @RequestParam("nombre") String nombre) {
		try {
			
			return servicio.ingresarNuevoRol(nombre);
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return null;
		}
	}
	
	@GetMapping(value = "/editarRol")
	@ApiOperation(value = "edicion De Roles", response = Roles.class, notes = "cambia de estado los Roles en el Sistema")
	@ApiResponses({ @ApiResponse(code = 200, message = "Se Creo el Rol   de manera correcta", response = Roles.class),
			@ApiResponse(code = 400, message = "Bad Request.El Rol Ingresado Esta Mal Digitado(String)", response = Roles.class),
			@ApiResponse(code = 500, message = "Error del sistema inesperado", response = Roles.class),
			@ApiResponse(code = 403, message = "Acceso denegado", response = Roles.class),
			@ApiResponse(code = 401, message = "No existen Datos Asociados a Ese Rol", response = Roles.class),
			@ApiResponse(code = 404, message = "No existen Datos Asociados a Ese Rol", response = Roles.class), })
	@ApiImplicitParams({
			@ApiImplicitParam(name = "idrol", required = true, paramType = "query", dataType = "String", value = "id del rol", defaultValue = "XXXX"),
			@ApiImplicitParam(name = "estado", required = true, paramType = "query", dataType = "String", value = "estado", defaultValue = "XXXX"),
			@ApiImplicitParam(name = "nombre", required = true, paramType = "query", dataType = "String", value = "Nombre del Rol", defaultValue = "XXXX") })
	public String editarRol(
			@ApiParam(name = "idrol", value = "Recibe el id del rol", required = true) @RequestParam("idrol") String idrol,
			@ApiParam(name = "estado", value = "Recibe el estado del rol", required = true) @RequestParam("estado") String estado,
			@ApiParam(name = "nombre", value = "Recibe el nombre del usuario", required = true) @RequestParam("nombre") String nombre) {
		try {
			
			return servicio.editarRol(idrol, estado, nombre);
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return null;
		}
	}
	
	
	@GetMapping(value = "/buscarRolPorNombre")
	@ApiOperation(value = "edicion De Roles", response = Roles.class, notes = "cambia de estado los Roles en el Sistema")
	@ApiResponses({ @ApiResponse(code = 200, message = "Se Creo el Rol   de manera correcta", response = Roles.class),
			@ApiResponse(code = 400, message = "Bad Request.El Rol Ingresado Esta Mal Digitado(String)", response = Roles.class),
			@ApiResponse(code = 500, message = "Error del sistema inesperado", response = Roles.class),
			@ApiResponse(code = 403, message = "Acceso denegado", response = Roles.class),
			@ApiResponse(code = 401, message = "No existen Datos Asociados a Ese Rol", response = Roles.class),
			@ApiResponse(code = 404, message = "No existen Datos Asociados a Ese Rol", response = Roles.class), })
	@ApiImplicitParams({
			@ApiImplicitParam(name = "idrol", required = true, paramType = "query", dataType = "String", value = "id del rol", defaultValue = "XXXX"),
			@ApiImplicitParam(name = "estado", required = true, paramType = "query", dataType = "String", value = "estado", defaultValue = "XXXX"),
			@ApiImplicitParam(name = "nombre", required = true, paramType = "query", dataType = "String", value = "Nombre del Rol", defaultValue = "XXXX") })
	public Roles buscarrolnombre(
			@ApiParam(name = "nombre", value = "Recibe el nombre del usuario", required = true) @RequestParam("nombre") String nombre) {
		try {
			
			return servicio.buscarRolXNombre(nombre);
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return null;
		}
	}
	
	
	@GetMapping(value = "/buscarRolPorId")
	@ApiOperation(value = "edicion De Roles", response = Roles.class, notes = "cambia de estado los Roles en el Sistema")
	@ApiResponses({ @ApiResponse(code = 200, message = "Se Creo el Rol   de manera correcta", response = Roles.class),
			@ApiResponse(code = 400, message = "Bad Request.El Rol Ingresado Esta Mal Digitado(String)", response = Roles.class),
			@ApiResponse(code = 500, message = "Error del sistema inesperado", response = Roles.class),
			@ApiResponse(code = 403, message = "Acceso denegado", response = Roles.class),
			@ApiResponse(code = 401, message = "No existen Datos Asociados a Ese Rol", response = Roles.class),
			@ApiResponse(code = 404, message = "No existen Datos Asociados a Ese Rol", response = Roles.class), })
	@ApiImplicitParams({
			@ApiImplicitParam(name = "idrol", required = true, paramType = "query", dataType = "String", value = "id del rol", defaultValue = "XXXX"),
			@ApiImplicitParam(name = "estado", required = true, paramType = "query", dataType = "String", value = "estado", defaultValue = "XXXX"),
			@ApiImplicitParam(name = "nombre", required = true, paramType = "query", dataType = "String", value = "Nombre del Rol", defaultValue = "XXXX") })
	public Roles buscarrolID(
			@ApiParam(name = "id", value = "Recibe el id del rol", required = true) @RequestParam("id") String id) {
		try {
			
			return servicio.buscarRolXID(id);
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return null;
		}
	}

	
}
