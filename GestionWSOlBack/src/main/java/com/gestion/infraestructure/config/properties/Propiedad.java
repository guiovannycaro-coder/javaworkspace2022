package com.gestion.infraestructure.config.properties;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Component;


@Component
public class Propiedad {

	

	private Properties properties = new Properties();
	private String algoritm = "PBKDF2WithHmacSHA1";
	private String cipherMode = "AES/CBC/PKCS5Padding";
	private String allowedOrigins = "*";
	
	Properties propBDDriver = new Properties();
	Properties propBDJdbc = new Properties();
	Properties propBDUsuario = new Properties();
	Properties propBDClave = new Properties();
	


	private Propiedad() {
		try {
			InputStream in = this.getClass().getResourceAsStream("/com/gestion/infraestructure/config/properties/param.properties");
			properties.load(in);
			in.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private static Propiedad instance = null;

	public static Propiedad getInstance() {
		if (instance == null) {
			instance = new Propiedad();
		}
		return instance;
	}

	public String getVersion() {
		return properties.getProperty("VERSION");
	}

	public String getBDDriver() {
		return properties.getProperty("BD.DRIVER");
	}
	
	public String getBDJdbc() {
		return properties.getProperty("BD.JDBC");
	}

	public String getBDUsuario() {
		return properties.getProperty("BD.USUARIO");
	}

	public String getBDClave() {
		return properties.getProperty("BD.CLAVE");
	}

	public String getJwtSecret() {
		return properties.getProperty("JWT_SECRET");
	}

	public String getTiempoToken() {
		return properties.getProperty("JWT_TOKEN");
	}
	
	public String getTiempoExpiracion() {
		return properties.getProperty("JWT_EXPIRATION");
	}

	public String getAllowedOrigins() {
		return allowedOrigins;
	}

	public String getCipherMode() {
		return cipherMode;
	}

	public String getAlgorithm() {
		return algoritm;
	}
	
 public static void main(String[] args) {
	 System.out.println("PARAM="
				+ Propiedad.getInstance().getVersion() + " " + Propiedad.getInstance().getBDDriver() 
				+ " " + Propiedad.getInstance().getBDJdbc() + " " + Propiedad.getInstance().getBDUsuario() 
				 + " " + Propiedad.getInstance().getBDClave());
}
}
