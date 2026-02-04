package com.gestion.domain.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.util.Date;

@Entity
@Table(name = "CN_TESTABLECIMIENTO")
@Data
@SuppressWarnings("all") // Nombres a utilizar en los objetos JSON a enviar al cliente
@ApiModel(value = "Establecimiento", description = "Esta clase representa la informacion del Pais")
public class Establecimiento implements Serializable {

	@ApiModelProperty(value = "est_id", required = true, dataType = "Integer", example = "00000000", position = 1)
	Integer est_id;
	@ApiModelProperty(value = "est_nombre", required = true, dataType = "String", example = "00000000", position = 2)
	String est_nombre;
	@ApiModelProperty(value = "est_telefono", required = true, dataType = "String", example = "00000000", position = 3)
	String est_telefono;
	@ApiModelProperty(value = "est_correo", required = true, dataType = "String", example = "00000000", position = 4)
	String est_correo;
	@ApiModelProperty(value = "est_ciudad", required = true, dataType = "Integer", example = "00000000", position = 5)
	Integer est_ciudad;
	@ApiModelProperty(value = "est_fechreg", required = true, dataType = "String", example = "00000000", position = 6)
	String est_fechreg;
	@ApiModelProperty(value = "est_ingreso", required = true, dataType = "Integer", example = "00000000", position = 7)
	Integer est_ingreso;
	@ApiModelProperty(value = "est_estado", required = true, dataType = "String", example = "00000000", position = 8)
	String est_estado;
	@ApiModelProperty(value = "est_fechact", required = true, dataType = "String", example = "00000000", position = 9)
	String est_fechact;
	@ApiModelProperty(value = "est_usuario", required = true, dataType = "Integer", example = "00000000", position = 10)
	Integer est_usuario;

	
	
	public Establecimiento(Integer est_id, String est_nombre, String est_telefono, String est_correo,
			Integer est_ciudad, String est_fechreg, Integer est_ingreso, String est_estado, String est_fechact,
			Integer est_usuario) {
		super();
		this.est_id = est_id;
		this.est_nombre = est_nombre;
		this.est_telefono = est_telefono;
		this.est_correo = est_correo;
		this.est_ciudad = est_ciudad;
		this.est_fechreg = est_fechreg;
		this.est_ingreso = est_ingreso;
		this.est_estado = est_estado;
		this.est_fechact = est_fechact;
		this.est_usuario = est_usuario;
	}

	public Establecimiento() {
		
	}

	public Integer getEst_id() {
		return est_id;
	}

	public void setEst_id(Integer est_id) {
		this.est_id = est_id;
	}

	public String getEst_nombre() {
		return est_nombre;
	}

	public void setEst_nombre(String est_nombre) {
		this.est_nombre = est_nombre;
	}

	public String getEst_telefono() {
		return est_telefono;
	}

	public void setEst_telefono(String est_telefono) {
		this.est_telefono = est_telefono;
	}

	public String getEst_correo() {
		return est_correo;
	}

	public void setEst_correo(String est_correo) {
		this.est_correo = est_correo;
	}

	public Integer getEst_ciudad() {
		return est_ciudad;
	}

	public void setEst_ciudad(Integer est_ciudad) {
		this.est_ciudad = est_ciudad;
	}

	public String getEst_fechreg() {
		return est_fechreg;
	}

	public void setEst_fechreg(String est_fechreg) {
		this.est_fechreg = est_fechreg;
	}

	public Integer getEst_ingreso() {
		return est_ingreso;
	}

	public void setEst_ingreso(Integer est_ingreso) {
		this.est_ingreso = est_ingreso;
	}

	public String getEst_estado() {
		return est_estado;
	}

	public void setEst_estado(String est_estado) {
		this.est_estado = est_estado;
	}

	public String getEst_fechact() {
		return est_fechact;
	}

	public void setEst_fechact(String est_fechact) {
		this.est_fechact = est_fechact;
	}

	public Integer getEst_usuario() {
		return est_usuario;
	}

	public void setEst_usuario(Integer est_usuario) {
		this.est_usuario = est_usuario;
	}

	@Override
	public String toString() {
		return "Establecimiento [est_id=" + est_id + ", est_nombre=" + est_nombre + ", est_telefono=" + est_telefono
				+ ", est_correo=" + est_correo + ", est_ciudad=" + est_ciudad + ", est_fechreg=" + est_fechreg
				+ ", est_ingreso=" + est_ingreso + ", est_estado=" + est_estado + ", est_fechact=" + est_fechact
				+ ", est_usuario=" + est_usuario + "]";
	}

	
	
	

}
