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
public class SeccionNoticias  implements Serializable {

	private static final long serialVersionUID = 1L;

	@ApiModelProperty(value = "snIdSeccNoti", required = true, dataType = "Integer", example = "00000000", position = 1)
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "snIdSeccNoti")
	Integer idSeccNoti;

	
	@ApiModelProperty(value = "snIdSeccion", required = true, dataType = "Integer", example = "00000000", position = 2)
	@ManyToOne
    @JoinColumn(name = "snIdSeccion")
	Secciones snIdSeccion;
	
	@ApiModelProperty(value = "snIdNoticia", required = true, dataType = "Integer", example = "00000000", position = 3)
	@ManyToOne
    @JoinColumn(name = "snIdNoticia")
	Noticias noticia;

	public SeccionNoticias(Integer idSeccNoti, Secciones snIdSeccion, Noticias noticia) {
		this.idSeccNoti = idSeccNoti;
		this.snIdSeccion = snIdSeccion;
		this.noticia = noticia;
	}
	
	public SeccionNoticias() {
		
	}

	public Integer getIdSeccNoti() {
		return idSeccNoti;
	}

	public void setIdSeccNoti(Integer idSeccNoti) {
		this.idSeccNoti = idSeccNoti;
	}

	public Secciones getSnIdSeccion() {
		return snIdSeccion;
	}

	public void setSnIdSeccion(Secciones snIdSeccion) {
		this.snIdSeccion = snIdSeccion;
	}

	public Noticias getNoticia() {
		return noticia;
	}

	public void setNoticia(Noticias noticia) {
		this.noticia = noticia;
	}

	@Override
	public String toString() {
		return "SeccionNoticias [idSeccNoti=" + idSeccNoti + ", snIdSeccion=" + snIdSeccion + ", noticia=" + noticia
				+ "]";
	}

	
	
	
	
}
