package com.gestion.infraestructure.controllers;



import java.sql.SQLException;
import java.util.Collections;
import java.util.List;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.gestion.application.implents.RolesInterfasesImpl;
import com.gestion.application.implents.UsuariosInterfaceImpl;
import com.gestion.domain.models.Usuarios;
import com.gestion.domain.utils.ExceptionUtil;
import com.gestion.domain.utils.ProcedureUtil;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

@RestController
@RequestMapping("/gestionol/AppAdmin/Usuarios")
@Api(value = "Administracion de Usuario")
public class UsuariosController {
	protected final Log log = LogFactory.getLog(this.getClass());
	 private final UsuariosInterfaceImpl servicio = new UsuariosInterfaceImpl();
	 private final RolesInterfasesImpl servicioRoles = new RolesInterfasesImpl();
	@GetMapping(value = "/listarUsuarios")
	@ApiOperation(value = "Listado De Usuarios", response = Usuarios.class, notes = "Lista Los Usuarios en el Sistema")
	@ApiResponses({
			@ApiResponse(code = 200, message = "Se Creo el Usuario   de manera correcta", response = Usuarios.class),
			@ApiResponse(code = 400, message = "Bad Request.El Usuario Ingresado Esta Mal Digitado(String)", response = Usuarios.class),
			@ApiResponse(code = 500, message = "Error del sistema inesperado", response = Usuarios.class),
			@ApiResponse(code = 403, message = "Acceso denegado", response = Usuarios.class),
			@ApiResponse(code = 401, message = "No existen Datos Asociados a Ese Usuario", response = Usuarios.class),
			@ApiResponse(code = 404, message = "No existen Datos Asociados a Ese Usuario", response = Usuarios.class), })
	public List<Usuarios> listadoUsuario() {
		try {
			
			return servicio.devolverTodas();
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return Collections.emptyList();
		}
	}
	
	@PostMapping(value = "/crearUsuario")
	@ApiOperation(value = "Creacion De Usuarios", response = Usuarios.class, notes = "Se Crean Los Usuarios en el Sistema")
	@ApiResponses({ @ApiResponse(code = 200, message = "Se Creo el Rol   de manera correcta", response = Usuarios.class),
			@ApiResponse(code = 400, message = "Bad Request.El Rol Ingresado Esta Mal Digitado(String)", response = Usuarios.class),
			@ApiResponse(code = 500, message = "Error del sistema inesperado", response = Usuarios.class),
			@ApiResponse(code = 403, message = "Acceso denegado", response = Usuarios.class),
			@ApiResponse(code = 401, message = "No existen Datos Asociados a Ese Rol", response = Usuarios.class),
			@ApiResponse(code = 404, message = "No existen Datos Asociados a Ese Rol", response = Usuarios.class), })
	@ApiImplicitParams({
			@ApiImplicitParam(name = "datos", required = true, paramType = "query", dataType = "String", value = "Objeto Usuario", defaultValue = "XXXX"), })
	public String crearUsuario(
			@ApiParam(name = "nombre", value = "Recibe el objeto", required = true) @RequestBody Usuarios datos) {
		try {
			
			return servicio.agregarUsuarios(datos);
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return null;
		}
	}

	@PostMapping(value = "/editarUsuario")
	@ApiOperation(value = "Creacion De Usuarios", response = Usuarios.class, notes = "Se Crean Los Usuarios en el Sistema")
	@ApiResponses({ @ApiResponse(code = 200, message = "Se Creo el Rol   de manera correcta", response = Usuarios.class),
			@ApiResponse(code = 400, message = "Bad Request.El Rol Ingresado Esta Mal Digitado(String)", response = Usuarios.class),
			@ApiResponse(code = 500, message = "Error del sistema inesperado", response = Usuarios.class),
			@ApiResponse(code = 403, message = "Acceso denegado", response = Usuarios.class),
			@ApiResponse(code = 401, message = "No existen Datos Asociados a Ese Usuario", response = Usuarios.class),
			@ApiResponse(code = 404, message = "No existen Datos Asociados a Ese Usuario", response = Usuarios.class), })
	@ApiImplicitParams({
			@ApiImplicitParam(name = "datos", required = true, paramType = "query", dataType = "String", value = "Objeto Usuario", defaultValue = "XXXX"), })
	public String editarUsuario(
			@ApiParam(name = "datos", value = "Recibe el objeto", required = true) @RequestBody Usuarios datos) {
		try {
			
			return servicio.actualizarUsuarios(datos);
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return null;
		}
	}
	
