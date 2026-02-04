package com.gestion.comercio.infrastructure.config;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * enum para relacionar las rutas de los servicios rest con el recurso 
 */
@SuppressWarnings("all") // Los endpoints se pueden repetir, porque hay servicios REST llamados desde varias consultas.
public enum ServicioRestRecursoEnum {

	USUARIOS(
			 "/gsttionOl/AppAdmin/Seguridad/Versiones",
			"/gsttionOl/AppAdmin/Seguridad/authenticate",
			"/gsttionOl/AppAdmin/Seguridad/token/update",
			"/gsttionOl/AppAdmin/Seguridad/token/logout",
			"/gsttionOl/AppAdmin/Usuarios/listarUsuarios",
			"/gsttionOl/AppAdmin/Usuarios/listarRolesxUsuarios",
			"/gsttionOl/AppAdmin/Usuarios/crearUsuario",
			"/gsttionOl/AppAdmin/Usuarios/crearEditar",
			"/gsttionOl/AppAdmin/Usuarios/crearEliminar",
			"/gsttionOl/AppAdmin/Usuarios/activardesactivarusuario", 
			"/gsttionOl/AppAdmin/Usuarios/asociarRoles", 
			"/gsttionOl/AppAdmin/Usuarios/desasociarRolUsuario",
			"/gsttionOl/AppAdmin/Roles/listarRoles", 
			"/gsttionOl/AppAdmin/Roles/crearRol",		
			"/gsttionOl/AppAdmin/Roles/cambiarEstado"	
			),
	LOGIN( 
			"/gsttionOl/AppAdmin/Seguridad/authenticate",
			"/gsttionOl/AppAdmin/Seguridad/token/update",
			"/gsttionOl/AppAdmin/Seguridad/token/logout",
			"/gsttionOl/AppAdmin/Usuarios/listarUsuarios",
			"/gsttionOl/AppAdmin/Usuarios/listarRolesxUsuarios",
			"/gsttionOl/AppAdmin/Usuarios/crearUsuario",
			"/gsttionOl/AppAdmin/Usuarios/activardesactivarusuario",
			"/gsttionOl/AppAdmin/Usuarios/asociarRoles", 
			"/gsttionOl/AppAdmin/Usuarios/desasociarRolUsuario",
			 "/gsttionOl/AppAdmin/Seguridad/Versiones"
			),
	ROLES("/gsttionOl/AppAdmin/Seguridad/authenticate",
			"/gsttionOl/AppAdmin/Seguridad/token/update",
			"/gsttionOl/AppAdmin/Seguridad/token/logout",
			"/gsttionOl/AppAdmin/Usuarios/listarUsuarios",
			"/gsttionOl/AppAdmin/Usuarios/listarRolesxUsuarios",
			"/gsttionOl/AppAdmin/Usuarios/crearUsuario",	
			"/gsttionOl/AppAdmin/Usuarios/activardesactivarusuario", 
			"/gsttionOl/AppAdmin/Usuarios/asociarRoles", 
			"/gsttionOl/AppAdmin/Usuarios/desasociarRolUsuario",
			"/gsttionOl/AppAdmin/Roles/listarRoles", 
			"/gsttionOl/AppAdmin/Roles/crearRol",
            "/gsttionOl/AppAdmin/Roles/cambiarEstado",
			"/gsttionOl/AppAdmin/Usuarios/desasociarRolUsuario"),
	KEYS("/gsttionOl/AppAdmin/Seguridad/authenticate",
			"/gsttionOl/AppAdmin/Seguridad/token/update",
			"/gsttionOl/AppAdmin/Seguridad/token/logout",
			"/gsttionOl/AppAdmin/Usuarios/listarUsuarios",
			"/gsttionOl/AppAdmin/Usuarios/asociarRoles", 
			"/gsttionOl/AppAdmin/Usuarios/crearUsuario",
			"/gsttionOl/AppAdmin/Usuarios/activardesactivarusuario"
			),
	CONS_CIUDADES("/gsttionOl/ciudades/ConsCiudades/CiudadesById",
			"/gsttionOl/ciudades/ConsCiudades/CiudadesCrear",
			"/gsttionOl/ciudades/ConsCiudades/CiudadesEditar",
			"/gsttionOl/ciudades/ConsCiudades/CiudadesEliminar",
			"/gsttionOl/ciudades/ConsCiudades/CiudadesListar"
			),
	CONS_COMERCIANTES("/gsttionOl/comerciantes/Comerciantes/ComercianteById",
			"/gsttionOl/comerciantes/Comerciantes/ComercianteCrear",
			"/gsttionOl/comerciantes/Comerciantes/ComercianteEditar",
			"/gsttionOl/comerciantes/Comerciantes/ComercianteEliminar",
			"/gsttionOl/comerciantes/Comerciantes/ComercianteListar"
			),
	CONS_DEPARTAMENTOESTADO("/gsttionOl/depestado/ConsDepestado/DepestadoById", 
			"/gsttionOl/depestado/ConsDepestado/DepestadoCrear",
			"/gsttionOl/depestado/ConsDepestado/DepestadoEditar", 
			"/gsttionOl/depestado/ConsDepestado/DepestadoEliminar", 
			"/gsttionOl/depestado/ConsDepestado/DepestadoListar"
	),	
	CONS_ESTABLECIMIENTO("/gsttionOl/establecimiento/ConsEstablecimiento/EstablecimientoById", 
			"/gsttionOl/establecimiento/ConsEstablecimiento/EstablecimientoCrear",
			"/gsttionOl/establecimiento/ConsEstablecimiento/EstablecimientoEditar", 
			"/gsttionOl/establecimiento/ConsEstablecimiento/EstablecimientoBEliminar", 
			"/gsttionOl/establecimiento/ConsEstablecimiento/EstablecimientoListar"
	),	
	CONS_ESTAXCOMERCIANTE("/gsttionOl/estaxcomer/Estacomer/EstacomerById", 
			"/gsttionOl/estaxcomer/Estacomer/EstacomerCrear",
			"/gsttionOl/estaxcomer/Estacomer/EstacomerEditar",
			"/gsttionOl/estaxcomer/Estacomer/EstacomerEliminar",	
			"/gsttionOl/estaxcomer/Estacomer/EstacomerListar"
			),		
	CONS_PAIS("/gsttionOl/pais/ConsPais/PaisById",
			"/gsttionOl/pais/ConsPais/PaisCrear",
			"/gsttionOl/pais/ConsPais/PaisEditar",
			"/gsttionOl/pais/ConsPais/PaisEliminar",
			"/gsttionOl/pais/ConsPais/PaisListar"
			),
	CONS_ROLES(
			"/gsttionOl/roles/ConsRoles/RolesById",
			"/gsttionOl/roles/ConsRoles/RolesCrear",
			"/gsttionOl/roles/ConsRoles/RolesEditar",
			"/gsttionOl/roles/ConsRoles/RolesEliminar",
			"/gsttionOl/roles/ConsRoles/RolesListar"
			);



	private List<String> request;

	ServicioRestRecursoEnum(String... requests) {
		this.request = Arrays.asList(requests);
	}

	public List<String> getRequest() {
		return request;
	}

	public static List<String> getRequestByRecurso(String recurso) {
		for (ServicioRestRecursoEnum req : values()) {
			if (recurso.equalsIgnoreCase(req.name())) {
				return req.getRequest();
			}
		}
		return null;
	}

	/**
	 * dados los recursos de seguridad y el request de la peticion, se busca el request para hallar el recurso, 
	 * si el recurso existe entre los traidos por el token autoriza la peticion
	 * @param recursos
	 * @param request
	 * @return
	 */
	public static Boolean requestValido(List<String> recursos, String request) {
		for (ServicioRestRecursoEnum req : values()) {
			for (String path : req.getRequest()) {
				Pattern pat = Pattern.compile("/{0,1}" + path + "$");
				Matcher mat = pat.matcher(request);
				if (mat.find() && recursos.contains(req.name())) {
					return true;
				}
			}
		}
		return false;
	}
}
