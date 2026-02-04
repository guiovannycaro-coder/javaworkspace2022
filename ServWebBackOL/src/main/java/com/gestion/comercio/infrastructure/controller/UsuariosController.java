package com.gestion.comercio.infrastructure.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.MediaType;

import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.gestion.comercio.application.interfases.dto.UsuariosInterfaceImpl;
import com.gestion.comercio.application.interfases.sevice.dto.UsuariosService;
import com.gestion.comercio.domain.models.Usuarios;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.gestion.comercio.domain.utils.ExceptionUtil;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/gsttionOl/AppAdmin/Usuarios")
public class UsuariosController implements UsuariosService{

	protected final Log log = LogFactory.getLog(this.getClass());
	@Override
	public boolean crearUsuarios(Usuarios datos)  {
		// TODO Auto-generated method stub
		return false;
	}

	@GetMapping(value = "/listarUsuarios", produces = MediaType.APPLICATION_JSON_VALUE)
	@Override
	public List<Usuarios> listarTodosUsuarios() {
		
		UsuariosInterfaceImpl service = new UsuariosInterfaceImpl();
		try {
		return service.devolverTodas();
		} catch (Exception e) {
			log.error(ExceptionUtil.format(e));
			return Collections.emptyList();
		}
	}

	@Override
	public boolean actualizarUsuarios(Usuarios datos) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean eliminarUsuarios(String integer)  {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Usuarios buscarUsuariosId(Usuarios integer)  {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Usuarios> buscarCampoUsuarios(Usuarios filtro)  {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Usuarios> buscarUsuariosNombre(String nombre)  {
		// TODO Auto-generated method stub
		return null;
	}

}
