package com.webstore.models;

public class Clientes {

	private Integer idClientes;
	private String Nombres;
	private String tipoDocumento;
	private String numDocumento;
	private String numTelefono;
	private String Email;
	private String Direccion;
	private String numTelefono2;
	private Integer idCiudad;
	
	public Clientes() {
	}

	public Clientes(Integer idClientes, String nombres, String tipoDocumento, String numDocumento, String numTelefono,
			String email, String direccion, String numTelefono2, Integer idCiudad) {
		this.idClientes = idClientes;
		Nombres = nombres;
		this.tipoDocumento = tipoDocumento;
		this.numDocumento = numDocumento;
		this.numTelefono = numTelefono;
		Email = email;
		Direccion = direccion;
		this.numTelefono2 = numTelefono2;
		this.idCiudad = idCiudad;
	}

	public Integer getIdClientes() {
		return idClientes;
	}

	public void setIdClientes(Integer idClientes) {
		this.idClientes = idClientes;
	}

	public String getNombres() {
		return Nombres;
	}

	public void setNombres(String nombres) {
		Nombres = nombres;
	}

	public String getTipoDocumento() {
		return tipoDocumento;
	}

	public void setTipoDocumento(String tipoDocumento) {
		this.tipoDocumento = tipoDocumento;
	}

	public String getNumDocumento() {
		return numDocumento;
	}

	public void setNumDocumento(String numDocumento) {
		this.numDocumento = numDocumento;
	}

	public String getNumTelefono() {
		return numTelefono;
	}

	public void setNumTelefono(String numTelefono) {
		this.numTelefono = numTelefono;
	}

	public String getEmail() {
		return Email;
	}

	public void setEmail(String email) {
		Email = email;
	}

	public String getDireccion() {
		return Direccion;
	}

	public void setDireccion(String direccion) {
		Direccion = direccion;
	}

	public String getNumTelefono2() {
		return numTelefono2;
	}

	public void setNumTelefono2(String numTelefono2) {
		this.numTelefono2 = numTelefono2;
	}

	public Integer getIdCiudad() {
		return idCiudad;
	}

	public void setIdCiudad(Integer idCiudad) {
		this.idCiudad = idCiudad;
	}

	@Override
	public String toString() {
		return "Clientes [idClientes=" + idClientes + ", Nombres=" + Nombres + ", tipoDocumento=" + tipoDocumento
				+ ", numDocumento=" + numDocumento + ", numTelefono=" + numTelefono + ", Email=" + Email
				+ ", Direccion=" + Direccion + ", numTelefono2=" + numTelefono2 + ", idCiudad=" + idCiudad + "]";
	}

	
}
