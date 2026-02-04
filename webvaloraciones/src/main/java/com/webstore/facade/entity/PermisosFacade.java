package com.webstore.facade.entity;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.webstore.jpa.pojo.Modulos;
import com.webstore.jpa.pojo.Moduloxseccionxsubseccion;
import com.webstore.jpa.pojo.Permisos;
import com.webstore.util.executeQueryBD;

public class PermisosFacade {

	executeQueryBD query = new executeQueryBD();
	ResultSet resulSelect;
	
	 public List<Permisos> ModulosPermisos(String idusuario, String attrOrder, String ascDesc) {
		  List<Permisos> lstR = new ArrayList<>();
	        String sql = "SELECT "
	                + " permisos.idmodulo ,"
	                + " permisos.modulo ,"
	                + " modulos.nombre ,"
	                + " modulos.imagen,"
	                + " modulos.nombrevisual ,"
	                + " modulos.url,"
	                + " modulos.estado"
	                + " from permisos "
	                + " join modulos on permisos.idmodulo = modulos.idmodulo"
	                + " where permisos.idusuario = '" + idusuario + "' and "
	                + " modulos.estado = 'true' and permisos.modulo = 'true'"
	                + " group by(permisos.idmodulo,permisos.modulo,modulos.nombre,modulos."
	                + "imagen,modulos.url,modulos.nombrevisual,modulos.estado)";

	    	System.err.println("consulta " + sql);
	    	
	      
	        
	        try {

				resulSelect = query.executeSelectBd(sql);

			
				while (resulSelect.next()) {

					Permisos p = new Permisos();
					p.setIdmodulo(Integer.parseInt(resulSelect.getString(0)));
					p.setModulo(Boolean.parseBoolean(resulSelect.getString(1)));
					
					Modulos m = new Modulos();
					m.setNombre(resulSelect.getString(2));
					m.setImagen(resulSelect.getString(3));
					m.setNombrevisual(resulSelect.getString(4));;
					m.setUrl(resulSelect.getString(5));
					m.setEstado(Boolean.parseBoolean(resulSelect.getString(6)));
					lstR.add(p);
					lstR.addAll(m);
				}
			} catch (Exception e) {

				e.printStackTrace();
			}
			return lstR;
	        
	        
	    }
}
