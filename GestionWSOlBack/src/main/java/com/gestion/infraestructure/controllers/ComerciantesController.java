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

import com.gestion.application.implents.ComerciantesInterfaceImpl;
import com.gestion.domain.models.Comerciantes;
import com.gestion.domain.utils.ExceptionUtil;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

@RestController
@RequestMapping("/gestionol/AppAdmin/Comerciantes")
@Api(value = "Administracion de Comerciantes")
public class ComerciantesController {

    protected final Log log = LogFactory.getLog(this.getClass());
	
	protected final ComerciantesInterfaceImpl servicio = new ComerciantesInterfaceImpl();
	
	@GetMapping(value = "/listarComerciantes")
	@ApiOperation(value = "Listado De Comerciantes", response = Comerciantes.class, notes = "Lista Los Comerciantes en el Sistema")
	@ApiResponses({ @ApiResponse(code = 200, message = "Se lista los   de manera correcta", response = Comerciantes.class),
			@ApiResponse(code = 400, message = "Bad Request.El Rol Ingresado Esta Mal Digitado(String)", response = Comerciantes.class),
			@ApiResponse(code = 500, message = "Error del sistema inesperado", response = Comerciantes.class),
			@ApiResponse(code = 403, message = "Acceso denegado", response = Comerciantes.class),
			@ApiResponse(code = 401, message = "No existen Datos Asociados a Ese Comerciantes", response = Comerciantes.class),
			@ApiResponse(code = 404, message = "No existen Datos Asociados a Ese Comerciantes", response = Comerciantes.class), })
	public List<Comerciantes> listadoComerciantes() {
		try {
			
			return servicio.listadoDeComerciantes();
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return Collections.emptyList();
		}
	}
	
	@GetMapping(value = "/crearComerciantes")
	@ApiOperation(value = "Creacion De Comerciantes", response = Comerciantes.class, notes = "Se Crean Los Comerciantes en el Sistema")
	@ApiResponses({ @ApiResponse(code = 200, message = "Se Crea el Comerciantes   de manera correcta", response = Comerciantes.class),
			@ApiResponse(code = 400, message = "Bad Request.El Comerciantes Ingresado Esta Mal Digitado(String)", response = Comerciantes.class),
			@ApiResponse(code = 500, message = "Error del sistema inesperado", response = Comerciantes.class),
			@ApiResponse(code = 403, message = "Acceso denegado", response = Comerciantes.class),
			@ApiResponse(code = 401, message = "No existen Datos Asociados a Ese Comerciantes", response = Comerciantes.class),
			@ApiResponse(code = 404, message = "No existen Datos Asociados a Ese Comerciantes", response = Comerciantes.class), })
	@ApiImplicitParams({
			@ApiImplicitParam(name = "datos", required = true, paramType = "query", dataType = "String", value = "Datos del Comerciante", defaultValue = "XXXX"), })
	public String crearRol(
			@ApiParam(name = "datos", value = "Recibe Objeto Comerciante", required = true) @RequestBody Comerciantes datos) {
		try {
			
			return servicio.ingresarNuevoComerciantes(datos);
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return null;
		}
	}
	
