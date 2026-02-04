package com.gestion_ventas.model;

import java.util.Date;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;


@SuppressWarnings("all") // Nombres a utilizar en los objetos JSON a enviar al cliente
@ApiModel(value = "Factura", description = "Esta clase representa la informacion Factura")
public class Factura {
	
	@ApiModelProperty(value = "FAC_ID", required = true, dataType = "Integer", example = "00000000", position = 1)
	Integer FAC_ID;
	@ApiModelProperty(value = "FAC_CLIE_ID", required = true, dataType = "Integer", example = "00000000", position = 2)
	Integer FAC_CLIE_ID;
	@ApiModelProperty(value = "FAC_TELEFONO", required = true, dataType = "Integer", example = "00000000", position = 3)
	String FAC_TELEFONO;
	@ApiModelProperty(value = "FAC_DIRECCION", required = true, dataType = "Integer", example = "00000000", position = 4)
	String FAC_DIRECCION;
	@ApiModelProperty(value = "FAC_CIU_ID", required = true, dataType = "Integer", example = "00000000", position = 5)
	Integer FAC_CIU_ID;
	@ApiModelProperty(value = "FAC_CORREO", required = true, dataType = "Integer", example = "00000000", position = 6)
	String FAC_CORREO;
	@ApiModelProperty(value = "FAC_SUBTOTAL", required = true, dataType = "Integer", example = "00000000", position = 7)
     double FAC_SUBTOTAL;
	@ApiModelProperty(value = "FAC_IVA", required = true, dataType = "Integer", example = "00000000", position = 8)
	 double FAC_IVA;
	@ApiModelProperty(value = "FAC_IVA", required = true, dataType = "Integer", example = "00000000", position = 9)
	 double FAC_TOTAL;
	 
	
	
	
	public Factura() {

	}




	public Factura(Integer fAC_ID, Integer fAC_CLIE_ID, String fAC_TELEFONO, String fAC_DIRECCION, Integer fAC_CIU_ID,
			String fAC_CORREO, double fAC_SUBTOTAL, double fAC_IVA, double fAC_TOTAL) {
		FAC_ID = fAC_ID;
		FAC_CLIE_ID = fAC_CLIE_ID;
		FAC_TELEFONO = fAC_TELEFONO;
		FAC_DIRECCION = fAC_DIRECCION;
		FAC_CIU_ID = fAC_CIU_ID;
		FAC_CORREO = fAC_CORREO;
		FAC_SUBTOTAL = fAC_SUBTOTAL;
		FAC_IVA = fAC_IVA;
		FAC_TOTAL = fAC_TOTAL;
	}




	public Integer getFAC_ID() {
		return FAC_ID;
	}




	public void setFAC_ID(Integer fAC_ID) {
		FAC_ID = fAC_ID;
	}




	public Integer getFAC_CLIE_ID() {
		return FAC_CLIE_ID;
	}




	public void setFAC_CLIE_ID(Integer fAC_CLIE_ID) {
		FAC_CLIE_ID = fAC_CLIE_ID;
	}




	public String getFAC_TELEFONO() {
		return FAC_TELEFONO;
	}




	public void setFAC_TELEFONO(String fAC_TELEFONO) {
		FAC_TELEFONO = fAC_TELEFONO;
	}




	public String getFAC_DIRECCION() {
		return FAC_DIRECCION;
	}




	public void setFAC_DIRECCION(String fAC_DIRECCION) {
		FAC_DIRECCION = fAC_DIRECCION;
	}




	public Integer getFAC_CIU_ID() {
		return FAC_CIU_ID;
	}




	public void setFAC_CIU_ID(Integer fAC_CIU_ID) {
		FAC_CIU_ID = fAC_CIU_ID;
	}




	public String getFAC_CORREO() {
		return FAC_CORREO;
	}




	public void setFAC_CORREO(String fAC_CORREO) {
		FAC_CORREO = fAC_CORREO;
	}




	public double getFAC_SUBTOTAL() {
		return FAC_SUBTOTAL;
	}




	public void setFAC_SUBTOTAL(double fAC_SUBTOTAL) {
		FAC_SUBTOTAL = fAC_SUBTOTAL;
	}




	public double getFAC_IVA() {
		return FAC_IVA;
	}




	public void setFAC_IVA(double fAC_IVA) {
		FAC_IVA = fAC_IVA;
	}




	public double getFAC_TOTAL() {
		return FAC_TOTAL;
	}




	public void setFAC_TOTAL(double fAC_TOTAL) {
		FAC_TOTAL = fAC_TOTAL;
	}




	@Override
	public String toString() {
		return "Factura [FAC_ID=" + FAC_ID + ", FAC_CLIE_ID=" + FAC_CLIE_ID + ", FAC_TELEFONO=" + FAC_TELEFONO
				+ ", FAC_DIRECCION=" + FAC_DIRECCION + ", FAC_CIU_ID=" + FAC_CIU_ID + ", FAC_CORREO=" + FAC_CORREO
				+ ", FAC_SUBTOTAL=" + FAC_SUBTOTAL + ", FAC_IVA=" + FAC_IVA + ", FAC_TOTAL=" + FAC_TOTAL + "]";
	}
	
	
	


	
}
