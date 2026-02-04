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
@ApiModel(value = "Personas", description = "Esta clase representa la informacion de las Personas")
@Entity
@Table(name = "persona")
@Data
public class Personas implements Serializable {

	private static final long serialVersionUID = 1L;

	@ApiModelProperty(value = "idPersona", required = true, dataType = "Integer", example = "00000000", position = 1)
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idPersona")
	Integer idPersona;
	
	@ApiModelProperty(value = "perNombre", required = true, dataType = "String", example = "00000000", position = 2)
	@Column(name = "perNombre")
	String perNombre;
	
	@ApiModelProperty(value = "perApellidos", required = true, dataType = "String", example = "00000000", position = 3)
	@Column(name = "perApellidos")
	String perApellidos;
	
	@ApiModelProperty(value = "perTipoDocumento", required = true, dataType = "Integer", example = "00000000", position = 4)
	@ManyToOne
    @JoinColumn(name = "perTipoDocumento")
	TipoDocumento perTipoDocumento;
	
	@ApiModelProperty(value = "perNumDocumento", required = true, dataType = "Integer", example = "00000000", position = 5)
	@Column(name = "perNumDocumento")
	Integer perNumDocumento;
	
	@ApiModelProperty(value = "perNumtelefono", required = true, dataType = "Integer", example = "00000000", position = 6)
	@Column(name = "perNumtelefono")
	Integer perNumtelefono;
	
	@ApiModelProperty(value = "perEmail", required = true, dataType = "String", example = "00000000", position = 7)
	@Column(name = "perEmail")
	String perEmail;
	
	@ApiModelProperty(value = "perEmail", required = true, dataType = "String", example = "00000000", position = 8)
	@Column(name = "perDireccion")
	String perDireccion;
	
	@ApiModelProperty(value = "perCelular", required = true, dataType = "String", example = "00000000", position = 9)
	@Column(name = "perCelular")
	String perCelular;
	
	
	@ApiModelProperty(value = "perIdciudad", required = true, dataType = "Integer", example = "00000000", position = 10)
	@ManyToOne
    @JoinColumn(name = "ciudad")
	Ciudad perIdciudad;
	
	@ApiModelProperty(value = "perImagen", required = true, dataType = "String", example = "00000000", position = 11)
	@Column(name = "perImagen")
	String perImagen;

	public Personas(Integer idPersona, String perNombre, String perApellidos, TipoDocumento perTipoDocumento,
			Integer perNumDocumento, Integer perNumtelefono, String perEmail, String perDireccion, String perCelular,
			Ciudad perIdciudad, String perImagen) {
		this.idPersona = idPersona;
		this.perNombre = perNombre;
		this.perApellidos = perApellidos;
		this.perTipoDocumento = perTipoDocumento;
		this.perNumDocumento = perNumDocumento;
		this.perNumtelefono = perNumtelefono;
		this.perEmail = perEmail;
		this.perDireccion = perDireccion;
		this.perCelular = perCelular;
		this.perIdciudad = perIdciudad;
		this.perImagen = perImagen;
	}

	
	public Personas() {
		
	}

	
	public Integer getIdPersona() {
		return idPersona;
	}

	public void setIdPersona(Integer idPersona) {
		this.idPersona = idPersona;
	}

	public String getPerNombre() {
		return perNombre;
	}

	public void setPerNombre(String perNombre) {
		this.perNombre = perNombre;
	}

	public String getPerApellidos() {
		return perApellidos;
	}

	public void setPerApellidos(String perApellidos) {
		this.perApellidos = perApellidos;
	}

	public TipoDocumento getPerTipoDocumento() {
		return perTipoDocumento;
	}

	public void setPerTipoDocumento(TipoDocumento perTipoDocumento) {
		this.perTipoDocumento = perTipoDocumento;
	}

	public Integer getPerNumDocumento() {
		return perNumDocumento;
	}

	public void setPerNumDocumento(Integer perNumDocumento) {
		this.perNumDocumento = perNumDocumento;
	}

	public Integer getPerNumtelefono() {
		return perNumtelefono;
	}

	public void setPerNumtelefono(Integer perNumtelefono) {
		this.perNumtelefono = perNumtelefono;
	}

	public String getPerEmail() {
		return perEmail;
	}

	public void setPerEmail(String perEmail) {
		this.perEmail = perEmail;
	}

	public String getPerDireccion() {
		return perDireccion;
	}

	public void setPerDireccion(String perDireccion) {
		this.perDireccion = perDireccion;
	}

	public String getPerCelular() {
		return perCelular;
	}

	public void setPerCelular(String perCelular) {
		this.perCelular = perCelular;
	}

	public Ciudad getPerIdciudad() {
		return perIdciudad;
	}

	public void setPerIdciudad(Ciudad perIdciudad) {
		this.perIdciudad = perIdciudad;
	}

	public String getPerImagen() {
		return perImagen;
	}

	public void setPerImagen(String perImagen) {
		this.perImagen = perImagen;
	}

	@Override
	public String toString() {
		return "Personas [idPersona=" + idPersona + ", perNombre=" + perNombre + ", perApellidos=" + perApellidos
				+ ", perTipoDocumento=" + perTipoDocumento + ", perNumDocumento=" + perNumDocumento
				+ ", perNumtelefono=" + perNumtelefono + ", perEmail=" + perEmail + ", perDireccion=" + perDireccion
				+ ", perCelular=" + perCelular + ", perIdciudad=" + perIdciudad + ", perImagen=" + perImagen + "]";
	}
	
	
	
}
