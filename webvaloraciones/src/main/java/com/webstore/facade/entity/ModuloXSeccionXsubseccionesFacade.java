package com.webstore.facade.entity;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.webstore.jpa.pojo.Moduloxseccionxsubseccion;
import com.webstore.util.executeQueryBD;

public class ModuloXSeccionXsubseccionesFacade {

	executeQueryBD query = new executeQueryBD();
	ResultSet resulSelect;

	public List<Moduloxseccionxsubseccion> TodosLasSecciones(String attrOrder, String ascDesc) {

		String sql = "SELECT " + " Moduloxseccionxsubseccion.idmodseccionsubseccion," + " secciones.idseccion,"
				+ " secciones.nombre as nombre_seccion," + " subsecciones.nombrevisual, " + " subsecciones.estado, "
				+ " modulos.idmodulo," + " modulos.nombre as nombre_modulo," + " subsecciones.idsubseccion,"
				+ " subsecciones.nombre as nombre_subseccion" + " from moduloxseccionxsubseccion "
				+ " join  modulos on moduloxseccionxsubseccion.idmodulo = modulos.idmodulo"
				+ " join secciones on moduloxseccionxsubseccion.idseccion = secciones.idseccion"
				+ " join subsecciones on moduloxseccionxsubseccion.idsubseccion = subsecciones.idsubseccion"
				+ " where modulos.estado = 'true' and secciones.estado = 'true' and subsecciones.estado = 'true' "
				+ " ORDER BY subsecciones." + attrOrder + " " + ascDesc;

		List<Moduloxseccionxsubseccion> lstR = new ArrayList<>();

		try {

			resulSelect = query.executeSelectBd(sql);

			System.err.println("consulta " + sql);
			while (resulSelect.next()) {

				Moduloxseccionxsubseccion m = new Moduloxseccionxsubseccion();
				m.setIdmodseccionsubseccion(Integer.parseInt(resulSelect.getString(0)));
				m.setIdmodulo(Integer.parseInt(resulSelect.getString(1)));
				m.setIdseccion(Integer.parseInt(resulSelect.getString(2)));
				m.setIdsubseccion(Integer.parseInt(resulSelect.getString(3)));
				lstR.add(m);
			}
		} catch (Exception e) {

			e.printStackTrace();
		}
		return lstR;
	}

}
