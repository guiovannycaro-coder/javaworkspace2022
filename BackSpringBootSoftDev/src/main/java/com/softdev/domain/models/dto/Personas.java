package com.softdev.domain.models.dto;

import java.io.Serializable;

public class Personas implements Serializable {

	private static final long serialVersionUID = 1L;


	Integer idPersona;
	

	String perNombre;
	

	String perApellidos;
	

	Integer perTipoDocumento;
	

	Integer perNumDocumento;
	

	Integer perNumtelefono;
	

	String perEmail;
	

	String perDireccion;

	String perCelular;
	
	

	Integer perIdciudad;
	
	
	String perImagen;

	public Personas(Integer idPersona, String perNombre, String perApellidos, Integer perTipoDocumento,
			Integer perNumDocumento, Integer perNumtelefono, String perEmail, String perDireccion, String perCelular,
			Integer perIdciudad, String perImagen) {
		this.idPersona = idPersona;
		this.perNombre = perNombre;
		this.perApellidos = perApellidos;
		this.perTipoDocumento = perTipoDocumento;
		this.perNumDocumento = perNumDocumento;
		this.perNumtelefono = perNumtelefono;
		this.perEmail = perEmail;
		this.perDireccion = perDireccion;
		this.perCelular = perCelular;
		this.perIdciudad = perIdciudad;
		this.perImagen = perImagen;
	}

	
	public Personas() {
		
	}

	
	public Integer getIdPersona() {
		return idPersona;
	}

	public void setIdPersona(Integer idPersona) {
		this.idPersona = idPersona;
	}

	public String getPerNombre() {
		return perNombre;
	}

	public void setPerNombre(String perNombre) {
		this.perNombre = perNombre;
	}

	public String getPerApellidos() {
		return perApellidos;
	}

	public void setPerApellidos(String perApellidos) {
		this.perApellidos = perApellidos;
	}

	public Integer getPerTipoDocumento() {
		return perTipoDocumento;
	}

	public void setPerTipoDocumento(Integer perTipoDocumento) {
		this.perTipoDocumento = perTipoDocumento;
	}

	public Integer getPerNumDocumento() {
		return perNumDocumento;
	}

	public void setPerNumDocumento(Integer perNumDocumento) {
		this.perNumDocumento = perNumDocumento;
	}

	public Integer getPerNumtelefono() {
		return perNumtelefono;
	}

	public void setPerNumtelefono(Integer perNumtelefono) {
		this.perNumtelefono = perNumtelefono;
	}

	public String getPerEmail() {
		return perEmail;
	}

	public void setPerEmail(String perEmail) {
		this.perEmail = perEmail;
	}

	public String getPerDireccion() {
		return perDireccion;
	}

	public void setPerDireccion(String perDireccion) {
		this.perDireccion = perDireccion;
	}

	public String getPerCelular() {
		return perCelular;
	}

	public void setPerCelular(String perCelular) {
		this.perCelular = perCelular;
	}

	public Integer getPerIdciudad() {
		return perIdciudad;
	}

	public void setPerIdciudad(Integer perIdciudad) {
		this.perIdciudad = perIdciudad;
	}

	public String getPerImagen() {
		return perImagen;
	}

	public void setPerImagen(String perImagen) {
		this.perImagen = perImagen;
	}

	@Override
	public String toString() {
		return "Personas [idPersona=" + idPersona + ", perNombre=" + perNombre + ", perApellidos=" + perApellidos
				+ ", perTipoDocumento=" + perTipoDocumento + ", perNumDocumento=" + perNumDocumento
				+ ", perNumtelefono=" + perNumtelefono + ", perEmail=" + perEmail + ", perDireccion=" + perDireccion
				+ ", perCelular=" + perCelular + ", perIdciudad=" + perIdciudad + ", perImagen=" + perImagen + "]";
	}
	
	
	
}
