package com.gestion.domain.models;

public class CambioClave {

	String usuario;
	String contrasena;
	String password;
	
	public CambioClave(String usuario, String contrasena, String password) {
		this.usuario = usuario;
		this.contrasena = contrasena;
		this.password = password;
	}
	
	public CambioClave() {
		
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getContrasena() {
		return contrasena;
	}

	public void setContrasena(String contrasena) {
		this.contrasena = contrasena;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	@Override
	public String toString() {
		return "CambioClave [usuario=" + usuario + ", contrasena=" + contrasena + ", password=" + password + "]";
	}
	
	
	
}
