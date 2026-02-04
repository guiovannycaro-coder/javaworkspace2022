package com.soa.servers;


import javax.xml.ws.Endpoint;

import com.soa.implementacion.CalculadoraImpl;
public class CalculadoraServer {

	public static void main(String[] args) {
		Endpoint.publish("http://localhost:8080/WS/Calculadora",new CalculadoraImpl());
	}
}
