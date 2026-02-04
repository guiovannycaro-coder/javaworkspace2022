package com.webstore.facade.entity;






import java.sql.ResultSet;

import com.webstore.jpa.pojo.Usuarios;
import com.webstore.util.HashUtil;

import com.webstore.util.executeQueryBD;



public class UsuarioFacade {

	public static final Integer USUARIO_SYS = -1;
    public static final Integer USUARIO_ADMIN = 0;
    Integer USUARIO_SYSTEMA = -1;
    
  
    executeQueryBD query = new executeQueryBD();
	ResultSet resulSelect;
    
    
    public Integer getUSUARIO_SYSTEMA() {
        return USUARIO_SYSTEMA;
    }

    public void setUSUARIO_SYSTEMA(Integer USUARIO_SYSTEMA) {
        this.USUARIO_SYSTEMA = USUARIO_SYSTEMA;
    }
    
    
   
    
   /* public Usuarios buscarByLogin(Usuarios usuarios) {
    	  System.err.println("dato " + usuarios.getUsername() + " - " +usuarios.getContrasena());
    
    
    	  Usuarios us = null;
     
          Transaction transaction = null;
         
       
        try {
        	
        	session = HibernateUtil.getSessionFactory().openSession();
        	transaction = session.beginTransaction();
        	
        	 String hql = "SELECT u FROM Usuario u WHERE u.username = '" + usuarios.getUsername() +"'"
        	 		+ " and contrasena = '"+ HashUtil.md5(usuarios.getContrasena())+"'";
        	 Query query =  session.createQuery(hql);
            
             System.err.println("consulta " + hql);
             
          if(!query.list().isEmpty()) {
        	  us = (Usuarios) query.list().get(0);
          }
          transaction.commit();
         } catch (Exception e) {
             if (transaction != null) {
                 transaction.rollback(); // Rollback de la transacción en caso de error
             }
         
             e.printStackTrace();
         } finally {
             if (session != null) {
            	 session.close(); // Asegúrate de cerrar la sesión
             }
         }
        
         return us;
         
    	
    }
    
  */
    
    public Usuarios buscarByLogin(Usuarios usuarios) {
  	  System.err.println("dato " + usuarios.getUsername() + " - " +usuarios.getContrasena());
  
  	  Usuarios us = new Usuarios();
   
      try {

      	
      	 String hql = "SELECT * FROM usuario u WHERE u.username = '" + usuarios.getUsername() +"'"
      	 		+ " and u.contrasena = '"+ HashUtil.md5(usuarios.getContrasena())+"'";
      	resulSelect = query.executeSelectBd(hql);
          
           System.err.println("consulta " + hql);
    	   while (resulSelect.next()) {
				us.setIdusuario(Integer.parseInt(resulSelect.getString(1)));
				us.setIdpersona(Integer.parseInt(resulSelect.getString(2)));
				us.setUsername(resulSelect.getString(3));
				us.setContrasena(resulSelect.getString(4));
				
				us.setActivo( Boolean.parseBoolean(resulSelect.getString(6)));
			}
        
  
       } catch (Exception e) {
         
           e.printStackTrace();
       } 
      
       return us;
       
  	
  }
    
    
    public Usuarios findBylogId(Long idusuario) {
    	  System.err.println("dato " + idusuario );
    
    	  Usuarios us = new Usuarios();
     
        try {

        	
        	 String hql = "SELECT * FROM usuario u WHERE idusuario = '" + idusuario +"'";
        	 
        	resulSelect = query.executeSelectBd(hql);
            
             System.err.println("consulta " + hql);
      	   while (resulSelect.next()) {
  				us.setIdusuario(Integer.parseInt(resulSelect.getString(1)));
  				us.setUsername(resulSelect.getString(3));
  				us.setContrasena(resulSelect.getString(4));
  				us.setActivo( Boolean.parseBoolean(resulSelect.getString(6)));
  			}
          
    
         } catch (Exception e) {
           
             e.printStackTrace();
         } 
        
         return us;
         
    	
    }
    
    
    public Usuarios identificaUsuario(Integer idpersona) {
    	System.err.println("idpersona " + idpersona);
    	 Usuarios us = new Usuarios();
    	 try {
       String hql = " SELECT  * FROM Usuario U"
                + " WHERE U.idpersona=" + idpersona + "";
        System.err.println("consulta identifica usuario " + hql);
    	resulSelect = query.executeSelectBd(hql);
    
 	   while (resulSelect.next()) {
				us.setIdusuario(Integer.parseInt(resulSelect.getString(1)));
				us.setIdpersona(Integer.parseInt(resulSelect.getString(2)));
				us.setUsername(resulSelect.getString(3));
				us.setContrasena(resulSelect.getString(4));
				us.setActivo(Boolean.parseBoolean(resulSelect.getString(6)));
			}
    

    } catch (Exception e) {
      
        e.printStackTrace();
    } 
    	 
    return us;
    }
  
}
