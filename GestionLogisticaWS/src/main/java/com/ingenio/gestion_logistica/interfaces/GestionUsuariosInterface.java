package com.ingenio.gestion_logistica.interfaces;

import com.ingenio.gestion_logistica.model.Login;
import com.ingenio.gestion_logistica.model.Usuarios;

public interface GestionUsuariosInterface {
	boolean validarUsuarios(Login login)   throws Exception;
	
	String cambiarContrasena(String usuario, String clave)  throws Exception;
	
	String recordarContrasena(String usuario)  throws Exception;
	
	String getPerfil(String usuario) throws Exception;

}
