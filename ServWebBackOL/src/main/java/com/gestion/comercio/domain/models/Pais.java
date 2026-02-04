package com.gestion.comercio.domain.models;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "CN_TESTAXCOMERCIANTE")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Pais    implements Serializable{

	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "PAIS_ID")
	Integer paisid;
	
	@Column(name = "PAIS_NOMBRE")
	String paisnombre;
	
	@Column(name = "PAIS_COD_OFICIAL_ISO")
	String paiscodofi;
	
	@Column(name = "PAIS_ISO2")
	String paisiso2;
	
	@Column(name = "PAIS_ISO3")
	String paisiso3;
	
	@Column(name = "PAIS_LATITUD")
	Integer paislatitud;
	
	@Column(name = "PAIS_LONGITUD")
	Integer paislongitud;
	
	@Column(name = "PAIS_CODPOSTAL")
	String paiscodpost;

}
