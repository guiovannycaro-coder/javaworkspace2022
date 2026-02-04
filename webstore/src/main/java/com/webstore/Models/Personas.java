package com.webstore.models;

public class Personas {
	Integer idpersona;
	String  nombres;
	String  apellidos;
	String  tipodocumento;
	String numdocumento;
	String numtelefono;
	String  email;
	String  direccion;
	String  numtelefono2;
	Integer idciudad;
    String	imagen;
    
    public Personas() {
	
	}
    
	public Personas(Integer idpersona, String nombres, String apellidos, String tipodocumento, String numdocumento,
			String numtelefono, String email, String direccion, String numtelefono2, Integer idciudad, String imagen) {
		this.idpersona = idpersona;
		this.nombres = nombres;
		this.apellidos = apellidos;
		this.tipodocumento = tipodocumento;
		this.numdocumento = numdocumento;
		this.numtelefono = numtelefono;
		this.email = email;
		this.direccion = direccion;
		this.numtelefono2 = numtelefono2;
		this.idciudad = idciudad;
		this.imagen = imagen;
	}

	public Integer getIdpersona() {
		return idpersona;
	}

	public void setIdpersona(Integer idpersona) {
		this.idpersona = idpersona;
	}

	public String getNombres() {
		return nombres;
	}

	public void setNombres(String nombres) {
		this.nombres = nombres;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public String getTipodocumento() {
		return tipodocumento;
	}

	public void setTipodocumento(String tipodocumento) {
		this.tipodocumento = tipodocumento;
	}

	public String getNumdocumento() {
		return numdocumento;
	}

	public void setNumdocumento(String numdocumento) {
		this.numdocumento = numdocumento;
	}

	public String getNumtelefono() {
		return numtelefono;
	}

	public void setNumtelefono(String numtelefono) {
		this.numtelefono = numtelefono;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public String getNumtelefono2() {
		return numtelefono2;
	}

	public void setNumtelefono2(String numtelefono2) {
		this.numtelefono2 = numtelefono2;
	}

	public Integer getIdciudad() {
		return idciudad;
	}

	public void setIdciudad(Integer idciudad) {
		this.idciudad = idciudad;
	}

	public String getImagen() {
		return imagen;
	}

	public void setImagen(String imagen) {
		this.imagen = imagen;
	}

	@Override
	public String toString() {
		return "Personas [idpersona=" + idpersona + ", nombres=" + nombres + ", apellidos=" + apellidos
				+ ", tipodocumento=" + tipodocumento + ", numdocumento=" + numdocumento + ", numtelefono=" + numtelefono
				+ ", email=" + email + ", direccion=" + direccion + ", numtelefono2=" + numtelefono2 + ", idciudad="
				+ idciudad + ", imagen=" + imagen + "]";
	}
	
	
    
    
}
