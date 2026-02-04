package com.valoraciones.Models;

public class Clientes {

	String nombres;
	String fecha;
	String correo;
	Integer id;
	Integer codcliente;
	Integer tipoidentificacion;
	String telefono;
	

	
	public Clientes() {
	}

	public Clientes(String nombres, String fecha, String correo, Integer id, Integer codcliente,
			Integer tipoidentificacion, String telefono) {
		super();
		this.nombres = nombres;
		this.fecha = fecha;
		this.correo = correo;
		this.id = id;
		this.codcliente = codcliente;
		this.tipoidentificacion = tipoidentificacion;
		this.telefono = telefono;
	}

	public String getNombres() {
		return nombres;
	}

	public void setNombres(String nombres) {
		this.nombres = nombres;
	}

	public String getFecha() {
		return fecha;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	public String getCorreo() {
		return correo;
	}

	public void setCorreo(String correo) {
		this.correo = correo;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getCodcliente() {
		return codcliente;
	}

	public void setCodcliente(Integer codcliente) {
		this.codcliente = codcliente;
	}

	public Integer getTipoidentificacion() {
		return tipoidentificacion;
	}

	public void setTipoidentificacion(Integer tipoidentificacion) {
		this.tipoidentificacion = tipoidentificacion;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	@Override
	public String toString() {
		return "Clientes [nombres=" + nombres + ", fecha=" + fecha + ", correo=" + correo + ", id=" + id
				+ ", codcliente=" + codcliente + ", tipoidentificacion=" + tipoidentificacion + ", telefono=" + telefono
				+ "]";
	}








	
}
