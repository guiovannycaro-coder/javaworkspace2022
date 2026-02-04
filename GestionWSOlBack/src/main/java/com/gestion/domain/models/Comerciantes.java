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
@Table(name = "CN_TCOMERCIANTE")

@Data
@SuppressWarnings("all") // Nombres a utilizar en los objetos JSON a enviar al cliente
@ApiModel(value = "Comerciantes", description = "Esta clase representa la informacion del Pais")
public class Comerciantes implements Serializable {
	@ApiModelProperty(value = "com_id", required = true, dataType = "Integer", example = "00000000", position = 1)
	Integer com_id;
	@ApiModelProperty(value = "com_nombre", required = true, dataType = "String", example = "00000000", position = 2)
	String com_nombre;
	@ApiModelProperty(value = "com_telefono", required = true, dataType = "String", example = "00000000", position = 3)
	String com_telefono;
	@ApiModelProperty(value = "com_correo", required = true, dataType = "String", example = "00000000", position = 4)
	String com_correo;
	@ApiModelProperty(value = "com_ciudad", required = true, dataType = "Integer", example = "00000000", position = 5)
	Integer com_ciudad;
	@ApiModelProperty(value = "com_fechareg", required = true, dataType = "String", example = "00000000", position = 6)
	String com_fechareg;
	@ApiModelProperty(value = "com_estado", required = true, dataType = "String", example = "00000000", position = 7)
	String com_estado;
	@ApiModelProperty(value = "com_fechaact", required = true, dataType = "String", example = "00000000", position = 8)
	String com_fechaact;
	@ApiModelProperty(value = "com_usuario", required = true, dataType = "Integer", example = "00000000", position = 9)
	Integer com_usuario;

	public Comerciantes(Integer com_id, String com_nombre, String com_telefono, String com_correo, Integer com_ciudad,
			String com_fechareg, String com_estado, String com_fechaact, Integer com_usuario) {
		this.com_id = com_id;
		this.com_nombre = com_nombre;
		this.com_telefono = com_telefono;
		this.com_correo = com_correo;
		this.com_ciudad = com_ciudad;
		this.com_fechareg = com_fechareg;
		this.com_estado = com_estado;
		this.com_fechaact = com_fechaact;
		this.com_usuario = com_usuario;
	}
	
	public Comerciantes() {
		
	}

	public Integer getCom_id() {
		return com_id;
	}

	public void setCom_id(Integer com_id) {
		this.com_id = com_id;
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

	public String getCom_fechareg() {
		return com_fechareg;
	}

	public void setCom_fechareg(String com_fechareg) {
		this.com_fechareg = com_fechareg;
	}

	public String getCom_estado() {
		return com_estado;
	}

	public void setCom_estado(String com_estado) {
		this.com_estado = com_estado;
	}

	public String getCom_fechaact() {
		return com_fechaact;
	}

	public void setCom_fechaact(String com_fechaact) {
		this.com_fechaact = com_fechaact;
	}

	public Integer getCom_usuario() {
		return com_usuario;
	}

	public void setCom_usuario(Integer com_usuario) {
		this.com_usuario = com_usuario;
	}

	@Override
	public String toString() {
		return "Comerciantes [com_id=" + com_id + ", com_nombre=" + com_nombre + ", com_telefono=" + com_telefono
				+ ", com_correo=" + com_correo + ", com_ciudad=" + com_ciudad + ", com_fechareg=" + com_fechareg
				+ ", com_estado=" + com_estado + ", com_fechaact=" + com_fechaact + ", com_usuario=" + com_usuario
				+ "]";
	}
	
	

}
