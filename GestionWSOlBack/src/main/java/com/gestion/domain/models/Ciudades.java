package com.gestion.domain.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

@Entity
@Table(name = "CN_TCIUDAD")
@AllArgsConstructor
@NoArgsConstructor
@Data
@SuppressWarnings("all") // Nombres a utilizar en los objetos JSON a enviar al cliente
@ApiModel(value = "Ciudades", description = "Esta clase representa la informacion de la Ciudad")
public class Ciudades implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "CIU_ID")
	@ApiModelProperty(value = "ciuid", required = true, dataType = "Integer", example = "00000000", position = 1)
	Integer ciuid;
	
	@Column(name="CIU_NOMBRE")
	@ApiModelProperty(value = "ciunombre", required = true, dataType = "String", example = "00000000", position = 2)
	String ciunombre;
	 
	@Column(name="CIU_CODOFICIAL")
	@ApiModelProperty(value = "ciucodoficial", required = true, dataType = "String", example = "00000000", position = 3)
	String ciucodoficial;
	 
	@Column(name="CIU_LATITUD")
	@ApiModelProperty(value = "ciulatitud", required = true, dataType = "Integer", example = "00000000", position = 4)
	Integer ciulatitud;
	 
	@Column(name="CIU_LONGITUD")
	@ApiModelProperty(value = "ciulongitud", required = true, dataType = "Integer", example = "00000000", position = 5)
	Integer ciulongitud;
	 
	@Column(name="CIU_IDDEPARTAMENTO")
	@ApiModelProperty(value = "ciuiddepartamento", required = true, dataType = "Integer", example = "00000000", position = 6)
	Integer ciuiddepartamento;
	 
	@Column(name="CIU_CODPOSTAL")
	@ApiModelProperty(value = "ciucodpostal", required = true, dataType = "String", example = "00000000", position = 6)
	String ciucodpostal;
}
