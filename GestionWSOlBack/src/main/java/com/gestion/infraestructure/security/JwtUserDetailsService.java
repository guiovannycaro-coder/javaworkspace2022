package com.gestion.infraestructure.security;

import java.util.ArrayList;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * Aqui se le hace tratamiento al usuario. Se tiene por default el usuario
 * "javainuse" Me imagino que se cambiara por el directorio activo. Esto llena
 * los datos del usuario o lo que toque
 */
@Service
public class JwtUserDetailsService implements UserDetailsService {
	
	protected final Log log = LogFactory.getLog(this.getClass());

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		log.info("LoadUserByUsername : " + username);
		return new User(username, "$2a$10$slYQmyNdGzTn7ZLBXBChFOC9f6kFjAqPhccnP6DxlWXx2lPk1C3G6", new ArrayList<>());
	}
}
