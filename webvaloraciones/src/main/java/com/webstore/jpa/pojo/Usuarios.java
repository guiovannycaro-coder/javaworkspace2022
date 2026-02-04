package com.webstore.jpa.pojo;

import java.io.Serializable;
import java.util.Date;




public class Usuarios implements Serializable{

	 private static final long serialVersionUID = 1L;
	 
	   
	  Integer idusuario;
	  
	  
	    String username;
	   
	    String contrasena;
	 
	    Date updatedAt;
	    
	     boolean isActivo;
	    
	   
	    private Boolean isCambiarcontrasena;
	   
	    private Integer idpersona;
	    
	    public Usuarios() {
	    }

	    public Usuarios(Integer idusuario) {
	        this.idusuario = idusuario;
	    }

	    public Usuarios(Integer idusuario, String username, String contrasena, Date updatedAt, boolean isActivo) {
	        this.idusuario = idusuario;
	        this.username = username;
	        this.contrasena = contrasena;
	        this.updatedAt = updatedAt;
	        this.isActivo = isActivo;
	    }

		public Integer getIdusuario() {
			return idusuario;
		}

		public void setIdusuario(Integer idusuario) {
			this.idusuario = idusuario;
		}

		public String getUsername() {
			return username;
		}

		public void setUsername(String username) {
			this.username = username;
		}

		public String getContrasena() {
			return contrasena;
		}

		public void setContrasena(String contrasena) {
			this.contrasena = contrasena;
		}

		public Date getUpdatedAt() {
			return updatedAt;
		}

		public void setUpdatedAt(Date updatedAt) {
			this.updatedAt = updatedAt;
		}

		public boolean getisActivo() {
			return isActivo;
		}

		public void setActivo(boolean isActivo) {
			this.isActivo = isActivo;
		}

		public Boolean getIsCambiarcontrasena() {
			return isCambiarcontrasena;
		}

		public void setIsCambiarcontrasena(Boolean isCambiarcontrasena) {
			this.isCambiarcontrasena = isCambiarcontrasena;
		}

		public Integer getIdpersona() {
			return idpersona;
		}

		public void setIdpersona(Integer idpersona) {
			this.idpersona = idpersona;
		}

		@Override
		public String toString() {
			return "Usuario [idusuario=" + idusuario + ", username=" + username + ", contrasena=" + contrasena
					+ ", updatedAt=" + updatedAt + ", isActivo=" + isActivo + ", isCambiarcontrasena="
					+ isCambiarcontrasena + ", idpersona=" + idpersona + "]";
		}
	    
	    
	    
}

