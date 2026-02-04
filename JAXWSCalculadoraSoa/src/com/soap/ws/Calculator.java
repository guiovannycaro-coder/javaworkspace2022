package com.soap.ws;

import javax.jws.WebService;

@WebService
public interface Calculator {
	@WebMethod
	public double operacion(int opcion,int valor1,int valor2 );
}
