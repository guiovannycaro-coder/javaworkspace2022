package com.gestion.domain.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;


@Entity
@Table(name = "CN_TDEPARTAMENTOESTADO")
@AllArgsConstructor
@NoArgsConstructor
@Data
@SuppressWarnings("all") // Nombres a utilizar en los objetos JSON a enviar al cliente
@ApiModel(value = "DepartamentoEstado", description = "Esta clase representa la informacion del Pais")
public class DepartamentoEstado  implements Serializable{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "DEPEST_ID")
	@ApiModelProperty(value = "depestid", required = true, dataType = "Integer", example = "00000000", position = 1)
	Integer depestid;
	
	@Column(name="DEPEST_PAIS")
	@ApiModelProperty(value = "depestpais", required = true, dataType = "Integer", example = "00000000", position = 2)
	Integer depestpais;
	
	@Column(name="DEPEST_CODOFICIAL")
	@ApiModelProperty(value = "depestcodofi", required = true, dataType = "String", example = "00000000", position = 3)
	String depestcodofi;
	
	@Column(name="DEPEST_NOMBRE")
	@ApiModelProperty(value = "depestnombre", required = true, dataType = "String", example = "00000000", position = 4)
	String depestnombre;
	
	@Column(name="DEPEST_LATITUD")
	@ApiModelProperty(value = "depestlatitud", required = true, dataType = "Integer", example = "00000000", position = 5)
	Integer depestlatitud;
	
	@Column(name="DEPEST_LONGITUD")
	@ApiModelProperty(value = "depestlongitud", required = true, dataType = "Integer", example = "00000000", position = 6)
	Integer depestlongitud;
	

}
