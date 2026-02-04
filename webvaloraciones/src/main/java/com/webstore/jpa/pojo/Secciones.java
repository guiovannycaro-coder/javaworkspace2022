/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.webstore.jpa.pojo;

import java.io.Serializable;


/**
 *
 * @author guiovanny
 */

public class Secciones implements Serializable {

   static final long serialVersionUID = 1L;
    
    Integer idseccion;
   
     String nombre;
   
    String nombrevisual;
   
     boolean estado;

    Integer permisosCollection;

    Integer moduloxseccionxsubseccionCollection;

    public Secciones() {
    }

    public Secciones(Integer idseccion) {
        this.idseccion = idseccion;
    }

    public Secciones(Integer idseccion, String nombre, String nombrevisual, boolean estado) {
        this.idseccion = idseccion;
        this.nombre = nombre;
        this.nombrevisual = nombrevisual;
        this.estado = estado;
    }

	public Integer getIdseccion() {
		return idseccion;
	}

	public void setIdseccion(Integer idseccion) {
		this.idseccion = idseccion;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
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

	public Integer getPermisosCollection() {
		return permisosCollection;
	}

	public void setPermisosCollection(Integer permisosCollection) {
		this.permisosCollection = permisosCollection;
	}

	public Integer getModuloxseccionxsubseccionCollection() {
		return moduloxseccionxsubseccionCollection;
	}

	public void setModuloxseccionxsubseccionCollection(Integer moduloxseccionxsubseccionCollection) {
		this.moduloxseccionxsubseccionCollection = moduloxseccionxsubseccionCollection;
	}

	@Override
	public String toString() {
		return "Secciones [idseccion=" + idseccion + ", nombre=" + nombre + ", nombrevisual=" + nombrevisual
				+ ", estado=" + estado + ", permisosCollection=" + permisosCollection
				+ ", moduloxseccionxsubseccionCollection=" + moduloxseccionxsubseccionCollection + "]";
	}



   
    
}
