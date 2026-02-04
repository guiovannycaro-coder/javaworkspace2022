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

import com.gestion.application.implents.EstaXComercianteInterfaseImpl;
import com.gestion.domain.models.EstaXComerciante;
import com.gestion.domain.utils.ExceptionUtil;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

@RestController
@RequestMapping("/gestionol/AppAdmin/EstaXComerciante")
@Api(value = "Administracion de EstaXComerciante")
public class EstaXComercianteController {

	protected final Log log = LogFactory.getLog(this.getClass());

	protected final EstaXComercianteInterfaseImpl servicio = new EstaXComercianteInterfaseImpl();

	@GetMapping(value = "/listarEstaXComerciante")
	@ApiOperation(value = "Listado De EstaXComerciante", response = EstaXComerciante.class, notes = "Lista Los EstaXComerciante en el Sistema")
	@ApiResponses({ @ApiResponse(code = 200, message = "Se lista los  EstaXComerciante de manera correcta", response = EstaXComerciante.class),
			@ApiResponse(code = 400, message = "Bad Request.El EstaXComerciante Ingresado Esta Mal Digitado(String)", response = EstaXComerciante.class),
			@ApiResponse(code = 500, message = "Error del sistema inesperado", response = EstaXComerciante.class),
			@ApiResponse(code = 403, message = "Acceso denegado", response = EstaXComerciante.class),
			@ApiResponse(code = 401, message = "No existen Datos Asociados a Ese EstaXComerciante", response = EstaXComerciante.class),
			@ApiResponse(code = 404, message = "No existen Datos Asociados a Ese EstaXComerciante", response = EstaXComerciante.class), })
	public List<EstaXComerciante> listadoRoles() {
		try {
			
			return servicio.listadoDeEstaXComerciante();
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return Collections.emptyList();
		}
	}
	
	@GetMapping(value = "/crearEstaXComerciante")
	@ApiOperation(value = "Creacion De EstaXComerciante", response = EstaXComerciante.class, notes = "Se Crean Los EstaXComerciante en el Sistema")
	@ApiResponses({ @ApiResponse(code = 200, message = "Se Crea el EstaXComerciante   de manera correcta", response = EstaXComerciante.class),
			@ApiResponse(code = 400, message = "Bad Request.El EstaXComerciante Ingresado Esta Mal Digitado(String)", response = EstaXComerciante.class),
			@ApiResponse(code = 500, message = "Error del sistema inesperado", response = EstaXComerciante.class),
			@ApiResponse(code = 403, message = "Acceso denegado", response = EstaXComerciante.class),
			@ApiResponse(code = 401, message = "No existen Datos Asociados a Ese EstaXComerciante", response = EstaXComerciante.class),
			@ApiResponse(code = 404, message = "No existen Datos Asociados a Ese EstaXComerciante", response = EstaXComerciante.class), })
	@ApiImplicitParams({
			@ApiImplicitParam(name = "datos", required = true, paramType = "query", dataType = "String", value = "Datos del EstaXComerciante", defaultValue = "XXXX"), })
	public String crearRol(
			@ApiParam(name = "datos", value = "Recibe Objeto Establecimiento", required = true) @RequestBody EstaXComerciante datos) {
		try {
			
			return servicio.ingresarNuevoEstaXComerciante(datos);
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return null;
		}
	}
	
	
	
