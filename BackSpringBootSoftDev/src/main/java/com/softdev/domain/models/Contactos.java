package com.softdev.domain.models;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@SuppressWarnings("all") // Nombres a utilizar en los objetos JSON a enviar al cliente
@ApiModel(value = "Contactos", description = "Esta clase representa la informacion del Contactos")

@Entity
@Table(name = "contactos")
@Data
public class Contactos  implements Serializable {

	
	private static final long serialVersionUID = 1L;

	@ApiModelProperty(value = "IdContacto", required = true, dataType = "Integer", example = "00000000", position = 1)
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "conIdContacto")
	Integer IdContacto;
	
	@ApiModelProperty(value = "conNombre", required = true, dataType = "String", example = "00000000", position = 2)
	@Column(name = "conNombre")
	String conNombre;
	
	@ApiModelProperty(value = "Ciudad", required = true, dataType = "Integer", example = "00000000", position = 3)
	@ManyToOne
    @JoinColumn(name = "conIdCiudad")
	Ciudad Ciudad;
	
	@ApiModelProperty(value = "conCorreo", required = true, dataType = "String", example = "00000000", position = 4)
	@Column(name = "conCorreo")
	String conCorreo;
	
	@ApiModelProperty(value = "conTelefono", required = true, dataType = "String", example = "00000000", position = 5)
	@Column(name = "conTelefono")
	String conTelefono;
	
	@ApiModelProperty(value = "conRefId", required = true, dataType = "Integer", example = "00000000", position = 6)
	@ManyToOne
    @JoinColumn(name = "conRefId")
	Referencia referencia;

	public Contactos(Integer idContacto, String conNombre, com.softdev.domain.models.Ciudad ciudad, String conCorreo,
			String conTelefono, Referencia referencia) {
		IdContacto = idContacto;
		this.conNombre = conNombre;
		this.Ciudad = ciudad;
		this.conCorreo = conCorreo;
		this.conTelefono = conTelefono;
		this.referencia = referencia;
	}
	
	
	public Contactos() {
	
	}


	public Integer getIdContacto() {
		return IdContacto;
	}


	public void setIdContacto(Integer idContacto) {
		this.IdContacto = idContacto;
	}


	public String getConNombre() {
		return conNombre;
	}


	public void setConNombre(String conNombre) {
		this.conNombre = conNombre;
	}


	public Ciudad getCiudad() {
		return Ciudad;
	}


	public void setCiudad(Ciudad ciudad) {
		this.Ciudad = ciudad;
	}


	public String getConCorreo() {
		return conCorreo;
	}


	public void setConCorreo(String conCorreo) {
		this.conCorreo = conCorreo;
	}


	public String getConTelefono() {
		return conTelefono;
	}


	public void setConTelefono(String conTelefono) {
		this.conTelefono = conTelefono;
	}


	public Referencia getReferencia() {
		return referencia;
	}


	public void setReferencia(Referencia referencia) {
		this.referencia = referencia;
	}


	@Override
	public String toString() {
		return "Contactos [IdContacto=" + IdContacto + ", conNombre=" + conNombre + ", Ciudad=" + Ciudad
				+ ", conCorreo=" + conCorreo + ", conTelefono=" + conTelefono + ", referencia=" + referencia + "]";
	}
	
	
	
	
	
}
