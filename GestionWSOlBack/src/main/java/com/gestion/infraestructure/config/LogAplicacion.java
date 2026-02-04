package com.gestion.infraestructure.config;


import java.io.IOException;
import java.net.InetAddress;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import com.gestion.domain.utils.ConnectionFactory;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Service;

@Service
public class LogAplicacion {

	protected final Log log = LogFactory.getLog(this.getClass());

	private static final String OPCION_FILTRO = "listar,establecimiento,comerciantes,"
			+ "comerciante,datos,detalle,recibir,actualizar,ciudades,carga"
			+ "datos,informacion,detalles,Consulta,Consultar";


	public void guardarLogRequest(String usuario, String requestPath) throws IOException {
		// caso especial cuando se hace login
		String usuarioLog = usuario != null ? usuario : "login";
		log.info("usuario del log " + usuarioLog);
		InetAddress ip = InetAddress.getLocalHost();
		String iplocal = "" + ip;
		String uri = "" + ip;
		String metodo = uri.substring(uri.lastIndexOf("/") + 1);
		log.info("metodo suystema " + metodo);
		log.info("opcion filtro " + OPCION_FILTRO);
		Boolean esConsulta = metodo.startsWith(OPCION_FILTRO);
		log.info("es consulta " + esConsulta);
		log.info("uri suystema " + uri);
		log.info("usuario Log  " + usuarioLog);
		// realizamos la inserción en la base de datos del log
		try {
			almacenarLog(usuarioLog, iplocal, requestPath, esConsulta);
		} catch (SQLException e) {
			log.error(e.getMessage());
		}
	}

	public void almacenarLog(String usuario, String uri, String ip, Boolean esConsulta) throws SQLException {
		log.info("entra al log ");
		log.info(" usuario " + usuario + " uri " + uri + " ip " + ip + " es consulta " + esConsulta);
		CallableStatement procedimientoAlmacenado = null;
		String sql = "";
		try (Connection conn = ConnectionFactory.connectToBD()) {
			sql = "{ call OL_PLog(?,?,?) }";
			procedimientoAlmacenado = conn.prepareCall(sql);
			log.info("procedimiento " + procedimientoAlmacenado);
			procedimientoAlmacenado.setString(1, usuario);
			procedimientoAlmacenado.setString(2, uri);
			procedimientoAlmacenado.setString(3, ip);
			log.info("antes del execute");
			procedimientoAlmacenado.execute();
			log.info("despues execute ");
		} finally {
			if (procedimientoAlmacenado != null) {
				procedimientoAlmacenado.close();
			}
		}
	}


}
