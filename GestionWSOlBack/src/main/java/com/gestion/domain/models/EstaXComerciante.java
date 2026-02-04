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
@Table(name = "CN_TESTAXCOMERCIANTE")

@Data
@SuppressWarnings("all") // Nombres a utilizar en los objetos JSON a enviar al cliente
@ApiModel(value = "EstaXComerciante", description = "Esta clase representa la informacion del EstaXComerciante")
public class EstaXComerciante   implements Serializable{
	@ApiModelProperty(value = "est_com", required = true, dataType = "Integer", example = "00000000", position = 1)
	Integer est_com;
	@ApiModelProperty(value = "com_est", required = true, dataType = "Integer", example = "00000000", position = 2)
	Integer com_est;
	@ApiModelProperty(value = "est_nombre", required = true, dataType = "String", example = "00000000", position = 3)
	String est_nombre;
	@ApiModelProperty(value = "est_telefono", required = true, dataType = "String", example = "00000000", position = 4)
	String est_telefono;
	@ApiModelProperty(value = "est_correo", required = true, dataType = "String", example = "00000000", position = 5)
	String est_correo;
	@ApiModelProperty(value = "est_ciudad", required = true, dataType = "Integer", example = "00000000", position = 6)
	Integer est_ciudad;
	@ApiModelProperty(value = "est_ingreso", required = true, dataType = "Integer", example = "00000000", position = 7)
	Integer est_ingreso;
	@ApiModelProperty(value = "est_estado", required = true, dataType = "String", example = "00000000", position = 8)
	String est_estado;
	
	@ApiModelProperty(value = "com_nombre", required = true, dataType = "String", example = "00000000", position = 9)
	String com_nombre;
	@ApiModelProperty(value = "com_telefono", required = true, dataType = "String", example = "00000000", position = 10)
	String com_telefono;
	@ApiModelProperty(value = "com_correo", required = true, dataType = "String", example = "00000000", position = 11)
	String com_correo;
	@ApiModelProperty(value = "com_ciudad", required = true, dataType = "Integer", example = "00000000", position = 12)
	Integer com_ciudad;

	@ApiModelProperty(value = "com_estado", required = true, dataType = "String", example = "00000000", position = 13)
	String com_estado;


	public EstaXComerciante(Integer est_com, Integer com_est, String est_nombre, String est_telefono, String est_correo,
			Integer est_ciudad, Integer est_ingreso, String est_estado, String com_nombre, String com_telefono,
			String com_correo, Integer com_ciudad, String com_estado) {
	
		this.est_com = est_com;
		this.com_est = com_est;
		this.est_nombre = est_nombre;
		this.est_telefono = est_telefono;
		this.est_correo = est_correo;
		this.est_ciudad = est_ciudad;
		this.est_ingreso = est_ingreso;
		this.est_estado = est_estado;
		this.com_nombre = com_nombre;
		this.com_telefono = com_telefono;
		this.com_correo = com_correo;
		this.com_ciudad = com_ciudad;
		this.com_estado = com_estado;
	}
	
	public EstaXComerciante() {
		
	}

	public Integer getEst_com() {
		return est_com;
	}

	public void setEst_com(Integer est_com) {
		this.est_com = est_com;
	}

	public Integer getCom_est() {
		return com_est;
	}

	public void setCom_est(Integer com_est) {
		this.com_est = com_est;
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

	public String getCom_nombre() {
		return com_nombre;
	}

	public void setCom_nombre(String com_nombre) {
		this.com_nombre = com_nombre;
	}

	public String getCom_telefono() {
		return com_telefono;
	}

	public void setCom_telefono(String com_telefono) {
		this.com_telefono = com_telefono;
	}

	public String getCom_correo() {
		return com_correo;
	}

	public void setCom_correo(String com_correo) {
		this.com_correo = com_correo;
	}

	public Integer getCom_ciudad() {
		return com_ciudad;
	}

	public void setCom_ciudad(Integer com_ciudad) {
		this.com_ciudad = com_ciudad;
	}

	public String getCom_estado() {
		return com_estado;
	}

	public void setCom_estado(String com_estado) {
		this.com_estado = com_estado;
	}

	@Override
	public String toString() {
		return "EstaXComerciante [est_com=" + est_com + ", com_est=" + com_est + ", est_nombre=" + est_nombre
				+ ", est_telefono=" + est_telefono + ", est_correo=" + est_correo + ", est_ciudad=" + est_ciudad
				+ ", est_ingreso=" + est_ingreso + ", est_estado=" + est_estado + ", com_nombre=" + com_nombre
				+ ", com_telefono=" + com_telefono + ", com_correo=" + com_correo + ", com_ciudad=" + com_ciudad
				+ ", com_estado=" + com_estado + "]";
	}

}
