package com.gestion.domain.models;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "CN_TROLES")
@Data
@SuppressWarnings("all") // Nombres a utilizar en los objetos JSON a enviar al cliente
@ApiModel(value = "CN_TROLES", description = "Esta clase representa la informacion del rol")
public class Roles implements Serializable{
	

	@ApiModelProperty(value = "rol_ID", required = true, dataType = "Integer", example = "00000000", position = 1)
	Integer rol_ID;
	

	@ApiModelProperty(value = "rol_NOMBRE", required = true, dataType = "String", example = "00000000", position = 2)
	String rol_NOMBRE;
	

	@ApiModelProperty(value = "rol_ESTADO", required = true, dataType = "String", example = "00000000", position = 3)
	String rol_ESTADO;

	public Roles(Integer rol_ID, String rol_NOMBRE, String rol_ESTADO) {
		this.rol_ID = rol_ID;
		this.rol_NOMBRE = rol_NOMBRE;
		this.rol_ESTADO = rol_ESTADO;
	}

	public Roles() {
		
	}

	public Integer getRol_ID() {
		return rol_ID;
	}


	public void setRol_ID(Integer rol_ID) {
		this.rol_ID = rol_ID;
	}


	public String getRol_NOMBRE() {
		return rol_NOMBRE;
	}


	public void setRol_NOMBRE(String rol_NOMBRE) {
		this.rol_NOMBRE = rol_NOMBRE;
	}


	public String getRol_ESTADO() {
		return rol_ESTADO;
	}


	public void setRol_ESTADO(String rol_ESTADO) {
		this.rol_ESTADO = rol_ESTADO;
	}

	@Override
	public String toString() {
		return "Roles [rol_ID=" + rol_ID + ", rol_NOMBRE=" + rol_NOMBRE + ", rol_ESTADO=" + rol_ESTADO + "]";
	}
	
	

}
