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
public class EstaXComerciante   implements Serializable{


	@Column(name = "ESTCOM_ID")
	Integer estcom;
	
	@Column(name = "COMEST_ID")
	Integer comest;

}
