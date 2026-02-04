package com.softdev.domain.models.dto;




public class Noticias {


	Integer idNotiIdNoticia;
	
	

	String titulo;
	

	String descripcion;
	

	String imagen;
	

	String url;
	
	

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
