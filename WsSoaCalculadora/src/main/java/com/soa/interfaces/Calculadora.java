package com.soa.interfaces;

import javax.jws.webService;

@WebService
public interface Calculadora {
	public double operacion(int opcion,int valor1,int valor2 );
}
