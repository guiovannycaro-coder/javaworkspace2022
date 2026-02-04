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
@Table(name = "CN_TROLES")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Roles implements Serializable{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ROL_ID")
	Integer rolid;
	
	@Column(name = "ROL_NOMBRE")
	String rolnombre;
	
	@Column(name = "ROL_ESTADO")
	String rolestado;

}
