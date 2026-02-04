package com.webstore.facade.entity;


import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.webstore.util.executeQueryBD;
import com.webstore.interfases.ClientesInterface;
import com.webstore.models.Clientes;
public class ClientesFacade implements ClientesInterface{

	executeQueryBD query = new executeQueryBD();
	ResultSet resulSelect;
	boolean validaIngreso = false;
	
	Clientes cli = null;
	
	@Override
	public List<Clientes> devolverListaClientes()  {
		ArrayList<Clientes> list = new ArrayList<>();
		
		try {
			
			String sql = "select * from clientes";
			System.out.println(sql);
			resulSelect = query.executeSelectBd(sql);
			
			while (resulSelect.next()) {
				Clientes cli = new Clientes();
				cli.setIdClientes(resulSelect.getInt("idclientes"));
				cli.setNombres(resulSelect.getString("nombres"));
				cli.setTipoDocumento(resulSelect.getString("tipodocumento"));
				cli.setNumDocumento(resulSelect.getString("numdocumento"));
				cli.setNumTelefono(resulSelect.getString("numtelefono"));
				cli.setEmail(resulSelect.getString("email"));
				cli.setDireccion(resulSelect.getString("direccion"));
				cli.setNumTelefono2(resulSelect.getString("numtelefono2"));
				cli.setIdCiudad(resulSelect.getInt("idciudad"));
				
				
				list.add(cli);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return list;
	}

	@Override
	public Clientes devolverClienteById(int id)  {
		ArrayList<Clientes> list = new ArrayList<>();
		
	
		String sql = "select * from clientes where idclientes = " + id + "";
	
		try {
			resulSelect = query.executeSelectBd(sql);
			while (resulSelect.next()) {
				cli = new Clientes();
				cli.setIdClientes(resulSelect.getInt("idclientes"));
				cli.setNombres(resulSelect.getString("nombres"));
				cli.setTipoDocumento(resulSelect.getString("tipodocumento"));
				cli.setNumDocumento(resulSelect.getString("numdocumento"));
				cli.setNumTelefono(resulSelect.getString("numtelefono"));
				cli.setEmail(resulSelect.getString("email"));
				cli.setDireccion(resulSelect.getString("direccion"));
				cli.setNumTelefono2(resulSelect.getString("numtelefono2"));
				cli.setIdCiudad(resulSelect.getInt("idciudad"));
			
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return cli;
	}

	@Override
	public Clientes buscarClientePorDato(Clientes datos) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean agregarCliente(Clientes cli)  {
	
		String sql = "insert into  clientes (nombres,tipodocumento,numdocumento,numtelefono,email,direccion,numtelefono2,idciudad" + ") "
		+ "values(" + "'"
				+ cli.getNombres() + "','" + cli.getTipoDocumento() + "','" + cli.getNumDocumento() + "','" + cli.getNumTelefono()
				+ "','" + cli.getEmail() + "','" + cli.getDireccion() +"','" + cli.getNumTelefono2() +"','" + cli.getIdCiudad() +"')";
	
	    System.err.println("CONSULTA " + sql);
		boolean rpt;
		try {
			rpt = query.executeUpdateBd(sql);
			if (rpt = true) {
				validaIngreso = true;
			} else {
				validaIngreso = false;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return validaIngreso;
	}

	@Override
	public boolean actualizarCliente(Clientes clie) {
	
		String sql = "Update   clientes SET " + "nombres = '" + clie.getNombres() + "'," + "tipodocumento = '"
				+ clie.getTipoDocumento() + "'," + "numdocumento = '" + clie.getNumDocumento() + "'," + "numtelefono = '" + clie.getNumTelefono() +"' ,"
				+ " email = '" + clie.getEmail() + "'," + "direccion= '" + clie.getDireccion() + "',"
				+ " numtelefono2 = '" + clie.getNumTelefono2() + "'," + "idciudad= '" + clie.getIdCiudad() + "'"
				+ "  WHERE idclientes = " + clie.getIdClientes() + " ";
    System.err.println("CONSULTA " + sql);
		boolean rpt;
		try {
			rpt = query.executeUpdateBd(sql);
			if (rpt = true) {
				validaIngreso = true;
			} else {
				validaIngreso = false;
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return validaIngreso;
	}

	@Override
	public boolean eliminarCliente(int id) {
		
		String sql = "Delete from  clientes "
				+ " WHERE idclientes = " + id + " ";
	 
		boolean rpt;
		try {
			rpt = query.executeUpdateBd(sql);
			if (rpt = true) {
				validaIngreso = true;
			} else {
				validaIngreso = false;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return validaIngreso;
	}

}
