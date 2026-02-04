package com.valoraciones.controller;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.valoracion.interfases.ClientesInterface;
import com.valoraciones.Models.Clientes;
import com.valoraciones.util.executeQueryBD;

public class ClientesController implements ClientesInterface {
	executeQueryBD query = new executeQueryBD();
	ResultSet resulSelect;

	@Override
	public List<Clientes> devolverListaClientes() throws Exception {
		ArrayList<Clientes> list = new ArrayList<>();
		String sql = "select * from clientes";
		resulSelect = query.executeSelectBd(sql);
		while (resulSelect.next()) {
			Clientes cli = new Clientes();
			cli.setNombres(resulSelect.getString("nombres"));
			cli.setFecha(resulSelect.getString("fecha"));
			cli.setCorreo(resulSelect.getString("correo"));
			cli.setId(resulSelect.getInt("id"));
			cli.setCodcliente(resulSelect.getInt("codcliente"));
			cli.setTipoidentificacion(resulSelect.getInt("tipoidentificacion"));
			cli.setTelefono(resulSelect.getString("telefono"));
		
			list.add(cli);
		}
		return list;
	}

	@Override
	public List<Clientes> devolverClienteById(int id) throws Exception {
		ArrayList<Clientes> list = new ArrayList<>();
		String sql = "select * from clientes where id = " + id + "";
		resulSelect = query.executeSelectBd(sql);
		while (resulSelect.next()) {
			Clientes cli = new Clientes();
			cli.setNombres(resulSelect.getString("nombres"));
			cli.setFecha(resulSelect.getString("fecha"));
			cli.setCorreo(resulSelect.getString("correo"));
			cli.setId(resulSelect.getInt("id"));
			cli.setCodcliente(resulSelect.getInt("codcliente"));
			cli.setTipoidentificacion(resulSelect.getInt("tipoidentificacion"));
			cli.setTelefono(resulSelect.getString("telefono"));
			list.add(cli);
		}
		return list;
	}

	@Override
	public Clientes buscarClientePorDato(Clientes datos) throws Exception {
		Clientes dato = null;

		return dato;
	}
	

	public Clientes buscarClientePorNombres(String datos) throws Exception {
		
	
		
		Clientes dato = null;
		String sql = "select * from clientes where nombres = '" + datos + "'";
		System.err.println("consulta: " + sql);
		resulSelect = query.executeSelectBd(sql);
		while (resulSelect.next()) {
			Clientes cli = new Clientes();
			cli.setNombres(resulSelect.getString("nombres"));
			cli.setFecha(resulSelect.getString("fecha"));
			cli.setCorreo(resulSelect.getString("correo"));
			cli.setId(resulSelect.getInt("id"));
			cli.setCodcliente(resulSelect.getInt("codcliente"));
			cli.setTipoidentificacion(resulSelect.getInt("tipoidentificacion"));
			cli.setTelefono(resulSelect.getString("telefono"));
			dato = cli;
		}
		return dato;
	}


	@Override
	public boolean agregarCliente(Clientes cli) throws Exception {
		boolean validaIngreso;
		String sql = "insert into  clientes (codCliente,nombres,fecha,correo,tipoIdentificacion,telefono" + ") " + "values(" + "'"
				+ cli.getCodcliente() + "','" + cli.getNombres() + "','" + cli.getFecha() + "','" + cli.getCorreo()
				+ "','" + cli.getTipoidentificacion() + "','" + cli.getTelefono() +"')";
	
	    System.err.println("CONSULTA " + sql);
		boolean rpt = query.executeUpdateBd(sql);
		if (rpt = true) {
			validaIngreso = true;
		} else {
			validaIngreso = false;
		}
		return validaIngreso;
	}

	@Override
	public boolean actualizarCliente(Clientes clie) throws Exception {
		boolean validaIngreso;
		String sql = "Update   clientes SET " + "CodCliente = '" + clie.getCodcliente() + "'," + "nombres = '"
				+ clie.getNombres() + "'," + "fecha = '" + clie.getFecha() + "'," + "correo = '" + clie.getCorreo() +"' ,"
				+ " tipoIdentificacion = '" + clie.getTipoidentificacion() + "'," + "telefono= '" + clie.getTelefono()
				+ "'" + " WHERE id = " + clie.getId() + " ";
    System.err.println("CONSULTA " + sql);
		boolean rpt = query.executeUpdateBd(sql);
		if (rpt = true) {
			validaIngreso = true;
		} else {
			validaIngreso = false;
		}
		return validaIngreso;
	}

	@Override
	public boolean eliminarCliente(int id) throws Exception {
		boolean validaIngreso;
		String sql = "Delete from  clientes "
				+ " WHERE id = " + id + " ";
	    System.err.println("CONSULTA " + sql);
		boolean rpt = query.executeUpdateBd(sql);
		if (rpt = true) {
			validaIngreso = true;
		} else {
			validaIngreso = false;
		}
		return validaIngreso;
	}

}
