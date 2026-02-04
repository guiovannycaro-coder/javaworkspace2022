package com.softdev.domain.models.dto;




public class Departamento {


	Integer idDepartamento;
	
	Integer pais;
	
	String codoficial;

	String nombre;
	
	Double latitud;

	Double longitud;

	public Departamento(Integer idDepartamento, Integer pais, String codoficial, String nombre, Double latitud,
			Double longitud) {
		super();
		this.idDepartamento = idDepartamento;
		this.pais = pais;
		this.codoficial = codoficial;
		this.nombre = nombre;
		this.latitud = latitud;
		this.longitud = longitud;
	}
	
	public Departamento() {
		
	}

	public Integer getIdDepartamento() {
		return idDepartamento;
	}

	public void setIdDepartamento(Integer idDepartamento) {
		this.idDepartamento = idDepartamento;
	}

	public Integer getPais() {
		return pais;
	}

	public void setPais(Integer pais) {
		this.pais = pais;
	}

	public String getCodoficial() {
		return codoficial;
	}

	public void setCodoficial(String codoficial) {
		this.codoficial = codoficial;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Double getLatitud() {
		return latitud;
	}

	public void setLatitud(Double latitud) {
		this.latitud = latitud;
	}

	public Double getLongitud() {
		return longitud;
	}

	public void setLongitud(Double longitud) {
		this.longitud = longitud;
	}

	@Override
	public String toString() {
		return "Departamento [idDepartamento=" + idDepartamento + ", pais=" + pais + ", codoficial=" + codoficial
				+ ", nombre=" + nombre + ", latitud=" + latitud + ", longitud=" + longitud + "]";
	}
	
	
	
	
}
