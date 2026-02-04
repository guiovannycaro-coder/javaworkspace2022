package com.softdev.domain.models.dto;





public class Secciones {
	
	Integer IdSeccion;
	

	String descripcion;
	
	
	Boolean Estado;

	public Secciones(Integer idSeccion, String descripcion, Boolean estado) {
		this.IdSeccion = idSeccion;
		this.descripcion = descripcion;
		Estado = estado;
	}
	
	public Secciones() {
		
	}

	public Integer getIdSeccion() {
		return IdSeccion;
	}

	public void setIdSeccion(Integer idSeccion) {
		this.IdSeccion = idSeccion;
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
		return "Secciones [IdSeccion=" + IdSeccion + ", descripcion=" + descripcion + ", Estado=" + Estado + "]";
	}
	
	
	
	
}