	@GetMapping(value = "/buscarUsuariosById")
	@ApiOperation(value = "Creacion De Roles", response = Usuarios.class, notes = "Se Crean Los Roles en el Sistema")
	@ApiResponses({ @ApiResponse(code = 200, message = "Se Creo el Rol   de manera correcta", response = Usuarios.class),
			@ApiResponse(code = 400, message = "Bad Request.El Rol Ingresado Esta Mal Digitado(String)", response = Usuarios.class),
			@ApiResponse(code = 500, message = "Error del sistema inesperado", response = Usuarios.class),
			@ApiResponse(code = 403, message = "Acceso denegado", response = Usuarios.class),
			@ApiResponse(code = 401, message = "No existen Datos Asociados a Ese Usuarios", response = Usuarios.class),
			@ApiResponse(code = 404, message = "No existen Datos Asociados a Ese Usuarios", response = Usuarios.class), })
	@ApiImplicitParams({
			@ApiImplicitParam(name = "id", required = true, paramType = "query", dataType = "String", value = "Nombre del id", defaultValue = "XXXX"), })
	public Usuarios buscarUsuariosById(
			@ApiParam(name = "id", value = "Recibe el nombre del usuario", required = true) @RequestParam("id") String id) {
		try {
		
			return servicio.buscarUsuariosById(id);
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return null;
		}
	}
	
	
	@GetMapping(value = "/buscarUsuariosByNombre")
	@ApiOperation(value = "Creacion De Roles", response = Usuarios.class, notes = "Se Crean Los Roles en el Sistema")
	@ApiResponses({ @ApiResponse(code = 200, message = "Se Creo el Rol   de manera correcta", response = Usuarios.class),
			@ApiResponse(code = 400, message = "Bad Request.El Rol Ingresado Esta Mal Digitado(String)", response = Usuarios.class),
			@ApiResponse(code = 500, message = "Error del sistema inesperado", response = Usuarios.class),
			@ApiResponse(code = 403, message = "Acceso denegado", response = Usuarios.class),
			@ApiResponse(code = 401, message = "No existen Datos Asociados a Ese Usuarios", response = Usuarios.class),
			@ApiResponse(code = 404, message = "No existen Datos Asociados a Ese Usuarios", response = Usuarios.class), })
	@ApiImplicitParams({
			@ApiImplicitParam(name = "id", required = true, paramType = "query", dataType = "String", value = "Nombre del id", defaultValue = "XXXX"), })
	public List<Usuarios> buscarUsuariosByNombre(
			@ApiParam(name = "datos", value = "Recibe el objeto usuario", required = true) @RequestBody Usuarios datos) {
		try {
		
			return servicio.buscarUsuariosNombre(datos);
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return null;
		}
	}

	
	@GetMapping(value = "/buscarUsuariosByUsuario")
	@ApiOperation(value = "Creacion De Roles", response = Usuarios.class, notes = "Se busca el usuario por usuario")
	@ApiResponses({ @ApiResponse(code = 200, message = "Se Creo el Rol   de manera correcta", response = Usuarios.class),
			@ApiResponse(code = 400, message = "Bad Request.El Rol Ingresado Esta Mal Digitado(String)", response = Usuarios.class),
			@ApiResponse(code = 500, message = "Error del sistema inesperado", response = Usuarios.class),
			@ApiResponse(code = 403, message = "Acceso denegado", response = Usuarios.class),
			@ApiResponse(code = 401, message = "No existen Datos Asociados a Ese Usuarios", response = Usuarios.class),
			@ApiResponse(code = 404, message = "No existen Datos Asociados a Ese Usuarios", response = Usuarios.class), })
	@ApiImplicitParams({
			@ApiImplicitParam(name = "id", required = true, paramType = "query", dataType = "String", value = "Nombre del id", defaultValue = "XXXX"), })
	public Usuarios buscarUsuariosByUsuario(
			@ApiParam(name = "datos", value = "Recibe el idusuario usuario", required = true) @RequestParam("datos") String datos) {
		try {
		
			return servicio.buscarUsuarioPorUsuario(datos);
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return null;
		}
		
	}
	
