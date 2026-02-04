package com.webstore.jpa.pojo;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;

public class Persona implements Serializable{

	 private static final long serialVersionUID = 1L;
	    
	    private Integer idpersona;
	   
	    private String nombres;
	   
	    private String apellidos;
	   
	    private String tipodocumento;
	   
	    private BigInteger numdocumento;
	    
	    private Long numTelefono;
	   
	    private String email;
	   
	    private String direccion;
	   
	    private Date updatedAt;
	    
	    private Date createdAt;
	    
	    private Long numTelefono2;
	   
	    private String imagen;
	   
	    private Integer idciudad;
	    
		public Persona() {
		}

		public Persona(Integer idpersona, String nombres, String apellidos, String tipodocumento,
				BigInteger numdocumento, Long numTelefono, String email, String direccion, Date updatedAt,
				Date createdAt, Long numTelefono2, String imagen, Integer idciudad) {
			this.idpersona = idpersona;
			this.nombres = nombres;
			this.apellidos = apellidos;
			this.tipodocumento = tipodocumento;
			this.numdocumento = numdocumento;
			this.numTelefono = numTelefono;
			this.email = email;
			this.direccion = direccion;
			this.updatedAt = updatedAt;
			this.createdAt = createdAt;
			this.numTelefono2 = numTelefono2;
			this.imagen = imagen;
			this.idciudad = idciudad;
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

		public BigInteger getNumdocumento() {
			return numdocumento;
		}

		public void setNumdocumento(BigInteger numdocumento) {
			this.numdocumento = numdocumento;
		}

		public Long getNumTelefono() {
			return numTelefono;
		}

		public void setNumTelefono(Long numTelefono) {
			this.numTelefono = numTelefono;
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

		public Date getUpdatedAt() {
			return updatedAt;
		}

		public void setUpdatedAt(Date updatedAt) {
			this.updatedAt = updatedAt;
		}

		public Date getCreatedAt() {
			return createdAt;
		}

		public void setCreatedAt(Date createdAt) {
			this.createdAt = createdAt;
		}

		public Long getNumTelefono2() {
			return numTelefono2;
		}

		public void setNumTelefono2(Long numTelefono2) {
			this.numTelefono2 = numTelefono2;
		}

		public String getImagen() {
			return imagen;
		}

		public void setImagen(String imagen) {
			this.imagen = imagen;
		}

		public Integer getIdciudad() {
			return idciudad;
		}

		public void setIdciudad(Integer idciudad) {
			this.idciudad = idciudad;
		}

		public static long getSerialversionuid() {
			return serialVersionUID;
		}

		@Override
		public String toString() {
			return "Persona [idpersona=" + idpersona + ", nombres=" + nombres + ", apellidos=" + apellidos
					+ ", tipodocumento=" + tipodocumento + ", numdocumento=" + numdocumento + ", numTelefono="
					+ numTelefono + ", email=" + email + ", direccion=" + direccion + ", updatedAt=" + updatedAt
					+ ", createdAt=" + createdAt + ", numTelefono2=" + numTelefono2 + ", imagen=" + imagen
					+ ", idciudad=" + idciudad + "]";
		}
		   
}
