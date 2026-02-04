package com.gestion.comercio.domain.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.io.Serializable;


@Entity
@Table(name = "CN_TDEPARTAMENTOESTADO")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class DepartamentoEstado  implements Serializable{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "DEPEST_ID")
	Integer depestid;
	
	@Column(name="DEPEST_PAIS")
	Integer depestpais;
	
	@Column(name="DEPEST_CODOFICIAL")
	String depestcodofi;
	
	@Column(name="DEPEST_NOMBRE")
	String depestnombre;
	
	@Column(name="DEPEST_LATITUD")
	Integer depestlatitud;
	
	@Column(name="DEPEST_LONGITUD")
	Integer depestlongitud;
	

}
