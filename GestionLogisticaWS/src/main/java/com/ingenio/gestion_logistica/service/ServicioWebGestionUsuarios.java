package com.ingenio.gestion_logistica.service;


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
import com.ingenio.gestion_logistica.dao.GestionUsuariosDao;
import com.ingenio.gestion_logistica.model.Login;
import com.ingenio.gestion_logistica.model.Usuarios;
import com.ingenio.gestion_logistica.util.ExceptionUtil;

@RestController
@CrossOrigin(origins = {"http://localhost:4200/"} )
@RequestMapping("/getion/GestionUsuarios")
public class ServicioWebGestionUsuarios {

	protected final Log log = LogFactory.getLog(this.getClass());

	@CrossOrigin(origins = {"http://localhost:4200/"} )
	@PostMapping(value = "/validarUsuario" ,  consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE
		)
	public boolean validarUsuarios(
			@RequestBody Login login
			) {
		try {
			GestionUsuariosDao gestionUsuarios = new GestionUsuariosDao();
		
			return gestionUsuarios.validarUsuarios(login);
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
