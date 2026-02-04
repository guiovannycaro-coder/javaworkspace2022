package com.webstore.models;

public class Usuarios {

	Integer idUsuario;
	Integer idPersona;
	String userName;
	String contrasena;
	boolean isActivo;
	String idPerfil;
	
	public Usuarios() {

	}

	public Usuarios(Integer idUsuario, Integer idPersona, String userName, String contrasena, boolean isActivo,
			String idPerfil) {
		super();
		this.idUsuario = idUsuario;
		this.idPersona = idPersona;
		this.userName = userName;
		this.contrasena = contrasena;
		this.isActivo = isActivo;
		this.idPerfil = idPerfil;
	}

	public Integer getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(Integer idUsuario) {
		this.idUsuario = idUsuario;
	}

	public Integer getIdPersona() {
		return idPersona;
	}

	public void setIdPersona(Integer idPersona) {
		this.idPersona = idPersona;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getContrasena() {
		return contrasena;
	}

	public void setContrasena(String contrasena) {
		this.contrasena = contrasena;
	}

	public boolean getIsActivo() {
		return isActivo;
	}

	public void setIsActivo(boolean isActivo) {
		this.isActivo = isActivo;
	}

	public String getIdPerfil() {
		return idPerfil;
	}

	public void setIdPerfil(String idPerfil) {
		this.idPerfil = idPerfil;
	}

	@Override
	public String toString() {
		return "Usuarios [idUsuario=" + idUsuario + ", idPersona=" + idPersona + ", userName=" + userName
				+ ", contrasena=" + contrasena + ", isActivo=" + isActivo + ", idPerfil=" + idPerfil + "]";
	}

	
}
