package com.tcc.gestion_logistica.service;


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

import com.tcc.gestion_logistica.dao.GestionUsuariosDao;
import com.tcc.gestion_logistica.model.Login;
import com.tcc.gestion_logistica.model.Usuarios;
import com.tcc.gestion_logistica.util.ExceptionUtil;

@RestController
@CrossOrigin(origins = {"http://localhost:4200/"} )
@RequestMapping("/tcc/gestion/GestionUsuarios")
public class ServicioWebGestionUsuarios {

	protected final Log log = LogFactory.getLog(this.getClass());
	@CrossOrigin(origins = {"http://localhost:4200/"} )
	@PostMapping(value = "/validarUsuarios"
		)
	public boolean validarUsuarios(
			@RequestBody Login logi
			) {
		try {
			GestionUsuariosDao gestionUsuarios = new GestionUsuariosDao();
			System.err.println("consulta1 " + logi.getPassword());
			return gestionUsuarios.validarUsuarios(logi.getUsername(),logi.getPassword());
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return false;
		}
	}
	
	
	

	@CrossOrigin(origins = {"http://localhost:4200/"} )
	@PostMapping(value = "/cambiarContrasena")
	public String cambiarContrasena(
			@RequestParam(value = "usuusuario") String usuusuario,
			@RequestParam(value = "usucontrasena") String usucontrasena
			) {
		try {
			GestionUsuariosDao gestionUsuarios = new GestionUsuariosDao();
			return gestionUsuarios.cambiarContrasena(usuusuario, usucontrasena);
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return "error";
		}
	}
	
	@CrossOrigin(origins = {"http://localhost:4200/"} )
	@PostMapping(value = "/recordarContrasena")
	public String recordarContrasena(
			@RequestParam(value = "usuusuario") String usuusuario
			) {
		try {
			GestionUsuariosDao gestionUsuarios = new GestionUsuariosDao();
			return gestionUsuarios.recordarContrasena(usuusuario);
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return "{\"codigo\":\"500\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro ingresado no existe \"}";
		}
	}
	
	@CrossOrigin(origins = {"http://localhost:4200/"} )
	@PostMapping(value = "/obtenerPerfil")
	public String getPerfil(
			@RequestParam(value = "usuusuario") String usuusuario
			) {
		try {
			GestionUsuariosDao gestionUsuarios = new GestionUsuariosDao();
			return gestionUsuarios.getPerfil(usuusuario);
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return "{\"codigo\":\"500\",\"mensaje\":\"Mensaje Informativo\",\"descripcion\":\"El registro ingresado no existe \"}";
		}
	}
	
	
}
