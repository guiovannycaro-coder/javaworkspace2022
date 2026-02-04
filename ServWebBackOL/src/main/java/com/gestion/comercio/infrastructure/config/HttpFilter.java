package com.gestion.comercio.infrastructure.config;

import com.gestion.comercio.infrastructure.security.conf.AuthenticationService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.stereotype.Component;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Component
public class HttpFilter implements Filter {

    private static final Logger LOGGER = LoggerFactory.getLogger(HttpFilter.class);

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // No es necesario llamar a super.init(filterConfig)
        LOGGER.info("Filtro inicializado");
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) 
            throws IOException, ServletException {
        HttpServletResponse response = (HttpServletResponse) servletResponse;
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        String token = request.getHeader("Authorization");

        LOGGER.info("################## FILTRO ACTIVO #######################");
        LOGGER.info("Token Old: " + token);
        response.setHeader("X-Content-Type-Options", "nosniff");
        response.setHeader("X-XSS-Protection", "1");

        filterChain.doFilter(request, response);
    }

    @Override
    public void destroy() {
        // No es necesario llamar a super.destroy()
        LOGGER.info("Filtro destruido");
    }
}