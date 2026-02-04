package com.webstore.ui.seguridad;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

import com.webstore.Models.Usuarios;
import com.webstore.controller.valoracionesController;
import com.webstore.config.FacesUtil;

@ManagedBean(name = "loginAdminControl")
@SessionScoped
public class LoginAdminControl {

	valoracionesController valoracionController = new valoracionesController();

	Usuarios usLog = new Usuarios();
	boolean successful = false;
	String userName;
	String password;
	int perfil =0;

	public Usuarios getUsLog() {
		return usLog;
	}

	public void setUsLog(Usuarios usLog) {
		this.usLog = usLog;
	}
	
	public boolean isSuccessful() {
		return successful;
	}

	public void setSuccessful(boolean successful) {
		this.successful = successful;
	}
	
	
	
	public int getPerfil() {
		return perfil;
	}

	public void setPerfil(int perfil) {
		this.perfil = perfil;
	}

	public void validaIngreso() {
		    successful = false;
	    	System.err.println("usuario " + usLog.getCorreo());
	    	System.err.println("password " + usLog.getPassword());
	    	perfil = valoracionController.validarUsuario(usLog.getCorreo(),usLog.getPassword());
	    	Usuarios us = new Usuarios();
	    	
	    	us.setPassword(usLog.getCorreo());
	    	if (usLog.getCorreo().equals("")) {
	              FacesUtil.currentInstance().msgError("ALERTA: ", "¡Debe ingresar un Usuario!");
	              return;
	          }
	    	
	    	if (usLog.getPassword() .equals("")) {
	               FacesUtil.currentInstance().msgError("ALERTA: ", "¡Debe ingresar una Contraseña !");
	               return;
	           }
	    	
	    	if (usLog == null) {
	               FacesUtil.currentInstance().msgError("ALERTA: ", "¡Debe Completar Los Campos !");
	               return;
	           }
	    	
	    	
	    	 if (!us.getPassword().equals(usLog.getPassword())) {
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
}
