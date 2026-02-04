package com.softdev.domain.models;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

import javax.persistence.*;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@SuppressWarnings("all") // Nombres a utilizar en los objetos JSON a enviar al cliente
@ApiModel(value = "Usuarios", description = "Esta clase representa la informacion del Usuarios")

@Entity
@Table(name = "Usuarios")
@Data
public class Usuarios implements Serializable {

	private static final long serialVersionUID = 1L;

	@ApiModelProperty(value = "usuId", required = true, dataType = "Integer", example = "00000000", position = 1)
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "usuid")
	Integer usuId;
	
	@ApiModelProperty(value = "usuIdPersona", required = true, dataType = "Integer", example = "00000000", position = 2)
	@ManyToOne
    @JoinColumn(name = "usuIdPersona")
	Personas personas;
	
	@ApiModelProperty(value = "usuCorreo", required = true, dataType = "String", example = "00000000", position = 3)
	@Column(name = "usuCorreo")
	String usuCorreo;
	
	@ApiModelProperty(value = "usuContrasena", required = true, dataType = "String", example = "00000000", position = 4)
	  @Column(name = "usuContrasena")
	String usuContrasena;
	
	@ApiModelProperty(value = "usuEstado", required = true, dataType = "Boolean", example = "00000000", position = 5)
	  @Column(name = "usuEstado")
	Boolean usuEstado;
	
	@ApiModelProperty(value = "usuCambioContrasena", required = true, dataType = "String", example = "00000000", position = 6)
	@Column(name = "usuCambioContrasena")
	Boolean usuCambioContrasena;

	public Usuarios(Integer usuId, Personas personas, String usuCorreo, String usuContrasena, Boolean usuEstado,
			Boolean usuCambioContrasena) {
	
		this.usuId = usuId;
		this.personas = personas;
		this.usuCorreo = usuCorreo;
		this.usuContrasena = usuContrasena;
		this.usuEstado = usuEstado;
		this.usuCambioContrasena = usuCambioContrasena;
	}

	
	public Usuarios() {
	
	
	}


	public Integer getUsuId() {
		return usuId;
	}


	public void setUsuId(Integer usuId) {
		this.usuId = usuId;
	}


	public Personas getPersonas() {
		return personas;
	}


	public void setPersonas(Personas personas) {
		this.personas = personas;
	}


	public String getUsuCorreo() {
		return usuCorreo;
	}


	public void setUsuCorreo(String usuCorreo) {
		this.usuCorreo = usuCorreo;
	}


	public String getUsuContrasena() {
		return usuContrasena;
	}


	public void setUsuContrasena(String usuContrasena) {
		this.usuContrasena = usuContrasena;
	}


	public Boolean getUsuEstado() {
		return usuEstado;
	}


	public void setUsuEstado(Boolean usuEstado) {
		this.usuEstado = usuEstado;
	}


	public Boolean getUsuCambioContrasena() {
		return usuCambioContrasena;
	}


	public void setUsuCambioContrasena(Boolean usuCambioContrasena) {
		this.usuCambioContrasena = usuCambioContrasena;
	}


	@Override
	public String toString() {
		return "Usuarios [usuId=" + usuId + ", personas=" + personas + ", usuCorreo=" + usuCorreo + ", usuContrasena="
				+ usuContrasena + ", usuEstado=" + usuEstado + ", usuCambioContrasena=" + usuCambioContrasena + "]";
	}
	
	
	
	
	
	
}