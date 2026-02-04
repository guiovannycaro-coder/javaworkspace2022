package com.gestion_ventas.interfases;

public interface GestionSeguridadInterface {

	boolean validarUsuarios(String useremail,String password)   throws Exception;
	
	String cambiarContrasena(String usuario, String clave)  throws Exception;
	
	String recordarContrasena(String usuario)  throws Exception;
	
	String getPerfil(String usuario) throws Exception;
}
