package com.softdev.domain.models.dto;

import java.io.Serializable;




public class Contactos  implements Serializable {

	
	private static final long serialVersionUID = 1L;


	Integer IdContacto;
	

	String conNombre;
	
	Integer Ciudad;
	

	String conCorreo;
	
	
	String conTelefono;

	Integer referencia;

	public Contactos(Integer idContacto, String conNombre, Integer ciudad, String conCorreo,
			String conTelefono, Integer referencia) {
		IdContacto = idContacto;
		this.conNombre = conNombre;
		this.Ciudad = ciudad;
		this.conCorreo = conCorreo;
		this.conTelefono = conTelefono;
		this.referencia = referencia;
	}
	
	
	public Contactos() {
	
	}


	public Integer getIdContacto() {
		return IdContacto;
	}


	public void setIdContacto(Integer idContacto) {
		this.IdContacto = idContacto;
	}


	public String getConNombre() {
		return conNombre;
	}


	public void setConNombre(String conNombre) {
		this.conNombre = conNombre;
	}


	public Integer getCiudad() {
		return Ciudad;
	}


	public void setCiudad(Integer ciudad) {
		this.Ciudad = ciudad;
	}


	public String getConCorreo() {
		return conCorreo;
	}


	public void setConCorreo(String conCorreo) {
		this.conCorreo = conCorreo;
	}


	public String getConTelefono() {
		return conTelefono;
	}


	public void setConTelefono(String conTelefono) {
		this.conTelefono = conTelefono;
	}


	public Integer getReferencia() {
		return referencia;
	}


	public void setReferencia(Integer referencia) {
		this.referencia = referencia;
	}


	@Override
	public String toString() {
		return "Contactos [IdContacto=" + IdContacto + ", conNombre=" + conNombre + ", Ciudad=" + Ciudad
				+ ", conCorreo=" + conCorreo + ", conTelefono=" + conTelefono + ", referencia=" + referencia + "]";
	}
	
	
	
	
	
}
