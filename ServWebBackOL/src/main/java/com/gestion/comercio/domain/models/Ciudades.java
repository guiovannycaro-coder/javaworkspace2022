package com.gestion.comercio.domain.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "CN_TCIUDAD")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Ciudades implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "CIU_ID")
	Integer ciuid;
	
	@Column(name="CIU_NOMBRE")
	String ciunombre;
	 
	@Column(name="CIU_CODOFICIAL")
	String ciucodoficial;
	 
	@Column(name="CIU_LATITUD")
	Integer ciulatitud;
	 
	@Column(name="CIU_LONGITUD")
	Integer ciulongitud;
	 
	@Column(name="CIU_IDDEPARTAMENTO")
	Integer ciuiddepartamento;
	 
	@Column(name="CIU_CODPOSTAL")
	String ciucodpostal;
}
