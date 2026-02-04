package com.webstore.facade.entity;

import java.math.BigInteger;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.webstore.jpa.pojo.Persona;
import com.webstore.jpa.pojo.Usuarios;
import com.webstore.util.HashUtil;
import com.webstore.util.executeQueryBD;

public class PersonaFacade {
	executeQueryBD query = new executeQueryBD();
	ResultSet resulSelect;

	public Persona buscarDatosUsuario(Integer idpersona) {
		Persona per = new Persona();

		try {

			String hql = "SELECT * FROM persona p WHERE p.idpersona = '" + idpersona + "'";

			resulSelect = query.executeSelectBd(hql);

			System.err.println("consulta " + hql);
			while (resulSelect.next()) {
				per.setIdpersona(Integer.parseInt(resulSelect.getString(1)));
				per.setNombres(resulSelect.getString(2));
				per.setApellidos(resulSelect.getString(3));
				per.setTipodocumento(resulSelect.getString(4));
				per.setNumdocumento(new BigInteger(resulSelect.getString(5)));
				per.setNumTelefono(Long.parseLong(resulSelect.getString(6)));
				per.setEmail(resulSelect.getString(7));
				per.setDireccion(resulSelect.getString(8));
				
				per.setIdciudad(Integer.parseInt(resulSelect.getString(14)));
				per.setImagen(resulSelect.getString(15));

			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		return per;

	}

	public Persona findByNumDocumento(BigInteger numdocumento) {
		Persona per = new Persona();
		try {
			String hql = " SELECT * FROM Persona p WHERE p.numdocumento='" + numdocumento + "'";

			resulSelect = query.executeSelectBd(hql);

			while (resulSelect.next()) {
				per.setIdpersona(Integer.parseInt(resulSelect.getString(1)));
				per.setNombres(resulSelect.getString(2));
				per.setApellidos(resulSelect.getString(3));
				per.setTipodocumento(resulSelect.getString(4));
				per.setNumdocumento(new BigInteger(resulSelect.getString(5)));
				per.setNumTelefono(Long.parseLong(resulSelect.getString(6)));
				per.setEmail(resulSelect.getString(7));
				per.setDireccion(resulSelect.getString(8));
				per.setNumTelefono2(Long.parseLong(resulSelect.getString(13)));
				per.setIdciudad(Integer.parseInt(resulSelect.getString(14)));
				per.setImagen(resulSelect.getString(15));

			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return per;
	}

	public Persona findByIdPersona(Integer idpersona) {

		Persona per = new Persona();
		try {
			String hql = " SELECT p FROM Persona p WHERE p.idpersona='" + idpersona + "'";

			resulSelect = query.executeSelectBd(hql);

			while (resulSelect.next()) {
				per.setIdpersona(Integer.parseInt(resulSelect.getString(1)));
				per.setNombres(resulSelect.getString(2));
				per.setApellidos(resulSelect.getString(3));
				per.setTipodocumento(resulSelect.getString(4));
				per.setNumdocumento(new BigInteger(resulSelect.getString(5)));
				per.setNumTelefono(Long.parseLong(resulSelect.getString(6)));
				per.setEmail(resulSelect.getString(7));
				per.setDireccion(resulSelect.getString(8));
				per.setNumTelefono2(Long.parseLong(resulSelect.getString(13)));
				per.setIdciudad(Integer.parseInt(resulSelect.getString(14)));
				per.setImagen(resulSelect.getString(15));

			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return per;
	}

	public void create(Persona obj, StringBuilder err) {
		Persona p = findByNumDocumento(obj.getNumdocumento());
		if (p != null) {
			err.append("El número de documento ").append(obj.getNumdocumento()).append(" ya está registrado !");
			return;
		}
		String hql = "INSERT INTO public.persona( nombres, apellidos, tipodocumento, numdocumento, num_telefono,"
				+ " email, direccion, idusuario_updated, updated_at, idusuario_created, "
				+ "created_at, num_telefono2, idciudad, imagen)" + "	VALUES ('" + obj.getNombres() + "' , '"
				+ obj.getApellidos() + "', '" + obj.getTipodocumento() + "'," + ",'" + obj.getNumdocumento() + "', '"
				+ obj.getNumTelefono() + "', '" + obj.getEmail() + "'," + " , '" + obj.getDireccion() + "','"
				+ obj.getIdpersona() + ", NOW, " + "'" + obj.getIdpersona() + ",NOW,'" + obj.getNumTelefono2() + "' ,"
				+ "'" + obj.getIdciudad() + ",'" + obj.getImagen() + ")";

		try {
			query.executeUpdateBd(hql);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void edit(Persona obj, StringBuilder err) {
		Persona p = findByNumDocumento(obj.getNumdocumento());

		String hql = "UPDATE public.persona" + "	SET " + " nombres='" + obj.getNombres() + "'," + " apellidos='"
				+ obj.getApellidos() + "'," + " tipodocumento='" + obj.getTipodocumento() + "'," + " numdocumento='"
				+ obj.getNumdocumento() + "'," + " num_telefono='" + obj.getNumTelefono() + "'," + " email='"
				+ obj.getEmail() + "'," + " direccion='" + obj.getDireccion() + "'," + " idusuario_updated='"
				+ obj.getIdpersona() + "'," + " updated_at=NOW," + " idusuario_created='" + obj.getIdpersona() + "',"
				+ " created_at=NOW," + " num_telefono2='" + obj.getNumTelefono2() + "'," + " idciudad='"
				+ obj.getIdciudad() + "', " + "imagen='" + obj.getImagen() + "'" + "	WHERE idpersona= "
				+ obj.getIdpersona() + "";

		try {
			query.executeUpdateBd(hql);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void delete(String id) {

		try {
			String hql = " DELETE  FROM Persona p WHERE p.idpersona='" + id + "'";

			resulSelect = query.executeSelectBd(hql);

		} catch (Exception e) {

			e.printStackTrace();
		}

	}

	public Persona RecuperaDatosPersona(Persona p) {
		Persona per = new Persona();
		String hql = " SELECT b FROM Persona b " + " where b.idpersona = " + p.getIdpersona() + "";
		try {
			resulSelect = query.executeSelectBd(hql);

			while (resulSelect.next()) {
				per.setIdpersona(Integer.parseInt(resulSelect.getString(1)));
				per.setNombres(resulSelect.getString(2));
				per.setApellidos(resulSelect.getString(3));
				per.setTipodocumento(resulSelect.getString(4));
				per.setNumdocumento(new BigInteger(resulSelect.getString(5)));
				per.setNumTelefono(Long.parseLong(resulSelect.getString(6)));
				per.setEmail(resulSelect.getString(7));
				per.setDireccion(resulSelect.getString(8));
				per.setNumTelefono2(Long.parseLong(resulSelect.getString(13)));
				per.setIdciudad(Integer.parseInt(resulSelect.getString(14)));
				per.setImagen(resulSelect.getString(15));

			}

		} catch (Exception e) {

			e.printStackTrace();
		}
		return per;

	}

	public long countBuscar(String valbusq) {

		long resultado = 0;
		String hql = " SELECT COUNT(persona.idpersona)" + " FROM persona"
				+ "	WHERE to_tsvector(persona.nombres||' '||persona.apellidos||' '||persona.numdocumento\n"
				+ " )@@to_tsquery('" + valbusq.replaceAll(" ", "&") + "')";

		try {
			resultado = query.executeCountQuery(hql, valbusq);

		} catch (Exception e) {

			e.printStackTrace();
		}
		return resultado;

	}

	public List<Persona> buscarFullText(String valBusq, int first, int maxRegLista) {

		String hql = "SELECT " + " persona.idpersona," + " persona.nombres," + " persona.apellidos,"
				+ " persona.tipodocumento," + " persona.numdocumento," + " persona.num_telefono," + " persona.email"
				+ " FROM persona  " + "	WHERE to_tsvector(nombres||' '||apellidos||' '||numdocumento)@@to_tsquery('"
				+ valBusq.replaceAll(" ", "&") + "') \n" + "ORDER BY persona.idpersona DESC";

		List<Persona> lstR = new ArrayList<>();
		try {
			resulSelect = query.executeSelectBd(hql);

			Persona per = new Persona();
			while (resulSelect.next()) {
				per.setIdpersona(Integer.parseInt(resulSelect.getString(1)));
				per.setNombres(resulSelect.getString(2));
				per.setApellidos(resulSelect.getString(3));
				per.setTipodocumento(resulSelect.getString(4));
				per.setNumdocumento(new BigInteger(resulSelect.getString(5)));
				per.setNumTelefono(Long.parseLong(resulSelect.getString(6)));
				per.setEmail(resulSelect.getString(7));
				per.setDireccion(resulSelect.getString(8));
				per.setNumTelefono2(Long.parseLong(resulSelect.getString(13)));
				per.setIdciudad(Integer.parseInt(resulSelect.getString(14)));
				per.setImagen(resulSelect.getString(15));
				lstR.add(per);
			}

		} catch (Exception e) {

			e.printStackTrace();
		}

		return lstR;
	}
}
