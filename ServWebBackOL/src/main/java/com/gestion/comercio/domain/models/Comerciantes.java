package com.gestion.comercio.domain.models;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

@Entity
@Table(name = "CN_TCOMERCIANTE")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Comerciantes implements Serializable{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "COM_ID")
	Integer comid;
	
	@Column(name="COM_NOMBRE")
	String comnombre;
	
	@Column(name="COM_TELEFONO")
	String comtelefono;
	
	@Column(name="COM_CORREO")
	String comcorreo;

	@Column(name="COM_CIUDAD")
	Integer comciudad;
	
	@Column(name="COM_FECHA_REGISTRO")
	Date comfechareg;
	
	@Column(name="COM_ESTADO")
	String comestado;
	
	@Column(name="COM_FECHA_ACTULIZACION")
	Date comfechaact;
	
	@Column(name="COM_USUARIO")
	Integer comusuario;

}
