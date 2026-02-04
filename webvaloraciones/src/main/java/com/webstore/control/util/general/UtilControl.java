package com.webstore.control.util.general;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import com.webstore.util.EncryptionUtil;
import java.net.URLEncoder;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;
import javax.faces.context.FacesContext;
import javax.servlet.http.Cookie;
import nl.bitwalker.useragentutils.UserAgent;

import com.webstore.config.FacesUtil;
import com.webstore.properties.Propiedad;
/**
 *
 * @Guiovanny
 */
@ManagedBean
@RequestScoped
public class UtilControl{
	
    FacesUtil facesUtil = FacesUtil.currentInstance();
    String value;
	
	 public String getProtocolHostPortContext() {
	        // Obtener el contexto del servidor (protocol, host y puerto)
	        FacesContext facesContext = FacesContext.getCurrentInstance();
	        String scheme = facesContext.getExternalContext().getRequestScheme();
	        String serverName = facesContext.getExternalContext().getRequestServerName();
	        int serverPort = facesContext.getExternalContext().getRequestServerPort();
	        String contextPath = facesContext.getExternalContext().getRequestContextPath();

	        // Construir la URL
	        return scheme + "://" + serverName + ":" + serverPort + contextPath;
	    }
	 
	 public String getAppContext() {
	        // Solo devuelve el contexto de la aplicación
	        FacesContext facesContext = FacesContext.getCurrentInstance();
	        
	        return facesContext.getExternalContext().getRequestContextPath();
	    }

	 
	    public String getMsg() {
	        String msgRequest = facesUtil.getFacesParamValue("msg_");
	        String msgErrRequest = facesUtil.getFacesParamValue("msgErr_");
	        if (msgRequest != null && !msgRequest.trim().equals("")) {
	            facesUtil.msgOk("", msgRequest);
	        }
	        if (msgErrRequest != null && !msgErrRequest.trim().equals("")) {
	            facesUtil.msgError("", msgErrRequest);
	        }

	        return facesUtil.getMsgContent();
	    }

}
