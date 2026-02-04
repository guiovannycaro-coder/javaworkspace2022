package com.softdev.domain.models;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@SuppressWarnings("all") // Nombres a utilizar en los objetos JSON a enviar al cliente
@ApiModel(value = "Referencia", description = "Esta clase representa la informacion del Referencia")
@Entity
@Table(name = "referencia")
@Data
public class Referencia {

	
	@ApiModelProperty(value = "IdReferencia", required = true, dataType = "Integer", example = "00000000", position = 1)
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "rfIdReferencia")
	Integer IdReferencia;
	
	@ApiModelProperty(value = "descripcion", required = true, dataType = "String", example = "00000000", position = 2)
	@Column(name = "rfDescripcion")
	String descripcion;
	
	@ApiModelProperty(value = "Estado", required = true, dataType = "Boolean", example = "00000000", position = 3)
	@Column(name = "rfEstado")
	Boolean Estado;

	public Referencia(Integer idReferencia, String descripcion, Boolean estado) {
		IdReferencia = idReferencia;
		this.descripcion = descripcion;
		Estado = estado;
	}
	
	
	public Referencia() {
		
	}


	public Integer getIdReferencia() {
		return IdReferencia;
	}


	public void setIdReferencia(Integer idReferencia) {
		IdReferencia = idReferencia;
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
		return "Referencia [IdReferencia=" + IdReferencia + ", descripcion=" + descripcion + ", Estado=" + Estado + "]";
	}
	
	
	
	
}
