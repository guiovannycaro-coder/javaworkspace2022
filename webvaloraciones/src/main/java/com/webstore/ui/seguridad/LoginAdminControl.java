package com.webstore.ui.seguridad;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import javax.faces.view.facelets.FaceletContext;

import com.webstore.config.FacesUtil;
import com.webstore.facade.entity.PermisosFacade;
import com.webstore.facade.entity.PersonaFacade;
import com.webstore.facade.entity.UsuarioFacade;
import com.webstore.jpa.pojo.Permisos;
import com.webstore.jpa.pojo.Persona;
import com.webstore.jpa.pojo.Usuarios;
import com.webstore.util.HashUtil;





@ManagedBean(name = "loginAdminControl")
@SessionScoped
public class LoginAdminControl implements Serializable{

	    UsuarioFacade usuarioFacade = new UsuarioFacade();
	    PersonaFacade personaFacade = new PersonaFacade();
	    PermisosFacade facadepermisos;
	    Usuarios usLog = new Usuarios();
		boolean successful = false;
	    String userName;
	    String password;
	    
	    List<Permisos> lstpermisos = new ArrayList<>();
	    
	    
	    public List<Permisos> getLstpermisos() {
	        return lstpermisos;
	    }

	    public void setLstpermisos(List<Permisos> lstpermisos) {
	        this.lstpermisos = lstpermisos;
	    }
	    
	    Persona persona  = new Persona();
	    
	 

		public boolean isSuccessful() {
			return successful;
		}

		public void setSuccessful(boolean successful) {
			this.successful = successful;
		}

		public Usuarios getUsLog() {
			return usLog;
		}

		public void setUsLog(Usuarios usLog) {
			this.usLog = usLog;
		}

		
		
	    
	    public Persona getPersona() {
			return persona;
		}

		public void setPersona(Persona persona) {
			this.persona = persona;
		}

		public void validaIngreso() {
	    	 successful = false;
	    	System.err.println("usuario " + usLog.getUsername());
	    	System.err.println("password " + usLog.getContrasena());
	    	Usuarios us;
	    	 us = usuarioFacade.buscarByLogin(usLog);
	    
	    	 usLog.setIdusuario(us.getIdusuario());
	    	 usLog.setIdpersona(us.getIdpersona());
	    	
	    	  if (usLog.getUsername().equals("")) {
	              FacesUtil.currentInstance().msgError("ALERTA: ", "¡Debe ingresar un Usuario!");
	              return;
	          }
	    	  
	    	   if (usLog.getContrasena().equals("")) {
	               FacesUtil.currentInstance().msgError("ALERTA: ", "¡Debe ingresar una Contraseña !");
	               return;
	           }
	    	   
	    	   if (usLog == null) {
	               FacesUtil.currentInstance().msgError("ALERTA: ", "¡Debe Completar Los Campos !");
	               return;
	           }
	    	   
	    
	    	   if (!us.getContrasena().equals(HashUtil.getMD5(usLog.getContrasena()))) {
	               FacesUtil.currentInstance().msgError("ALERTA: ", "¡Usuario y/o Contraseña incorrecto!");
	               return;
	           }
	    	   successful = true;
	    }
	    
	    public boolean isSessionValida() {
	        if (usLog != null && successful) {
	        	System.err.println("valida");
	            return true;
	        }
	        return false;
	    }
	    
	    public String validaSession() {
	        if (!isSessionValida()) {
	            FacesUtil.currentInstance().msgError("", "La sesión ha caducado !");
	            return "<script type='text/javascript'>document.location.href='" + FacesUtil.currentInstance().getProtocolHostPortContext() + "/app-admin/access.xhtml';</script>";
	        }
	        return null;
	    }
	    
	    
	    
	    public String obtenerDatosUsuario() {
	    	String dato = null;
	    	persona = personaFacade.buscarDatosUsuario(usLog.getIdpersona());
	    	
	    	 if (!persona.getIdpersona().equals("")) {
	              dato = persona.getNombres() +" " + persona.getApellidos();
	          }
	    	 
	    	 
	    	return dato;
	    	
	    }
	    
	    public void validarPermisosModulos() {
	 
	    	Usuarios u = usuarioFacade.identificaUsuario(usLog.getIdpersona());
	    	
	    	System.err.println("permisos" + u.getIdpersona() );
	        String idusuario = ""+u.getIdusuario();
	        System.err.println("usuario permiso " + idusuario );
	      //  lstpermisos = facadepermisos.ModulosPermisos(idusuario, "idpermiso", "DESC");
	    	
	    	
	    }
	    
	    
	    public String cerrarSession() {
	    	FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
	    	
	    	return "index?faces=redirect=true";
	    }
	    
	    public void salir() {
	        usLog.setContrasena("");
	        usLog.setUsername("");
	        successful = false;
	    }
	    
	    
}