	@GetMapping(value = "/asociarRol")
	@ApiOperation(value = "Asociacion de roles usuario", response = Usuarios.class, notes = "Se asocia Los Roles del usuario")
	@ApiResponses({ @ApiResponse(code = 200, message = "Se Creo el Rol   de manera correcta", response = Usuarios.class),
			@ApiResponse(code = 400, message = "Bad Request.El Rol Ingresado Esta Mal Digitado(String)", response = Usuarios.class),
			@ApiResponse(code = 500, message = "Error del sistema inesperado", response = Usuarios.class),
			@ApiResponse(code = 403, message = "Acceso denegado", response = Usuarios.class),
			@ApiResponse(code = 401, message = "No existen Datos Asociados a Ese Usuarios", response = Usuarios.class),
			@ApiResponse(code = 404, message = "No existen Datos Asociados a Ese Usuarios", response = Usuarios.class), })
	@ApiImplicitParams({
			@ApiImplicitParam(name = "usuario", required = true, paramType = "query", dataType = "String", value = "Nombre del usuario", defaultValue = "XXXX"),
			@ApiImplicitParam(name = "rol", required = true, paramType = "query", dataType = "String", value = "Nombre del rol", defaultValue = "XXXX"),})
	public String asociarRoles(
			@ApiParam(name = "usuario", value = "Recibe el idusuario usuario", required = true) @RequestParam("usuario") String usuario,
			@ApiParam(name = "rol", value = "Recibe el idrol rol", required = true) @RequestParam("rol") String rol) {
		try {
		
			return servicioRoles.asociarRol(usuario,rol);
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return null;
		}
		
	}
	
	
	@GetMapping(value = "/desasociarRol")
	@ApiOperation(value = "Desasociacion de roles usuario", response = Usuarios.class, notes = "Se desasocia Los Roles del usuario")
	@ApiResponses({ @ApiResponse(code = 200, message = "Se Creo el Rol   de manera correcta", response = Usuarios.class),
			@ApiResponse(code = 400, message = "Bad Request.El Rol Ingresado Esta Mal Digitado(String)", response = Usuarios.class),
			@ApiResponse(code = 500, message = "Error del sistema inesperado", response = Usuarios.class),
			@ApiResponse(code = 403, message = "Acceso denegado", response = Usuarios.class),
			@ApiResponse(code = 401, message = "No existen Datos Asociados a Ese Usuarios", response = Usuarios.class),
			@ApiResponse(code = 404, message = "No existen Datos Asociados a Ese Usuarios", response = Usuarios.class), })
	@ApiImplicitParams({
			@ApiImplicitParam(name = "usuario", required = true, paramType = "query", dataType = "String", value = "Nombre del usuario", defaultValue = "XXXX"),
			@ApiImplicitParam(name = "rol", required = true, paramType = "query", dataType = "String", value = "Nombre del rol", defaultValue = "XXXX"),})
	public String desasociarRols(
			@ApiParam(name = "usuario", value = "Recibe el idusuario usuario", required = true) @RequestParam("usuario") String usuario,
			@ApiParam(name = "rol", value = "Recibe el idrol rol", required = true) @RequestParam("rol") String rol) {
		try {
		
			return servicioRoles.desasociarRol(usuario,rol);
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return null;
		}
		
	}
	
}
