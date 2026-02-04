package com.softdev.domain.models.dto;



public class Referencia {


	Integer IdReferencia;
	

	String descripcion;
	

	Boolean Estado;

	public Referencia(Integer idReferencia, String descripcion, Boolean estado) {
		IdReferencia = idReferencia;
		this.descripcion = descripcion;
		Estado = estado;
	}
	
	
	public Referencia() {
		
	}


	public Integer getIdReferencia() {
		return IdReferencia;
	}


	public void setIdReferencia(Integer idReferencia) {
		IdReferencia = idReferencia;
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
		Estado = estado;
	}


	@Override
	public String toString() {
		return "Referencia [IdReferencia=" + IdReferencia + ", descripcion=" + descripcion + ", Estado=" + Estado + "]";
	}
	
	
	
	
}
