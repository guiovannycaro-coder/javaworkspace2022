package com.softdev.domain.models.dto;


public class Roles {
	
	
	Integer idRol;
	
	
	String descripcion;
	
	
	Boolean Estado;

	public Roles(Integer idRol, String descripcion, Boolean estado) {
	
		this.idRol = idRol;
		this.descripcion = descripcion;
		this.Estado = estado;
	}
	
	
	public Roles() {
	}


	public Integer getIdRol() {
		return idRol;
	}


	public void setIdRol(Integer idRol) {
		this.idRol = idRol;
	}


	public String getDescripcion() {
		return descripcion;
	}


	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}


	public Boolean getEstado() {
		return Estado;
	}


	public void setEstado(Boolean estado) {
		this.Estado = estado;
	}


	@Override
	public String toString() {
		return "Roles [idRol=" + idRol + ", descripcion=" + descripcion + ", Estado=" + Estado + "]";
	}
	
	
	
	

}
