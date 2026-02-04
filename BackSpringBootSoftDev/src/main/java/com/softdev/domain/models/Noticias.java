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
@ApiModel(value = "Noticias", description = "Esta clase representa la informacion del Noticias")
@Entity
@Table(name = "noticias")
@Data
public class Noticias {

	@ApiModelProperty(value = "idNotiIdNoticia", required = true, dataType = "Integer", example = "00000000", position = 1)
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "notiIdNoticia")
	Integer idNotiIdNoticia;
	
	
	@ApiModelProperty(value = "titulo", required = true, dataType = "String", example = "00000000", position = 2)
	@Column(name = "titulo")
	String titulo;
	
	@ApiModelProperty(value = "descripcion", required = true, dataType = "String", example = "00000000", position = 3)
	@Column(name = "descripcion")
	String descripcion;
	
	@ApiModelProperty(value = "imagen", required = true, dataType = "String", example = "00000000", position = 4)
	@Column(name = "imagen")
	String imagen;
	
	@ApiModelProperty(value = "url", required = true, dataType = "String", example = "00000000", position = 5)
	@Column(name = "url")
	String url;
	
	
	@ApiModelProperty(value = "documento", required = true, dataType = "String", example = "00000000", position = 6)
	@Column(name = "documento")
	String documento;


	public Noticias(Integer idNotiIdNoticia, String titulo, String descripcion, String imagen, String url,
			String documento) {
		this.idNotiIdNoticia = idNotiIdNoticia;
		this.titulo = titulo;
		this.descripcion = descripcion;
		this.imagen = imagen;
		this.url = url;
		this.documento = documento;
	}
	
	public Noticias() {
	
	}

	public Integer getIdNotiIdNoticia() {
		return idNotiIdNoticia;
	}

	public void setIdNotiIdNoticia(Integer idNotiIdNoticia) {
		this.idNotiIdNoticia = idNotiIdNoticia;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getImagen() {
		return imagen;
	}

	public void setImagen(String imagen) {
		this.imagen = imagen;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public String getDocumento() {
		return documento;
	}

	public void setDocumento(String documento) {
		this.documento = documento;
	}

	@Override
	public String toString() {
		return "Noticias [idNotiIdNoticia=" + idNotiIdNoticia + ", titulo=" + titulo + ", descripcion=" + descripcion
				+ ", imagen=" + imagen + ", url=" + url + ", documento=" + documento + "]";
	}
	
	
	
}
