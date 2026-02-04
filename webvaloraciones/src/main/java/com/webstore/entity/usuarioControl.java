package com.webstore.entity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;

import com.webstore.facade.entity.UsuarioFacade;
import com.webstore.jpa.pojo.Usuarios;

@ManagedBean(name = "usuarioControl")
@RequestScoped
public class usuarioControl {
	
	 Usuarios  obj = null;

	  UsuarioFacade usuarioFacade = new UsuarioFacade();
	  
	    String pass1;
	    String pass2;
	  
	    String con_correo;
	    String antcontra;
	    String contra;
	    String con_contra;
	    String perfil;
	    String idpersona;
	    String isActivo;

	    String modulo;
	    String seccion;
	    String subseccion;
	    String consulta;
	    String ingreso;
	    String edicion;
	    String busqueda;
	    String desactivacion;

	    String nomusuario;
	    
	    
	  
	    public String getPass1() {
			return pass1;
		}

		public void setPass1(String pass1) {
			this.pass1 = pass1;
		}

		public String getPass2() {
			return pass2;
		}

		public void setPass2(String pass2) {
			this.pass2 = pass2;
		}

		public String getNomusuario() {
	        return nomusuario;
	    }

	    public void setNomusuario(String nomusuario) {
	        this.nomusuario = nomusuario;
	    }

	    List<Usuarios> lstusuarios = new ArrayList<>();


	    public List<Usuarios> getLstusuarios() {
	        return lstusuarios;
	    }

	    public void setLstusuarios(List<Usuarios> lstusuarios) {
	        this.lstusuarios = lstusuarios;
	    }

	    String usuario;

	    public String getUsuario() {
	        return usuario;
	    }

	    public void setUsuario(String usuario) {
	        this.usuario = usuario;
	    }

	    String[] modulos;

	    public String[] getModulos() {
	        return modulos;
	    }

	    public void setModulos(String[] modulos) {
	        this.modulos = modulos;
	    }

	    public String getModulosString() {
	        return "Tus colores preferidos: " + Arrays.toString(modulos);
	    }

	    public String getIsActivo() {
	        return isActivo;
	    }

	    public void setIsActivo(String isActivo) {
	        this.isActivo = isActivo;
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

	    public String getSubseccion() {
	        return subseccion;
	    }

	    public void setSubseccion(String subseccion) {
	        this.subseccion = subseccion;
	    }

	    public String getConsulta() {
	        return consulta;
	    }

	    public void setConsulta(String consulta) {
	        this.consulta = consulta;
	    }

	    public String getIngreso() {
	        return ingreso;
	    }

	    public void setIngreso(String ingreso) {
	        this.ingreso = ingreso;
	    }

	    public String getEdicion() {
	        return edicion;
	    }

	    public void setEdicion(String edicion) {
	        this.edicion = edicion;
	    }

	    public String getBusqueda() {
	        return busqueda;
	    }

	    public void setBusqueda(String busqueda) {
	        this.busqueda = busqueda;
	    }

	    public String getDesactivacion() {
	        return desactivacion;
	    }

	    public void setDesactivacion(String desactivacion) {
	        this.desactivacion = desactivacion;
	    }

	    public String getIdpersona() {
	        return idpersona;
	    }

	    public void setIdpersona(String idpersona) {
	        this.idpersona = idpersona;
	    }

	    public String getPerfil() {
	        return perfil;
	    }

	    public void setPerfil(String perfil) {
	        this.perfil = perfil;
	    }

	    public String getCon_correo() {
	        return con_correo;
	    }

	    public void setCon_correo(String con_correo) {
	        this.con_correo = con_correo;
	    }

	    public String getAntcontra() {
	        return antcontra;
	    }

	    public void setAntcontra(String antcontra) {
	        this.antcontra = antcontra;
	    }

	    public String getContra() {
	        return contra;
	    }

	    public void setContra(String contra) {
	        this.contra = contra;
	    }

	    public String getCon_contra() {
	        return con_contra;
	    }

	    public void setCon_contra(String con_contra) {
	        this.con_contra = con_contra;
	    }

	    String redirigir;

	    public String getRedirigir() {
	        return redirigir;
	    }

	    public void setRedirigir(String redirigir) {
	        this.redirigir = redirigir;
	    }

	    public usuarioControl() {
	      
	    }
	
	 public void validarPrimerIngreso(Long idusuario) {
	     obj = usuarioFacade.findBylogId(idusuario);
        System.err.println("primer ingreso " + obj.getIdusuario());
	        if (obj != null) {
	            redirigir = "true";
	            System.out.println(" rta:    " + redirigir);
	        } else {
	            redirigir = "false";
	        }

	    }
	 
	    
	    public void recuperarpass() {
	        StringBuilder err = new StringBuilder(); 

	    }

}
