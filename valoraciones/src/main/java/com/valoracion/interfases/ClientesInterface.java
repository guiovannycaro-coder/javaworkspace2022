package com.valoracion.interfases;

import java.util.List;

import com.valoraciones.Models.Clientes;

public interface ClientesInterface {
	List<Clientes> devolverListaClientes() throws Exception;

	List<Clientes> devolverClienteById(int id)  throws Exception;

	Clientes buscarClientePorDato(Clientes datos)  throws Exception;
	 
	 boolean agregarCliente(Clientes clientes)  throws Exception;

	 boolean actualizarCliente(Clientes clientes)  throws Exception;

	 boolean eliminarCliente(int id)  throws Exception;
}
