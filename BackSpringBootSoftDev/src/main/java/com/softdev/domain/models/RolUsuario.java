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
@ApiModel(value = "RolUsuario", description = "Esta clase representa la informacion del rol por RolUsuario")

@Entity
@Table(name = "rolusuario")
@Data
public class RolUsuario  implements Serializable {

	private static final long serialVersionUID = 1L;

	@ApiModelProperty(value = "ruIdpu", required = true, dataType = "Integer", example = "00000000", position = 1)
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ruIdpu")
	Integer ruIdpu;

	
	@ApiModelProperty(value = "ruIdRol", required = true, dataType = "Integer", example = "00000000", position = 2)
	@ManyToOne
    @JoinColumn(name = "ruIdRol")
	Roles rol;
	
	@ApiModelProperty(value = "usuarios", required = true, dataType = "Integer", example = "00000000", position = 3)
	@ManyToOne
    @JoinColumn(name = "ruIdUsuario")
	Usuarios usuario;

	public RolUsuario(Integer ruIdpu, Roles rol, Usuarios usuario) {
		this.ruIdpu = ruIdpu;
		this.rol = rol;
		this.usuario = usuario;
	}

	public Integer getRuIdpu() {
		return ruIdpu;
	}

	public void setRuIdpu(Integer ruIdpu) {
		this.ruIdpu = ruIdpu;
	}

	public Roles getRol() {
		return rol;
	}

	public void setRol(Roles rol) {
		this.rol = rol;
	}

	public Usuarios getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuarios usuario) {
		this.usuario = usuario;
	}

	@Override
	public String toString() {
		return "RolUsuario [ruIdpu=" + ruIdpu + ", rol=" + rol + ", usuario=" + usuario + "]";
	}
	
	

	
	
	
}
