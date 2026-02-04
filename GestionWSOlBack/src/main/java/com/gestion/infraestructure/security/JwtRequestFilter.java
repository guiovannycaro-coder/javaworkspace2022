package com.gestion.infraestructure.security;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import com.gestion.infraestructure.config.LogAplicacion;


import com.gestion.domain.utils.ExceptionUtil;


import io.jsonwebtoken.ExpiredJwtException;

/**
 * Encargada de interceptar todas las llamadas tipo HTTP a los controladores y
 * validar que el usuario sea valido para spring security
 * 
 * @author GML0428
 *
 */
@Component
public class JwtRequestFilter extends OncePerRequestFilter {

	protected final Log log = LogFactory.getLog(this.getClass());

	@Autowired
	private JwtUserDetailsService jwtUserDetailsService;

	@Autowired
	private JwtTokenUtil jwtTokenUtil;

	@Autowired
	private LogAplicacion logAplicacionService;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
			throws ServletException, IOException {
		final String method = request.getMethod();
		final String requestPath = request.getRequestURL().toString();
		final String queryString = request.getQueryString();
		final String requestTokenHeader = request.getHeader("Authorization");
		log.info(String.format("%s %s %s", method, requestPath, queryString));
		if (method.equals("OPTIONS")) {
			chain.doFilter(request, response);
			return;
		}
		String userName = null;
		String jwtToken = null;
		
		List<String> recursos = new ArrayList<>();
		boolean tokenValido = false;
		if (requestTokenHeader != null && requestTokenHeader.startsWith("Bearer ")) {
			jwtToken = requestTokenHeader.substring(7);
			try {
				
				userName = jwtTokenUtil.getUsernameFromToken(jwtToken);
				
				tokenValido = true;
			} catch (IllegalArgumentException | ExpiredJwtException e) {
				log.error(ExceptionUtil.format(e));
			}
		}
		logAplicacionService.guardarLogRequest( userName, requestPath);
		/* si el token es valido continua */
		if (tokenValido) {
			/* usuario del sistema con ldap */
			 if (userName != null) {
			
				/* valida que el path este asociado a los recursos del usuario */

				if (SecurityContextHolder.getContext().getAuthentication() == null) {
					UserDetails userDetails = this.jwtUserDetailsService.loadUserByUsername(userName);
					// Si el token es válido, seteamos spring security manualmente
					if (jwtTokenUtil.validateToken(jwtToken, userDetails)) {
						UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(
								userDetails, null, userDetails.getAuthorities());
						usernamePasswordAuthenticationToken
								.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
						// Antes de setear la autenticacion al contexto, nosotros verificamos
						// Que el alcual usuario este logueado. Si esto es correcto
						// La configuracion de spring security es posible y correcta
						SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
					}
				} else {
					autenticarSecurityContext(userName, jwtToken, request);
				}
			}
			
			
		}
		chain.doFilter(request, response);
	}

	/**
	 * retorna un response de acceso no autorizado (401)
	 * 
	 * @param response
	 * @throws IOException
	 */
	private void noAutorizarAccesoApp(HttpServletResponse response) throws IOException {
		response.setStatus(HttpServletResponse.SC_FORBIDDEN);
		response.sendError(HttpServletResponse.SC_FORBIDDEN, "Token no valido");
	}

	/**
	 * habilita el contexto de seguridad de spring
	 * 
	 * @param nombreApiKey
	 * @param request
	 */
	private void autenticarSecurityContext(String user, String jwtToken, HttpServletRequest request) {
		if (SecurityContextHolder.getContext().getAuthentication() == null) {
			UserDetails userDetails = this.jwtUserDetailsService.loadUserByUsername(user);
			// Si el token es valid, entonces seteamos spring security manualmente
			// authentication
			if (jwtTokenUtil.validateToken(jwtToken, userDetails)) {
				UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(
						userDetails, null, userDetails.getAuthorities());
				usernamePasswordAuthenticationToken
						.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
				// Antes de setear la autenticacion al contexto, nosotros verificamos
				// Que el alcual usuario este logueado. Si esto es correcto
				// La configuracion de spring security es posible y correcta
				SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
			}
		}
	}
}
