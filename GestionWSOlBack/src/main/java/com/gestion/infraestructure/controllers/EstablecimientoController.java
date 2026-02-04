package com.gestion.infraestructure.controllers;

import java.util.Collections;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


import com.gestion.application.implents.EstablecimientoInterfaceImpl;
import com.gestion.domain.models.Establecimiento;
import com.gestion.domain.utils.ExceptionUtil;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

@RestController
@RequestMapping("/gestionol/AppAdmin/Establecimiento")
@Api(value = "Administracion de Establecimiento")
public class EstablecimientoController {

	protected final Log log = LogFactory.getLog(this.getClass());

	protected final EstablecimientoInterfaceImpl servicio = new EstablecimientoInterfaceImpl();

	@GetMapping(value = "/listarEstablecimiento")
	@ApiOperation(value = "Listado De Establecimiento", response = Establecimiento.class, notes = "Lista Los Establecimiento en el Sistema")
	@ApiResponses({ @ApiResponse(code = 200, message = "Se lista los  Establecimiento de manera correcta", response = Establecimiento.class),
			@ApiResponse(code = 400, message = "Bad Request.El Establecimiento Ingresado Esta Mal Digitado(String)", response = Establecimiento.class),
			@ApiResponse(code = 500, message = "Error del sistema inesperado", response = Establecimiento.class),
			@ApiResponse(code = 403, message = "Acceso denegado", response = Establecimiento.class),
			@ApiResponse(code = 401, message = "No existen Datos Asociados a Ese Establecimiento", response = Establecimiento.class),
			@ApiResponse(code = 404, message = "No existen Datos Asociados a Ese Establecimiento", response = Establecimiento.class), })
	public List<Establecimiento> listadoRoles() {
		try {
			
			return servicio.listadoDeEstablecimiento();
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return Collections.emptyList();
		}
	}
	
	@GetMapping(value = "/crearEstablecimiento")
	@ApiOperation(value = "Creacion De Establecimiento", response = Establecimiento.class, notes = "Se Crean Los Establecimiento en el Sistema")
	@ApiResponses({ @ApiResponse(code = 200, message = "Se Crea el Establecimiento   de manera correcta", response = Establecimiento.class),
			@ApiResponse(code = 400, message = "Bad Request.El Establecimiento Ingresado Esta Mal Digitado(String)", response = Establecimiento.class),
			@ApiResponse(code = 500, message = "Error del sistema inesperado", response = Establecimiento.class),
			@ApiResponse(code = 403, message = "Acceso denegado", response = Establecimiento.class),
			@ApiResponse(code = 401, message = "No existen Datos Asociados a Ese Comerciantes", response = Establecimiento.class),
			@ApiResponse(code = 404, message = "No existen Datos Asociados a Ese Comerciantes", response = Establecimiento.class), })
	@ApiImplicitParams({
			@ApiImplicitParam(name = "datos", required = true, paramType = "query", dataType = "String", value = "Datos del Establecimiento", defaultValue = "XXXX"), })
	public String crearRol(
			@ApiParam(name = "datos", value = "Recibe Objeto Establecimiento", required = true) @RequestBody Establecimiento datos) {
		try {
			
			return servicio.ingresarNuevoEstablecimiento(datos);
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return null;
		}
	}
	
