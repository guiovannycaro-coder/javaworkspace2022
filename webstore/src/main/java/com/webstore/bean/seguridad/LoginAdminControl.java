package com.webstore.bean.seguridad;

import com.webstore.util.HashUtil;
import com.webstore.control.general.FacesUtil;
import com.webstore.facade.entity.UsuarioFacade;
import com.webstore.models.Usuarios;

import java.io.Serializable;
import java.util.List;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

@ManagedBean(name = "loginAdminControl")
@SessionScoped
public class LoginAdminControl {


    UsuarioFacade usuarioFacade = new UsuarioFacade();
    
    Usuarios usLog;
    boolean successful = false;
    String userName;
    String password;
    
    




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

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }




    public void validaIngreso() {
        
       
       

       usLog = usuarioFacade.validarUsuario(userName,password);
	
		 if (userName.equals("")) {
	            FacesUtil.currentInstance().msgError("ALERTA: ", "¡Debe ingresar un Usuario!");
	            return;
	        }
		 
		 if (password.equals("")) {
	            FacesUtil.currentInstance().msgError("ALERTA: ", "¡Debe ingresar una Contraseña !");
	            return;
	        }
		 
		 if (usLog == null) {
	            FacesUtil.currentInstance().msgError("ALERTA: ", "¡Debe Completar Los Campos !");
	            return;
	        }
		 
		  if (!usLog.getIsActivo() == false) {
	            FacesUtil.currentInstance().msgError("ALERTA: ", "¡Usuario Inactivo!");
	            return;
	        }
		  
		  if (!usLog.getContrasena().equals(password)) {
	            FacesUtil.currentInstance().msgError("ALERTA: ", "¡Usuario y/o Contraseña incorrecto!");
	            return;
	        }
		 
		 successful =true;
    }
    
  
    public void salir() {
        usLog = null;
        successful = false;
    }
    
    public boolean isSessionValida() {
        if (usLog != null && successful) {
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
