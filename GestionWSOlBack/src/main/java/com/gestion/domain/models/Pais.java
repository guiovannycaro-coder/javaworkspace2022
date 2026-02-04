package com.gestion.domain.models;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "CN_TESTAXCOMERCIANTE")
@AllArgsConstructor
@NoArgsConstructor
@Data
@SuppressWarnings("all") // Nombres a utilizar en los objetos JSON a enviar al cliente
@ApiModel(value = "Pais", description = "Esta clase representa la informacion del Pais")
public class Pais    implements Serializable{

	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "PAIS_ID")
	@ApiModelProperty(value = "paisid", required = true, dataType = "Integer", example = "00000000", position = 1)
	Integer paisid;
	
	@Column(name = "PAIS_NOMBRE")
	@ApiModelProperty(value = "paisnombre", required = true, dataType = "String", example = "00000000", position = 2)
	String paisnombre;
	
	@Column(name = "PAIS_COD_OFICIAL_ISO")
	@ApiModelProperty(value = "paiscodofi", required = true, dataType = "String", example = "00000000", position = 3)
	String paiscodofi;
	
	@Column(name = "PAIS_ISO2")
	@ApiModelProperty(value = "paisiso2", required = true, dataType = "String", example = "00000000", position = 4)
	String paisiso2;
	
	@Column(name = "PAIS_ISO3")
	@ApiModelProperty(value = "paisiso3", required = true, dataType = "String", example = "00000000", position = 5)
	String paisiso3;
	
	@Column(name = "PAIS_LATITUD")
	@ApiModelProperty(value = "paislatitud", required = true, dataType = "Integer", example = "00000000", position = 6)
	Integer paislatitud;
	
	@Column(name = "PAIS_LONGITUD")
	@ApiModelProperty(value = "paislongitud", required = true, dataType = "Integer", example = "00000000", position = 7)
	Integer paislongitud;
	
	@Column(name = "PAIS_CODPOSTAL")
	@ApiModelProperty(value = "paiscodpost", required = true, dataType = "String", example = "00000000", position = 8)
	String paiscodpost;

}