	@GetMapping(value = "/editarEstablecimiento")
	@ApiOperation(value = "edicion De Establecimiento", response = Establecimiento.class, notes = "edita los Establecimiento en el Sistema")
	@ApiResponses({ @ApiResponse(code = 200, message = "Se Creo el Establecimiento  de manera correcta", response = Establecimiento.class),
			@ApiResponse(code = 400, message = "Bad Request.El Establecimiento Ingresado Esta Mal Digitado(String)", response = Establecimiento.class),
			@ApiResponse(code = 500, message = "Error del sistema inesperado", response = Establecimiento.class),
			@ApiResponse(code = 403, message = "Acceso denegado", response = Establecimiento.class),
			@ApiResponse(code = 401, message = "No existen Datos Asociados a Ese Establecimiento", response = Establecimiento.class),
			@ApiResponse(code = 404, message = "No existen Datos Asociados a Ese Establecimiento", response = Establecimiento.class), })
	@ApiImplicitParams({
			
			@ApiImplicitParam(name = "datos", required = true, paramType = "query", dataType = "String", value = "Editar Establecimiento", defaultValue = "XXXX") })
	public String editarRol(

			@ApiParam(name = "datos", value = "Recibe los datos del Establecimiento", required = true) @RequestBody Establecimiento datos) {
		try {
			
			return servicio.editarEstablecimiento(datos);
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return null;
		}
	}
	
	
	@GetMapping(value = "/eliminarEstablecimiento")
	@ApiOperation(value = "eliminar  Establecimiento", response = Establecimiento.class, notes = "eliminar los Establecimiento en el Sistema")
	@ApiResponses({ @ApiResponse(code = 200, message = "Se eliminar el Establecimiento   de manera correcta", response = Establecimiento.class),
			@ApiResponse(code = 400, message = "Bad Request.El Establecimiento Ingresado Esta Mal Digitado(String)", response = Establecimiento.class),
			@ApiResponse(code = 500, message = "Error del sistema inesperado", response = Establecimiento.class),
			@ApiResponse(code = 403, message = "Acceso denegado", response = Establecimiento.class),
			@ApiResponse(code = 401, message = "No existen Datos Asociados a Ese Establecimiento", response = Establecimiento.class),
			@ApiResponse(code = 404, message = "No existen Datos Asociados a Ese Establecimiento", response = Establecimiento.class), })
	@ApiImplicitParams({
			@ApiImplicitParam(name = "id", required = true, paramType = "query", dataType = "String", value = "ID del Establecimiento", defaultValue = "XXXX") })
	public String eliminarComerciantelID(
			@ApiParam(name = "id", value = "Recibe el id del Establecimiento", required = true) @RequestParam("id") String id) {
		try {
			
			return servicio.eliminarEstablecimiento(id);
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return null;
		}
	}
	
	@GetMapping(value = "/buscarEstablecimientoPorNombre")
	@ApiOperation(value = "buscar De Establecimiento Por Nombre", response = Establecimiento.class, notes = "busca Establecimiento en el Sistema ")
	@ApiResponses({ @ApiResponse(code = 200, message = "Se Creo el Establecimiento   de manera correcta", response = Establecimiento.class),
			@ApiResponse(code = 400, message = "Bad Request.El Establecimiento Ingresado Esta Mal Digitado(String)", response = Establecimiento.class),
			@ApiResponse(code = 500, message = "Error del sistema inesperado", response = Establecimiento.class),
			@ApiResponse(code = 403, message = "Acceso denegado", response = Establecimiento.class),
			@ApiResponse(code = 401, message = "No existen Datos Asociados a Ese Establecimiento", response = Establecimiento.class),
			@ApiResponse(code = 404, message = "No existen Datos Asociados a Ese Establecimiento", response = Establecimiento.class), })
	@ApiImplicitParams({

			@ApiImplicitParam(name = "datos", required = true, paramType = "query", dataType = "String", value = "Nombre del Establecimiento", defaultValue = "XXXX") })
	public Establecimiento buscarrolnombre(
			@ApiParam(name = "datos", value = "Recibe el nombre del Establecimiento", required = true) @RequestParam("datos") String datos) {
		try {
			
			return servicio.buscarEstablecimientoXNombre(datos);
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return null;
		}
	}
	
	
	@GetMapping(value = "/buscarEstablecimientoPorId")
	@ApiOperation(value = "buscar  Establecimiento por Id", response = Establecimiento.class, notes = "busca los Comerciantes en el Sistema")
	@ApiResponses({ @ApiResponse(code = 200, message = "Se busco el Establecimiento   de manera correcta", response = Establecimiento.class),
			@ApiResponse(code = 400, message = "Bad Request.El Establecimiento Ingresado Esta Mal Digitado(String)", response = Establecimiento.class),
			@ApiResponse(code = 500, message = "Error del sistema inesperado", response = Establecimiento.class),
			@ApiResponse(code = 403, message = "Acceso denegado", response = Establecimiento.class),
			@ApiResponse(code = 401, message = "No existen Datos Asociados a Ese Establecimiento", response = Establecimiento.class),
			@ApiResponse(code = 404, message = "No existen Datos Asociados a Ese Establecimiento", response = Establecimiento.class), })
	@ApiImplicitParams({
			@ApiImplicitParam(name = "id", required = true, paramType = "query", dataType = "String", value = "ID del Establecimiento", defaultValue = "XXXX") })
	public Establecimiento buscarrolID(
			@ApiParam(name = "id", value = "Recibe el id del Establecimiento", required = true) @RequestParam("id") String id) {
		try {
			
			return servicio.buscarEstablecimientoXID(id);
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return null;
		}
	}
	
	


}
