package com.webstore.bean;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;
import javax.faces.context.FacesContext;

import com.webstore.control.general.FacesUtil;
import com.webstore.control.general.UtilControl;
import com.webstore.facade.entity.ClientesFacade;
import com.webstore.models.Clientes;

@ManagedBean(name = "clientesControl")
@RequestScoped
public class ClientesControl {

	ClientesFacade facade = new ClientesFacade();
	 FacesUtil facesUtil = FacesUtil.currentInstance();
	Clientes obj = new Clientes();
	boolean successful = false;
	String url ="";
	boolean regresar = false;
	List<Clientes> cli  = new ArrayList<>();
	
	String nombres;
	
	String data;
	
	Map<String, Object> sessionMap = FacesContext.getCurrentInstance().getExternalContext().getSessionMap();


	public Map<String, Object> getSessionMap() {
		return sessionMap;
	}

	public void setSessionMap(Map<String, Object> sessionMap) {
		this.sessionMap = sessionMap;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public boolean isRegresar() {
		return regresar;
	}

	public void setRegresar(boolean regresar) {
		this.regresar = regresar;
	}

	public String getData() {
		return data;
	}

	public void setData(String data) {
		this.data = data;
	}

	public String getNombres() {
		return nombres;
	}

	public void setNombres(String nombres) {
		this.nombres = nombres;
	}

	public List<Clientes> getCli() {
		return cli;
	}

	public void setCli(List<Clientes> cli) {
		this.cli = cli;
	}

	public Clientes getObj() {
		return obj;
	}

	public void setObj(Clientes obj) {
		this.obj = obj;
	}

	public boolean isSuccessful() {
		return successful;
	}

	public void setSuccessful(boolean successful) {
		this.successful = successful;
	}

	public List<Clientes> listarClientes() {

	

			return  facade.devolverListaClientes();
			
	
	}


	public String editarClientes(String id) {

		
	
		obj = facade.devolverClienteById(Integer.parseInt(id));
		
		if(obj == null ) {
			 url = facesUtil.getProtocolHostPortContext() + "/webstore/app-admin/clientes/clientes.xhtml";
		}else {
		
			sessionMap.put("clie", obj);
			
			 url = facesUtil.getProtocolHostPortContext() + "/webstore/app-admin/clientes/edit.xhtml";
			
		}
		
		
	
		return url;
	}
	



	public String agregarClientes(Clientes clie) {
		System.out.println("nombres " + clie.getNombres() );
		
		successful = facade.agregarCliente(clie);
		sessionMap.put("clie", null);
		if(successful == true) {
			data ="Los registros se insertaron de manera correcta";
		
		}else {
			data ="Los registros no se insertaron de manera correcta";
		
		}
		
		return data;

	}

	

	
	
	public String actualizarClientes(Clientes datos) {
	System.out.println("actializacion " + datos.getIdClientes());
		successful = facade.actualizarCliente(datos);
		if(successful == true) {
			data ="Los registros se editaron de manera correcta";
		}else {
			data ="Los registros no se editaron de manera correcta";
		}
		
		return data;

	}
	
	
	public String validarDato(String id) {
		sessionMap.put("id", id);
		 return  FacesUtil.currentInstance().getProtocolHostPortContext() + "/webstore/app-admin/clientes/drop.xhtml";
	}
	
	public String eliminarClientes(String idcliente) {
		
		
		successful = facade.eliminarCliente(Integer.parseInt(idcliente));
		if(successful == true) {
			data ="El  registro se elimino de manera correcta";
		
			 url =facesUtil.getProtocolHostPortContext() + "/webstore/app-admin/clientes/clientes.xhtml";
			
		}else {
			data ="El registro no se elimino de manera correcta";
		}
		
		return url;

	}
	
	 public String salir() {
		     obj = null;
	        successful = false;
	        regresar = true;
	        return "<script type='text/javascript'>document.location.href='" + FacesUtil.currentInstance().getProtocolHostPortContext() + "/webstore/app-admin/clientes/clientes.xhtml';</script>";
	    }

}
