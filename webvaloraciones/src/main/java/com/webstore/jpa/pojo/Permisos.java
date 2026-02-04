package com.webstore.jpa.pojo;

import java.io.Serializable;

public class Permisos implements Serializable {
	private static final long serialVersionUID = 1L;
	

 
    private Integer idpermiso;
  
    private boolean consulta;
 
    private boolean ingreso;

    private boolean eliminacion;
   
    private boolean edicion;
  

    private boolean buscar;

    private Boolean modulo;

 
    private Boolean subseccion;

    private Integer idmodulo;

    private Integer idperfil;

    private Integer idseccion;
 
    private Integer idsubsecccion;
  
    private Integer idusuario;

    public Permisos() {
    }

    public Permisos(Integer idpermiso, boolean consulta, boolean ingreso, boolean eliminacion, boolean edicion,
			boolean buscar, Boolean modulo, Boolean subseccion, Integer idmodulo, Integer idperfil, Integer idseccion,
			Integer idsubsecccion, Integer idusuario) {
		super();
		this.idpermiso = idpermiso;
		this.consulta = consulta;
		this.ingreso = ingreso;
		this.eliminacion = eliminacion;
		this.edicion = edicion;
		this.buscar = buscar;
		this.modulo = modulo;
		this.subseccion = subseccion;
		this.idmodulo = idmodulo;
		this.idperfil = idperfil;
		this.idseccion = idseccion;
		this.idsubsecccion = idsubsecccion;
		this.idusuario = idusuario;
	}

	public Permisos(Integer idpermiso) {
        this.idpermiso = idpermiso;
    }

	public Integer getIdpermiso() {
		return idpermiso;
	}

	public void setIdpermiso(Integer idpermiso) {
		this.idpermiso = idpermiso;
	}

	public boolean isConsulta() {
		return consulta;
	}

	public void setConsulta(boolean consulta) {
		this.consulta = consulta;
	}

	public boolean isIngreso() {
		return ingreso;
	}

	public void setIngreso(boolean ingreso) {
		this.ingreso = ingreso;
	}

	public boolean isEliminacion() {
		return eliminacion;
	}

	public void setEliminacion(boolean eliminacion) {
		this.eliminacion = eliminacion;
	}

	public boolean isEdicion() {
		return edicion;
	}

	public void setEdicion(boolean edicion) {
		this.edicion = edicion;
	}

	public boolean isBuscar() {
		return buscar;
	}

	public void setBuscar(boolean buscar) {
		this.buscar = buscar;
	}

	public Boolean getModulo() {
		return modulo;
	}

	public void setModulo(Boolean modulo) {
		this.modulo = modulo;
	}

	public Boolean getSubseccion() {
		return subseccion;
	}

	public void setSubseccion(Boolean subseccion) {
		this.subseccion = subseccion;
	}

	public Integer getIdmodulo() {
		return idmodulo;
	}

	public void setIdmodulo(Integer idmodulo) {
		this.idmodulo = idmodulo;
	}

	public Integer getIdperfil() {
		return idperfil;
	}

	public void setIdperfil(Integer idperfil) {
		this.idperfil = idperfil;
	}

	public Integer getIdseccion() {
		return idseccion;
	}

	public void setIdseccion(Integer idseccion) {
		this.idseccion = idseccion;
	}

	public Integer getIdsubsecccion() {
		return idsubsecccion;
	}

	public void setIdsubsecccion(Integer idsubsecccion) {
		this.idsubsecccion = idsubsecccion;
	}

	public Integer getIdusuario() {
		return idusuario;
	}

	public void setIdusuario(Integer idusuario) {
		this.idusuario = idusuario;
	}

	@Override
	public String toString() {
		return "Permisos [idpermiso=" + idpermiso + ", consulta=" + consulta + ", ingreso=" + ingreso + ", eliminacion="
				+ eliminacion + ", edicion=" + edicion + ", buscar=" + buscar + ", modulo=" + modulo + ", subseccion="
				+ subseccion + ", idmodulo=" + idmodulo + ", idperfil=" + idperfil + ", idseccion=" + idseccion
				+ ", idsubsecccion=" + idsubsecccion + ", idusuario=" + idusuario + "]";
	}
    
    
	
	
}
