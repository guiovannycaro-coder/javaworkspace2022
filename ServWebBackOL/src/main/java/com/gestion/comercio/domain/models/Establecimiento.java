package com.gestion.comercio.domain.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;


@Entity
@Table(name = "CN_TESTABLECIMIENTO")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Establecimiento   implements Serializable{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "EST_ID")
	Integer esttid;
	
	@Column(name="EST_NOMBRE")
	String  estnombre;
	
	@Column(name="EST_TELEFONO")
	String  esttelefono;
	
	@Column(name="EST_CORREO")
	String  estcorreo;
	
	@Column(name = "EST_CIUDAD")
	Integer estciudad;
	
	@Column(name = "EST_FECHA_REGISTRO")
	Date estfechreg;
	
	@Column(name = "EST_INGRESOS")
	Integer estingreso;
	
	@Column(name="EST_ESTADO")
	String  estestado;
	
	@Column(name = "EST_FECHA_ACTULIZACION")
	Date estfechact;
	
	@Column(name = "EST_USUARIO")
	Integer estusuario;
	
}
