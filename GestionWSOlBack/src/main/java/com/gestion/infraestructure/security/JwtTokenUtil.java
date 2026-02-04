package com.gestion.infraestructure.security;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import com.gestion.infraestructure.config.properties.Propiedad;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

/**
 * Utilidad que
 * 
 * @author GML0428
 *
 */
@Component
public class JwtTokenUtil implements Serializable {

	protected final Propiedad propiedades = Propiedad.getInstance();

	private static final long serialVersionUID = -2550185165626007488L;

	public static final long JWT_TOKEN_VALIDITY = Long.parseLong(Propiedad.getInstance().getTiempoToken());

	private static final String KEY = "authorities";

	/**
	 * Retorna el usuario desde el jwt token
	 * 
	 * @param token
	 * @return
	 */
	public String getUsernameFromToken(String token) {
		return getClaimFromToken(token, Claims::getSubject);
	}



	/**
	 * Retorna los recuros que el usuario tiene asociados
	 * 
	 * @param token
	 * @return
	 */


	/**
	 * Retorna la fecha de expedicion del jwt token
	 * 
	 * @param token
	 * @return
	 */
	public Date getExpirationDateFromToken(String token) {
		return getClaimFromToken(token, Claims::getExpiration);
	}

	/**
	 * Reflexion a todas las caracteristicas del token
	 * 
	 * @param <T>
	 * @param token
	 * @param claimsResolver
	 * @return
	 */
	public <T> T getClaimFromToken(String token, Function<Claims, T> claimsResolver) {
		final Claims claims = getAllClaimsFromToken(token);
		return claimsResolver.apply(claims);
	}

	/**
	 * obtiene una propiedad en particular del token
	 * 
	 * @param <T>
	 * @param token
	 * @param claim
	 * @return
	 */
	@SuppressWarnings("all") // Nombres a utilizar en los objetos JSON a enviar al cliente
	public <T> T getClaimFromToken(String token, String claim) {
		final Claims claims = getAllClaimsFromToken(token);
		return (T) claims.get(claim);
	}

	/**
	 * Nos retorna cualquier tipo de informacion del token que necesitaria de la
	 * llave secreta
	 * 
	 * @param token
	 * @return
	 */
	private Claims getAllClaimsFromToken(String token) {
		return Jwts.parser().setSigningKey(propiedades.getJwtSecret()).parseClaimsJws(token).getBody();
	}

	/**
	 * Nos dice si el toquen expiro
	 * 
	 * @param token
	 * @return
	 */
	private Boolean isTokenExpired(String token) {
		final Date expiration = getExpirationDateFromToken(token);
		return expiration.before(new Date());
	}

	/**
	 * Genera un token de un usuario
	 * 
	 * @param userDetails
	 * @return
	 */
	public String generateToken(UserDetails userDetails) {
		Map<String, Object> claims = new HashMap<>();
		claims.put(KEY, userDetails.getAuthorities());
		return doGenerateToken(claims, userDetails.getUsername());
	}

	/*
	 * genera el jwt token con los datos del usuario y los recusos asociados
	 */
	public String generateToken(UserDetails userDetails, List<String> recursos) {
		Map<String, Object> claims = new HashMap<>();
		claims.put(KEY, recursos);
		return doGenerateToken(claims, userDetails.getUsername());
	}

	/**
	 * definimos las afirmaciones o caracteristicas del token, como usuario
	 * fechaexpiracion, asunto, id... etc Luego construimos el JWT usando el
	 * algoritmo HS512 y una llave secreta o privada De acuerdo con la "JWS Compact
	 * Serialization
	 * (https://tools.ietf.org/html/draft-ietf-jose-json-web-signature-41#section-3.1)"
	 * Generamos una compactación del JWT en una cadena segura para retornar por
	 * HTTP mediante una URL
	 * 
	 * @param claims
	 * @param subject
	 * @return
	 */
	private String doGenerateToken(Map<String, Object> claims, String subject) {
		return Jwts.builder().setClaims(claims).setSubject(subject).setIssuedAt(new Date(System.currentTimeMillis()))
				.setExpiration(new Date(System.currentTimeMillis() + JWT_TOKEN_VALIDITY))
				.signWith(SignatureAlgorithm.HS512, propiedades.getJwtSecret()).compact();
	}

	/**
	 * 
	 * @param token
	 * @param userDetails
	 * @return
	 */
	// validate token
	public boolean validateToken(String token, UserDetails userDetails) {
		String username = getUsernameFromToken(token);
		
		return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
	}
}
