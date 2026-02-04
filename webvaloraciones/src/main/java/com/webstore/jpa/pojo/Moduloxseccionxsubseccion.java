package com.webstore.jpa.pojo;

import java.io.Serializable;

public class Moduloxseccionxsubseccion implements Serializable{

	private static final long serialVersionUID = 1L;
	

	    private Integer idmodseccionsubseccion;
	   
	    private Integer idmodulo;
	  
	    private Integer idseccion;
	   
	    private Integer idsubseccion;

		public Moduloxseccionxsubseccion() {
			
		}
		

		public Moduloxseccionxsubseccion(Integer idmodseccionsubseccion, Integer idmodulo, Integer idseccion,
				Integer idsubseccion) {
			this.idmodseccionsubseccion = idmodseccionsubseccion;
			this.idmodulo = idmodulo;
			this.idseccion = idseccion;
			this.idsubseccion = idsubseccion;
		}


		public Integer getIdmodseccionsubseccion() {
			return idmodseccionsubseccion;
		}


		public void setIdmodseccionsubseccion(Integer idmodseccionsubseccion) {
			this.idmodseccionsubseccion = idmodseccionsubseccion;
		}


		public Integer getIdmodulo() {
			return idmodulo;
		}


		public void setIdmodulo(Integer idmodulo) {
			this.idmodulo = idmodulo;
		}


		public Integer getIdseccion() {
			return idseccion;
		}


		public void setIdseccion(Integer idseccion) {
			this.idseccion = idseccion;
		}


		public Integer getIdsubseccion() {
			return idsubseccion;
		}


		public void setIdsubseccion(Integer idsubseccion) {
			this.idsubseccion = idsubseccion;
		}


		@Override
		public String toString() {
			return "Moduloxseccionxsubseccion [idmodseccionsubseccion=" + idmodseccionsubseccion + ", idmodulo="
					+ idmodulo + ", idseccion=" + idseccion + ", idsubseccion=" + idsubseccion + "]";
		}
	    
	    

}
