package com.webstore.ui;


import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;

import org.springframework.context.annotation.Scope;

import com.webstore.properties.Propiedad;


@ManagedBean
@RequestScoped
public class ApplicacionInfo {

	private String slogan = "Sistema de Logueo";
	

	private String version = "Sistema de Logueo";
	
	private String versionUpdated = "Sistema de Logueo";
	
	Propiedad prop = Propiedad.getCurrentInstance();
	
	public String getSlogan() {
		return slogan;
	}

	public void setSlogan(String slogan) {
		this.slogan = slogan;
	}

	//VERSION
    public String getVersion() {
        return prop.getVersion();
    }

    public String getVersionUpdated() {
        return prop.getVersionUpdated();
    }

    //GLOBAL
    public String getPathTmp() {
        return prop.getPathTmp();
    }
	

	
}