	@GetMapping(value = "/eliminarEstaXComerciante")
	@ApiOperation(value = "eliminar  EstaXComerciante", response = EstaXComerciante.class, notes = "eliminar los EstaXComerciante en el Sistema")
	@ApiResponses({ @ApiResponse(code = 200, message = "Se eliminar el EstaXComerciante   de manera correcta", response = EstaXComerciante.class),
			@ApiResponse(code = 400, message = "Bad Request.El EstaXComerciante Ingresado Esta Mal Digitado(String)", response = EstaXComerciante.class),
			@ApiResponse(code = 500, message = "Error del sistema inesperado", response = EstaXComerciante.class),
			@ApiResponse(code = 403, message = "Acceso denegado", response = EstaXComerciante.class),
			@ApiResponse(code = 401, message = "No existen Datos Asociados a Ese EstaXComerciante", response = EstaXComerciante.class),
			@ApiResponse(code = 404, message = "No existen Datos Asociados a Ese EstaXComerciante", response = EstaXComerciante.class), })
	@ApiImplicitParams({
			@ApiImplicitParam(name = "id", required = true, paramType = "query", dataType = "String", value = "ID del Establecimiento", defaultValue = "XXXX") })
	public String eliminarComerciantelID(
			@ApiParam(name = "id", value = "Recibe el id del Establecimiento", required = true) @RequestParam("id") String id) {
		try {
			
			return servicio.eliminarEstaXComerciante(id);
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return null;
		}
	}
	
	@GetMapping(value = "/buscarEstaXComerciantePorNombre")
	@ApiOperation(value = "buscar De EstablecEstaXComercianteimiento Por Nombre", response = EstaXComerciante.class, notes = "busca EstaXComerciante en el Sistema ")
	@ApiResponses({ @ApiResponse(code = 200, message = "Se Creo el EstaXComerciante   de manera correcta", response = EstaXComerciante.class),
			@ApiResponse(code = 400, message = "Bad Request.El EstaXComerciante Ingresado Esta Mal Digitado(String)", response = EstaXComerciante.class),
			@ApiResponse(code = 500, message = "Error del sistema inesperado", response = EstaXComerciante.class),
			@ApiResponse(code = 403, message = "Acceso denegado", response = EstaXComerciante.class),
			@ApiResponse(code = 401, message = "No existen Datos Asociados a Ese EstaXComerciante", response = EstaXComerciante.class),
			@ApiResponse(code = 404, message = "No existen Datos Asociados a Ese EstaXComerciante", response = EstaXComerciante.class), })
	@ApiImplicitParams({

			@ApiImplicitParam(name = "datos", required = true, paramType = "query", dataType = "String", value = "Nombre del Comerciante", defaultValue = "XXXX") })
	public EstaXComerciante buscarrolnombre(
			@ApiParam(name = "datos", value = "Recibe el nombre del Comerciante", required = true) @RequestParam("datos") String datos) {
		try {
			
			return servicio.buscarEstaXComercianteXNombre(datos);
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return null;
		}
	}
	
	
	@GetMapping(value = "/buscarEstaXComerciantePorId")
	@ApiOperation(value = "buscar  EstaXComerciante por Id", response = EstaXComerciante.class, notes = "busca los EstaXComerciante en el Sistema")
	@ApiResponses({ @ApiResponse(code = 200, message = "Se busco el EstaXComerciante   de manera correcta", response = EstaXComerciante.class),
			@ApiResponse(code = 400, message = "Bad Request.El EstaXComerciante Ingresado Esta Mal Digitado(String)", response = EstaXComerciante.class),
			@ApiResponse(code = 500, message = "Error del sistema inesperado", response = EstaXComerciante.class),
			@ApiResponse(code = 403, message = "Acceso denegado", response = EstaXComerciante.class),
			@ApiResponse(code = 401, message = "No existen Datos Asociados a Ese EstaXComerciante", response = EstaXComerciante.class),
			@ApiResponse(code = 404, message = "No existen Datos Asociados a Ese EstaXComerciante", response = EstaXComerciante.class), })
	@ApiImplicitParams({
			@ApiImplicitParam(name = "id", required = true, paramType = "query", dataType = "String", value = "ID del EstaXComerciante", defaultValue = "XXXX") })
	public EstaXComerciante buscarrolID(
			@ApiParam(name = "id", value = "Recibe el id del EstaXComerciante", required = true) @RequestParam("id") String id) {
		try {
			
			return servicio.buscarEstaXComercianteXID(id);
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return null;
		}
	}
	
	



}
