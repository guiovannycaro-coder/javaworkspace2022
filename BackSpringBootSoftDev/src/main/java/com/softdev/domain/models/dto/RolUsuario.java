package com.softdev.domain.models.dto;

import java.io.Serializable;

public class RolUsuario  implements Serializable {

	private static final long serialVersionUID = 1L;

	
	Integer ruIdpu;

	
	Integer rol;
	
	
	Integer usuario;

	public RolUsuario(Integer ruIdpu, Integer rol, Integer usuario) {
		this.ruIdpu = ruIdpu;
		this.rol = rol;
		this.usuario = usuario;
	}

	public Integer getRuIdpu() {
		return ruIdpu;
	}

	public void setRuIdpu(Integer ruIdpu) {
		this.ruIdpu = ruIdpu;
	}

	public Integer getRol() {
		return rol;
	}

	public void setRol(Integer rol) {
		this.rol = rol;
	}

	public Integer getUsuario() {
		return usuario;
	}

	public void setUsuario(Integer usuario) {
		this.usuario = usuario;
	}

	@Override
	public String toString() {
		return "RolUsuario [ruIdpu=" + ruIdpu + ", rol=" + rol + ", usuario=" + usuario + "]";
	}
	
	

	
	
	
}
