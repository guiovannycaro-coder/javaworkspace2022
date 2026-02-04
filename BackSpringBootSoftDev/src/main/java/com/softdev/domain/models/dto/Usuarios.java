package com.softdev.domain.models.dto;

import java.io.Serializable;



public class Usuarios implements Serializable {

	private static final long serialVersionUID = 1L;

	
	Integer usuId;
	
	
	Integer personas;
	
	
	String usuCorreo;
	
	
	String usuContrasena;
	
	
	Boolean usuEstado;
	
	
	Boolean usuCambioContrasena;

	public Usuarios(Integer usuId, Integer personas, String usuCorreo, String usuContrasena, Boolean usuEstado,
			Boolean usuCambioContrasena) {
	
		this.usuId = usuId;
		this.personas = personas;
		this.usuCorreo = usuCorreo;
		this.usuContrasena = usuContrasena;
		this.usuEstado = usuEstado;
		this.usuCambioContrasena = usuCambioContrasena;
	}

	
	public Usuarios() {
	
	
	}


	public Integer getUsuId() {
		return usuId;
	}


	public void setUsuId(Integer usuId) {
		this.usuId = usuId;
	}


	public Integer getPersonas() {
		return personas;
	}


	public void setPersonas(Integer personas) {
		this.personas = personas;
	}


	public String getUsuCorreo() {
		return usuCorreo;
	}


	public void setUsuCorreo(String usuCorreo) {
		this.usuCorreo = usuCorreo;
	}


	public String getUsuContrasena() {
		return usuContrasena;
	}


	public void setUsuContrasena(String usuContrasena) {
		this.usuContrasena = usuContrasena;
	}


	public Boolean getUsuEstado() {
		return usuEstado;
	}


	public void setUsuEstado(Boolean usuEstado) {
		this.usuEstado = usuEstado;
	}


	public Boolean getUsuCambioContrasena() {
		return usuCambioContrasena;
	}


	public void setUsuCambioContrasena(Boolean usuCambioContrasena) {
		this.usuCambioContrasena = usuCambioContrasena;
	}


	@Override
	public String toString() {
		return "Usuarios [usuId=" + usuId + ", personas=" + personas + ", usuCorreo=" + usuCorreo + ", usuContrasena="
				+ usuContrasena + ", usuEstado=" + usuEstado + ", usuCambioContrasena=" + usuCambioContrasena + "]";
	}
	
	
	
	
	
	
}