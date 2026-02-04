/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.webstore.jpa.pojo;

import java.io.Serializable;
import java.util.Collection;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author guiovanny
 */

public class Subsecciones implements Serializable {

    private static final long serialVersionUID = 1L;
 
  Integer idsubseccion;
  
   String nombre;
   
   String imagen;
   
    String url;
  
    String nombrevisual;
   
     boolean estado;

   Integer permisos;
 
    Integer moduloxseccionxsubseccion;

    public Subsecciones() {
    }

    public Subsecciones(Integer idsubseccion) {
        this.idsubseccion = idsubseccion;
    }

    public Subsecciones(Integer idsubseccion, String nombre, String imagen, String url, String nombrevisual, boolean estado) {
        this.idsubseccion = idsubseccion;
        this.nombre = nombre;
        this.imagen = imagen;
        this.url = url;
        this.nombrevisual = nombrevisual;
        this.estado = estado;
    }

	public Integer getIdsubseccion() {
		return idsubseccion;
	}

	public void setIdsubseccion(Integer idsubseccion) {
		this.idsubseccion = idsubseccion;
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

	public Integer getPermisos() {
		return permisos;
	}

	public void setPermisos(Integer permisos) {
		this.permisos = permisos;
	}

	public Integer getModuloxseccionxsubseccion() {
		return moduloxseccionxsubseccion;
	}

	public void setModuloxseccionxsubseccion(Integer moduloxseccionxsubseccion) {
		this.moduloxseccionxsubseccion = moduloxseccionxsubseccion;
	}

	@Override
	public String toString() {
		return "Subsecciones [idsubseccion=" + idsubseccion + ", nombre=" + nombre + ", imagen=" + imagen + ", url="
				+ url + ", nombrevisual=" + nombrevisual + ", estado=" + estado + ", permisos=" + permisos
				+ ", moduloxseccionxsubseccion=" + moduloxseccionxsubseccion + "]";
	}

  
    
}
