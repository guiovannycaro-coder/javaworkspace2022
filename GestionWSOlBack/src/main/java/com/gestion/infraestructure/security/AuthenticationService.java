package com.gestion.infraestructure.security;

import org.springframework.stereotype.Service;

import com.gestion.application.Interfases.ServicioSeguridad;
import com.gestion.application.implents.RolesInterfasesImpl;
import com.gestion.application.implents.security.ServicioSeguridadImpl;
import com.gestion.domain.models.Roles;
import com.gestion.domain.models.Usuarios;
import com.gestion.infraestructure.config.properties.Propiedad;


import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.concurrent.atomic.AtomicReference;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpHeaders;

import org.springframework.security.core.userdetails.UserDetails;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.springframework.security.authentication.InternalAuthenticationServiceException;
import java.sql.SQLException;
import java.util.*;



@Service
public class AuthenticationService implements ServicioSeguridad{
	 protected final Log log = LogFactory.getLog(this.getClass());
	 protected final Propiedad propiedades = Propiedad.getInstance();
	 protected final ServicioSeguridadImpl servicio = new ServicioSeguridadImpl();
	 @Autowired
	    private JwtTokenUtil jwtTokenUtil;

	    @Autowired
	    private JwtUserDetailsService userDetailsService;
	    
	    RolesInterfasesImpl roles = new RolesInterfasesImpl();
	    
	    AtomicReference<List<String>> reference = new AtomicReference<>();
	    
	    @Override
	    public ResponseEntity<?> authenticate(Usuarios datos) {
	        try {
	        	
	        	
	        	datos.getUsuCorreo();
	        	datos.getUsuContrasena();
	        
	        	
	              Usuarios d =	servicio.autenticacion(datos);
	         
	              if (d == null || d.getUsuNombre() == null) {
	                  throw new InternalAuthenticationServiceException("Usuario no encontrado o credenciales inválidas.");
	              }
	           
	            	log.info("Version Del Sistema " + Propiedad.getInstance().getVersion());
	                log.info("Login |" + datos.getUsuNombre() + "|" + datos.getUsuContrasena() + "|"  );
	                
	                System.out.println("Version Del Sistema " + Propiedad.getInstance().getVersion());
	                
	                System.out.println("Login |" + d.getUsuNombre() + "|" + datos.getUsuContrasena() + "|"  );
	             
	                List<Roles> rol = getRoles(d.getUsuNombre());
	                
	               
	               
	                HttpHeaders responseHeaders = new HttpHeaders();
	                String token = generateToken(d.getUsuNombre(), rol, Collections.emptyList());
	                responseHeaders.set("Set-Authorization-JWT", token);
	            
	                return ResponseEntity.ok().headers(responseHeaders).body(rol);
	       
	            
	        } catch (Exception e) {
	            log.error(e.getMessage());
	            throw new InternalAuthenticationServiceException("Acceso denegado");
	        }
	    }
	   
	    @Override
	    public List<Roles> getRoles(String username) {
	        try {
	            return roles.obtenerRolUsuario(username);
	        } catch (SQLException throwables) {
	            return Collections.emptyList();
	        }
	    }
	
	    @Override
	    public String extendToken(String oldToken){
	        try {
	            oldToken = oldToken.replace("Bearer ", "");

	      

	            String[] chunks = oldToken.split("\\.");
	            Base64.Decoder decoder = Base64.getDecoder();
	            JsonObject jsonPayload = new JsonParser().parse(new String(decoder.decode(chunks[1]))).getAsJsonObject();
	            String username = jsonPayload.get("sub").getAsString();
	            JsonArray autoritiesStr = jsonPayload.get("authorities").getAsJsonArray();

	            String[] autorities = (new Gson()).fromJson(autoritiesStr,String[].class);
	            String newToken = generateToken(username, null, Arrays.asList(autorities));

	            List<String> list = this.reference.get();

	            if (list==null || list.isEmpty()){
	                list= new ArrayList<>();
	            }
	            long expFecha = jwtTokenUtil.getExpirationDateFromToken(oldToken).getTime();
	            long actFechas = (new Date()).getTime();
	            long porcFecha = expFecha - actFechas;
	            long tiempoToken = Long.parseLong(propiedades.getTiempoToken());

	            log.info(String.format("Token Expiracion %s - %s", porcFecha, tiempoToken));

	            if (porcFecha<=(tiempoToken*0.5)){
	                list.add(oldToken);
	            }
	            this.reference.set(list);

	            log.info(String.format("Token actualizado para -> %s", username));
	            return newToken;
	        }catch (Exception ex){
	            log.error(ex.getMessage());
	            return "";
	        }
	    }
	    @Override
	    public String generateToken(String username, List<Roles> rol,List<String> datosRecursos){
	        final UserDetails userDetails = userDetailsService.loadUserByUsername(username);
	        if (rol!=null && !rol.isEmpty()){
	        
	            return jwtTokenUtil.generateToken(userDetails, datosRecursos);
	        }
	        return jwtTokenUtil.generateToken(userDetails,datosRecursos);
	    }
	    
	    @Override
	    public boolean logOut(String token){
	        try{
	            List<String> lista = reference.get();
	            if (lista==null || lista.isEmpty()){
	                lista= new ArrayList<>();
	            }
	            lista.add(token.replace("Bearer ", ""));
	            reference.set(lista);

	            return true;
	        }catch (Exception e){
	            log.error(e.getMessage());
	            return false;
	        }
	    }

		@Override
		public Usuarios autenticacion(Usuarios datos) throws Exception {
			// TODO Auto-generated method stub
			return null;
		}

	 
}
