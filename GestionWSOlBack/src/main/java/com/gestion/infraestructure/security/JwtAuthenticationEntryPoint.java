package com.gestion.infraestructure.security;

import java.io.IOException;
import java.io.Serializable;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import com.gestion.infraestructure.config.properties.Propiedad;

/**
 * Es la encargada de retorna el 401 personalizado
 * 
 * @author GML0428
 *
 */
@Component
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint, Serializable {

	private static final long serialVersionUID = -7858869558953243875L;

	@Override
	public void commence(HttpServletRequest request, HttpServletResponse response,
			AuthenticationException authException) throws IOException {
		final Log log = LogFactory.getLog(this.getClass());
		response.addHeader("Access-Control-Allow-Origin", Propiedad.getInstance().getAllowedOrigins());
		response.addHeader("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
		response.addHeader("Access-Control-Allow-Headers", Propiedad.getInstance().getAllowedOrigins());
		if (!request.getMethod().equals("OPTIONS")) {
			log.error("commence unauthorized ---------------------------------------");
			response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Unauthorized");
		} else {
			log.info("commence authorized +++++++++++++++++++++++++++++++++++++++++");
		
		}
	}
}
