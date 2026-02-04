package com.gestion.infraestructure.security;

import java.io.Serializable;

/**
 * Data transfer object encargado de encapsular la forma en que va ir construido
 * el objeto del response SOLO para el token
 * Ejemplo del request entonces:
 * {
 * 		jwttoken: "token"
 * }
 * @author GML0428
 *
 */
public class JwtResponse implements Serializable 
{

	private static final long serialVersionUID = -8091879091924046844L;
	private final String jwttoken;

	/**
	 * 
	 * @param jwttoken
	 */
	public JwtResponse(String jwttoken) 
	{
		this.jwttoken = jwttoken;
	}

	/**
	 * 
	 * @return
	 */
	public String getToken() 
	{
		return this.jwttoken;
	}
}