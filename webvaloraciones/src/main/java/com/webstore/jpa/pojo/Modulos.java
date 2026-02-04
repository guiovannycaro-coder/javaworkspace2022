package com.webstore.jpa.pojo;

import java.io.Serializable;

public class Modulos implements Serializable {

    private static final long serialVersionUID = 1L;
    
    
   
    private Integer idmodulo;
  
    private String nombre;
   
    private String imagen;
    
    private String url;

    private String nombrevisual;
   
    private boolean estado;
  
    private Integer idpermiso;
   
    private Integer moduloxseccionxsubseccionCollection;

    public Modulos() {
    }

    public Modulos(Integer idmodulo) {
        this.idmodulo = idmodulo;
    }

    public Modulos(Integer idmodulo, String nombre, String imagen, String url, String nombrevisual, boolean estado) {
        this.idmodulo = idmodulo;
        this.nombre = nombre;
        this.imagen = imagen;
        this.url = url;
        this.nombrevisual = nombrevisual;
        this.estado = estado;
    }

	public Integer getIdmodulo() {
		return idmodulo;
	}

	public void setIdmodulo(Integer idmodulo) {
		this.idmodulo = idmodulo;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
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

	public String getNombrevisual() {
		return nombrevisual;
	}

	public void setNombrevisual(String nombrevisual) {
		this.nombrevisual = nombrevisual;
	}

	public boolean isEstado() {
		return estado;
	}

	public void setEstado(boolean estado) {
		this.estado = estado;
	}

	public Integer getIdpermiso() {
		return idpermiso;
	}

	public void setIdpermiso(Integer idpermiso) {
		this.idpermiso = idpermiso;
	}

	public Integer getModuloxseccionxsubseccionCollection() {
		return moduloxseccionxsubseccionCollection;
	}

	public void setModuloxseccionxsubseccionCollection(Integer moduloxseccionxsubseccionCollection) {
		this.moduloxseccionxsubseccionCollection = moduloxseccionxsubseccionCollection;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
    
    

}
