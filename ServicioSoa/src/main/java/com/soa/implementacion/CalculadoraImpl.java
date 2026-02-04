package com.soa.implementacion;

import javax.jws.WebService;

import com.soa.interfases.Calculadora;

@WebService(endpointInterface="com.soa.interfases.Calculadora")
public class CalculadoraImpl implements Calculadora{

	@Override
	public double operacion(int opcion, int valor1, int valor2) {
		double resultado=0;
		
		switch(opcion) {
		case 1:
			resultado =	valor1 + valor2;
		  break;
		case 2:
			resultado =	valor1 - valor2;
		  break;
		case 3:
			resultado =	valor1 * valor2;
		  break;
		case 4:
			resultado =	valor1 / valor2;
		  break;
		}
		
		
		return resultado;
	}

}
