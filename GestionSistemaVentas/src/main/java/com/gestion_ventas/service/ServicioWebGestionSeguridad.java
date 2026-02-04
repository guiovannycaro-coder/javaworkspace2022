package com.gestion_ventas.service;


import java.util.Collections;
import java.util.List;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gestion_ventas.dao.GestionSeguridadDao;
import com.gestion_ventas.model.Usuarios;
import com.gestion_ventas.util.ExceptionUtil;


@RestController
@CrossOrigin(origins = {"http://localhost:4200/"} )
@RequestMapping("/getion/GestionSeguridad")
public class ServicioWebGestionSeguridad {

	protected final Log log = LogFactory.getLog(this.getClass());
	GestionSeguridadDao gestionUsuarios = new GestionSeguridadDao();
	@GetMapping(value = "/validarUsuario"
		)
	public boolean validarUsuarios(
			@RequestParam("useremail") String useremail,
			@RequestParam("password") String password
			
			) {
		try {
		
			System.err.println("consulta1 " + password);
			return gestionUsuarios.validarUsuarios(useremail,password);
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return false;
		}
	}
	
	
	@PostMapping(value = "/cambiarContrasena")
	public String cambiarContrasena(
			@RequestParam(value = "usuusuario") String usuusuario,
			@RequestParam(value = "usucontrasena") String usucontrasena
			) {
		try {
		
			return gestionUsuarios.cambiarContrasena(usuusuario, usucontrasena);
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return "error";
		}
	}
	
	@PostMapping(value = "/recordarContrasena")
	public String recordarContrasena(
			@RequestParam(value = "usuusuario") String usuusuario
			) {
		try {
			
			return gestionUsuarios.recordarContrasena(usuusuario);
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return "{\"codigo\":\"500\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro ingresado no existe \"}";
		}
	}
	
	@PostMapping(value = "/obtenerPerfil")
	public String getPerfil(
			@RequestParam(value = "usuusuario") String usuusuario
			) {
		try {
			return gestionUsuarios.getPerfil(usuusuario);
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return "{\"codigo\":\"500\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro ingresado no existe \"}";
		}
	}
	
}