	@GetMapping(value = "/editarComerciantes")
	@ApiOperation(value = "edicion De Comerciantes", response = Comerciantes.class, notes = "edita los Comerciantes en el Sistema")
	@ApiResponses({ @ApiResponse(code = 200, message = "Se Creo el Comerciantes  de manera correcta", response = Comerciantes.class),
			@ApiResponse(code = 400, message = "Bad Request.El Comerciantes Ingresado Esta Mal Digitado(String)", response = Comerciantes.class),
			@ApiResponse(code = 500, message = "Error del sistema inesperado", response = Comerciantes.class),
			@ApiResponse(code = 403, message = "Acceso denegado", response = Comerciantes.class),
			@ApiResponse(code = 401, message = "No existen Datos Asociados a Ese Comerciantes", response = Comerciantes.class),
			@ApiResponse(code = 404, message = "No existen Datos Asociados a Ese Comerciantes", response = Comerciantes.class), })
	@ApiImplicitParams({
			
			@ApiImplicitParam(name = "datos", required = true, paramType = "query", dataType = "String", value = "Editar Comerciante", defaultValue = "XXXX") })
	public String editarRol(

			@ApiParam(name = "datos", value = "Recibe los datos del comerciante", required = true) @RequestBody Comerciantes datos) {
		try {
			
			return servicio.editarComerciantes(datos);
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return null;
		}
	}
	
	
	@GetMapping(value = "/eliminarComerciantes")
	@ApiOperation(value = "eliminar  Comerciantes", response = Comerciantes.class, notes = "eliminar los Comerciantes en el Sistema")
	@ApiResponses({ @ApiResponse(code = 200, message = "Se eliminar el Comerciantes   de manera correcta", response = Comerciantes.class),
			@ApiResponse(code = 400, message = "Bad Request.El Comerciantes Ingresado Esta Mal Digitado(String)", response = Comerciantes.class),
			@ApiResponse(code = 500, message = "Error del sistema inesperado", response = Comerciantes.class),
			@ApiResponse(code = 403, message = "Acceso denegado", response = Comerciantes.class),
			@ApiResponse(code = 401, message = "No existen Datos Asociados a Ese Comerciantes", response = Comerciantes.class),
			@ApiResponse(code = 404, message = "No existen Datos Asociados a Ese Comerciantes", response = Comerciantes.class), })
	@ApiImplicitParams({
			@ApiImplicitParam(name = "id", required = true, paramType = "query", dataType = "String", value = "ID del Comerciante", defaultValue = "XXXX") })
	public String eliminarComerciantelID(
			@ApiParam(name = "id", value = "Recibe el id del Comerciante", required = true) @RequestParam("id") String id) {
		try {
			
			return servicio.eliminarComerciantes(id);
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return null;
		}
	}
	
	@GetMapping(value = "/buscarComerciantesPorNombre")
	@ApiOperation(value = "buscar De Comerciantes Por Nombre", response = Comerciantes.class, notes = "busca Comerciantes en el Sistema ")
	@ApiResponses({ @ApiResponse(code = 200, message = "Se Creo el Comerciantes   de manera correcta", response = Comerciantes.class),
			@ApiResponse(code = 400, message = "Bad Request.El Comerciantes Ingresado Esta Mal Digitado(String)", response = Comerciantes.class),
			@ApiResponse(code = 500, message = "Error del sistema inesperado", response = Comerciantes.class),
			@ApiResponse(code = 403, message = "Acceso denegado", response = Comerciantes.class),
			@ApiResponse(code = 401, message = "No existen Datos Asociados a Ese Comerciantes", response = Comerciantes.class),
			@ApiResponse(code = 404, message = "No existen Datos Asociados a Ese Comerciantes", response = Comerciantes.class), })
	@ApiImplicitParams({

			@ApiImplicitParam(name = "datos", required = true, paramType = "query", dataType = "String", value = "Nombre del Comerciante", defaultValue = "XXXX") })
	public Comerciantes buscarrolnombre(
			@ApiParam(name = "datos", value = "Recibe el nombre del comerciante", required = true) @RequestParam("datos") String datos) {
		try {
			
			return servicio.buscarComerciantesXNombre(datos);
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return null;
		}
	}
	
	
	@GetMapping(value = "/buscarComerciantesPorId")
	@ApiOperation(value = "buscar  Comerciantes por Id", response = Comerciantes.class, notes = "busca los Comerciantes en el Sistema")
	@ApiResponses({ @ApiResponse(code = 200, message = "Se busco el Comerciantes   de manera correcta", response = Comerciantes.class),
			@ApiResponse(code = 400, message = "Bad Request.El Comerciantes Ingresado Esta Mal Digitado(String)", response = Comerciantes.class),
			@ApiResponse(code = 500, message = "Error del sistema inesperado", response = Comerciantes.class),
			@ApiResponse(code = 403, message = "Acceso denegado", response = Comerciantes.class),
			@ApiResponse(code = 401, message = "No existen Datos Asociados a Ese Comerciantes", response = Comerciantes.class),
			@ApiResponse(code = 404, message = "No existen Datos Asociados a Ese Comerciantes", response = Comerciantes.class), })
	@ApiImplicitParams({
			@ApiImplicitParam(name = "id", required = true, paramType = "query", dataType = "String", value = "ID del Comerciante", defaultValue = "XXXX") })
	public Comerciantes buscarrolID(
			@ApiParam(name = "id", value = "Recibe el id del Comerciante", required = true) @RequestParam("id") String id) {
		try {
			
			return servicio.buscarComerciantesXID(id);
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return null;
		}
	}
	
	
	
	
}
