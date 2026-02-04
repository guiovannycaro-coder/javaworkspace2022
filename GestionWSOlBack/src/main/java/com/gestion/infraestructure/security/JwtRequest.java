package com.gestion.infraestructure.security;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.io.Serializable;

/**
 * Data transfer object encargado de encapsular la forma en que debe venir construido
 * el objeto del request
 * Ejemplo del request entonces:
 * {
 * 		username: "username",
 *      password: "password"
 * }
 * @author GML0428
 *
 */
public class JwtRequest implements Serializable
{

	private static final long serialVersionUID = 5926468583005150707L;
	
	private String username;
	private String password;

	//Necesario para el JSONParsing
	public JwtRequest(){}

	/**
	 * 
	 * @param username
	 * @param password
	 */
	public JwtRequest(String username, String password) 
	{
		this.setUsername(username);
		this.setPassword(password);


	}

	/**
	 * 
	 * @return
	 */
	public String getUsername() 
	{
		return this.username;
	}

	/**
	 * 
	 * @param username
	 */
	public void setUsername(String username) 
	{
		this.username = username;
	}

	/**
	 * 
	 * @return
	 */
	public String getPassword() 
	{
		return this.password;
	}

	/**
	 * 
	 * @param password
	 */
	public void setPassword(String password) 
	{
		this.password = password;
	}

	

	

	
	
	
	
}
