package com.softdev.domain.models.dto;



public class SeccionNoticias  {

	

	
	Integer idSeccNoti;

	
	
	Integer snIdSeccion;
	
	
	Integer noticia;

	public SeccionNoticias(Integer idSeccNoti, Integer snIdSeccion, Integer noticia) {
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

	public Integer getSnIdSeccion() {
		return snIdSeccion;
	}

	public void setSnIdSeccion(Integer snIdSeccion) {
		this.snIdSeccion = snIdSeccion;
	}

	public Integer getNoticia() {
		return noticia;
	}

	public void setNoticia(Integer noticia) {
		this.noticia = noticia;
	}

	@Override
	public String toString() {
		return "SeccionNoticias [idSeccNoti=" + idSeccNoti + ", snIdSeccion=" + snIdSeccion + ", noticia=" + noticia
				+ "]";
	}

	
	
	
	
}
