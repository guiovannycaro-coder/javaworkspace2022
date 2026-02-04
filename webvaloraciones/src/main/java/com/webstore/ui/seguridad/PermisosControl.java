package com.webstore.ui.seguridad;

import com.webstore.facade.entity.ModuloXSeccionXsubseccionesFacade;
import com.webstore.facade.entity.PermisosFacade;
import com.webstore.facade.entity.UsuarioFacade;
import com.webstore.jpa.pojo.Moduloxseccionxsubseccion;
import com.webstore.jpa.pojo.Permisos;
import com.webstore.jpa.pojo.Usuarios;
import java.util.ArrayList;
import java.util.List;
import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;
import javax.faces.model.SelectItem;

@ManagedBean(name = "PermisosControl")
@RequestScoped
public class PermisosControl {
	PermisosFacade facadepermisos;
	UsuarioFacade facadeusuario;
	ModuloXSeccionXsubseccionesFacade facademodxseccionxsub;

	List<Permisos> lstpermisos = new ArrayList<>();
	List<Permisos> lstsecciones = new ArrayList<>();
	List<Permisos> lstsubsecciones = new ArrayList<>();
	
	List<Moduloxseccionxsubseccion> lstmodsecsub = new ArrayList<>();

    String nombre;
    String imagen;
    String url;
    String nombrevisual;
    String estado;
    String modulo;

    String pmodulo;
    String seccion;
    String[] modulos;
    
    public List<Permisos> getLstsecciones() {
        return lstsecciones;
    }

    public void setLstsecciones(List<Permisos> lstsecciones) {
        this.lstsecciones = lstsecciones;
    }

    public List<Permisos> getLstsubsecciones() {
        return lstsubsecciones;
    }

    public void setLstsubsecciones(List<Permisos> lstsubsecciones) {
        this.lstsubsecciones = lstsubsecciones;
    }

    public String[] getModulos() {
        return modulos;
    }

    public String getPmodulo() {
        return pmodulo;
    }

    public void setPmodulo(String pmodulo) {
        this.pmodulo = pmodulo;
    }

    public void setModulos(String[] modulos) {
        this.modulos = modulos;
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

    public String getModulo() {
        return modulo;
    }

    public void setModulo(String modulo) {
        this.modulo = modulo;
    }

    public String getSeccion() {
        return seccion;
    }

    public void setSeccion(String seccion) {
        this.seccion = seccion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public List<Moduloxseccionxsubseccion> getLstmodsecsub() {
        return lstmodsecsub;
    }

    public void setLstmodsecsub(List<Moduloxseccionxsubseccion> lstmodsecsub) {
        this.lstmodsecsub = lstmodsecsub;
    }

    public List<Permisos> getLstpermisos() {
        return lstpermisos;
    }

    public void setLstpermisos(List<Permisos> lstpermisos) {
        this.lstpermisos = lstpermisos;
    }
    
    public void RecuperaSubsecciones() {

        lstmodsecsub = facademodxseccionxsub.TodosLasSecciones("idsubseccion", "DESC");
    }
	
    public void validarPermisosModulos(Integer idpersona) {
    	   System.err.println("valida permisos "  + idpersona );
      Usuarios u = facadeusuario.identificaUsuario(idpersona);
        
       // System.err.println("permisos" + u.getIdpersona() );
      /*  String idusuario = ""+u.getIdusuario();
        lstpermisos = facadepermisos.ModulosPermisos(idusuario, "idpermiso", "DESC");*/
    }
}
