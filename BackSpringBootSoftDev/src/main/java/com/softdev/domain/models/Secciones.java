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
@ApiModel(value = "Secciones", description = "Esta clase representa la informacion del Secciones")
@Entity
@Table(name = "secciones")
@Data
public class Secciones {
	@ApiModelProperty(value = "IdSeccion", required = true, dataType = "Integer", example = "00000000", position = 1)
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "seIdSeccion")
	Integer IdSeccion;
	
	@ApiModelProperty(value = "descripcion", required = true, dataType = "String", example = "00000000", position = 2)
	@Column(name = "seDescripcion")
	String descripcion;
	
	@ApiModelProperty(value = "Estado", required = true, dataType = "Boolean", example = "00000000", position = 3)
	@Column(name = "seEstado")
	Boolean Estado;

	public Secciones(Integer idSeccion, String descripcion, Boolean estado) {
		this.IdSeccion = idSeccion;
		this.descripcion = descripcion;
		Estado = estado;
	}
	
	public Secciones() {
		
	}

	public Integer getIdSeccion() {
		return IdSeccion;
	}

	public void setIdSeccion(Integer idSeccion) {
		this.IdSeccion = idSeccion;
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
		this.Estado = estado;
	}

	@Override
	public String toString() {
		return "Secciones [IdSeccion=" + IdSeccion + ", descripcion=" + descripcion + ", Estado=" + Estado + "]";
	}
	
	
	
	
}
