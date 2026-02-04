package com.softdev.domain.models.dto;




public class Pais {

	Integer idpais;
	

	String nombre;
	
	

	String codoficialiso;
	

	String iso2;
	

	String iso3;

	Double latitud;
	

	Double longitud;
	

	String codpostal;

	public Pais(Integer idpais, String nombre, String codoficialiso, String iso2, String iso3, Double latitud,
			Double longitud, String codpostal) {
		this.idpais = idpais;
		this.nombre = nombre;
		this.codoficialiso = codoficialiso;
		this.iso2 = iso2;
		this.iso3 = iso3;
		this.latitud = latitud;
		this.longitud = longitud;
		this.codpostal = codpostal;
	}

	public Pais() {

	}

	public Integer getIdpais() {
		return idpais;
	}

	public void setIdpais(Integer idpais) {
		this.idpais = idpais;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getCodoficialiso() {
		return codoficialiso;
	}

	public void setCodoficialiso(String codoficialiso) {
		this.codoficialiso = codoficialiso;
	}

	public String getIso2() {
		return iso2;
	}

	public void setIso2(String iso2) {
		this.iso2 = iso2;
	}

	public String getIso3() {
		return iso3;
	}

	public void setIso3(String iso3) {
		this.iso3 = iso3;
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

	public String getCodpostal() {
		return codpostal;
	}

	public void setCodpostal(String codpostal) {
		this.codpostal = codpostal;
	}

	@Override
	public String toString() {
		return "Pais [idpais=" + idpais + ", nombre=" + nombre + ", codoficialiso=" + codoficialiso + ", iso2=" + iso2
				+ ", iso3=" + iso3 + ", latitud=" + latitud + ", longitud=" + longitud + ", codpostal=" + codpostal
				+ "]";
	}
	


	

}
