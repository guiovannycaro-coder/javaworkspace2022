package com.softdev.domain.models.dto;

public class Portafolio {

	
	Integer IdPortafolio;
	
	
	
	String titulo;
	
	
	String descripcion;
	
	
	String imagen;
	
	
	String url;
	
	

	String documento;


	public Portafolio(Integer idPortafolio, String titulo, String descripcion, String imagen, String url,
			String documento) {
		IdPortafolio = idPortafolio;
		this.titulo = titulo;
		this.descripcion = descripcion;
		this.imagen = imagen;
		this.url = url;
		this.documento = documento;
	}

	public Portafolio() {

	}

	public Integer getIdPortafolio() {
		return IdPortafolio;
	}

	public void setIdPortafolio(Integer idPortafolio) {
		IdPortafolio = idPortafolio;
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
		return "Portafolio [IdPortafolio=" + IdPortafolio + ", titulo=" + titulo + ", descripcion=" + descripcion
				+ ", imagen=" + imagen + ", url=" + url + ", documento=" + documento + "]";
	}
	
	
	
}
