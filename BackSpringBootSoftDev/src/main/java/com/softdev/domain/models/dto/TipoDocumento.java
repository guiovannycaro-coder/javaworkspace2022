package com.softdev.domain.models.dto;


public class TipoDocumento {

	
	Integer idTipoDocumento;
	
	
	String descripcion;
	
	
	Boolean Estado;

	public TipoDocumento(Integer idTipoDocumento, String descripcion, Boolean estado) {
	
		this.idTipoDocumento = idTipoDocumento;
		this.descripcion = descripcion;
		Estado = estado;
	}
	
	public TipoDocumento() {
	
	}

	public Integer getIdTipoDocumento() {
		return idTipoDocumento;
	}

	public void setIdTipoDocumento(Integer idTipoDocumento) {
		this.idTipoDocumento = idTipoDocumento;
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
		return "TipoDocumento [idTipoDocumento=" + idTipoDocumento + ", descripcion=" + descripcion + ", Estado="
				+ Estado + "]";
	}
	
	
	
	
}
