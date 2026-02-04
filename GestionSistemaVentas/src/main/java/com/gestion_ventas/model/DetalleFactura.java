package com.gestion_ventas.model;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@SuppressWarnings("all") // Nombres a utilizar en los objetos JSON a enviar al cliente
@ApiModel(value = "DetalleFactura", description = "Esta clase representa la informacion DetalleFactura")
public class DetalleFactura {
	
	
	@ApiModelProperty(value = "DETFACT_ID", required = true, dataType = "Integer", example = "00000000", position = 1)
	Integer DETFACT_ID;
	@ApiModelProperty(value = "DETFACT_CLIE_ID", required = true, dataType = "Integer", example = "00000000", position = 2)
	Integer DETFACT_CLIE_ID;
	@ApiModelProperty(value = "FACT_ID", required = true, dataType = "Integer", example = "00000000", position = 3)
	Integer FACT_ID;
	@ApiModelProperty(value = "DETFACT_PROD_ID", required = true, dataType = "Integer", example = "00000000", position = 4)
	Integer  DETFACT_PROD_ID;
	@ApiModelProperty(value = "DETFACT_CANTIDAD", required = true, dataType = "Integer", example = "00000000", position = 5)
     double DETFACT_CANTIDAD;
	@ApiModelProperty(value = "DETFACT_PRECIO", required = true, dataType = "Integer", example = "00000000", position = 6)
	 double DETFACT_PRECIO;
	
	public DetalleFactura() {
		
	}

	public DetalleFactura(Integer dETFACT_ID, Integer dETFACT_CLIE_ID, Integer fACT_ID, Integer dETFACT_PROD_ID,
			double dETFACT_CANTIDAD, double dETFACT_PRECIO) {
		DETFACT_ID = dETFACT_ID;
		DETFACT_CLIE_ID = dETFACT_CLIE_ID;
		FACT_ID = fACT_ID;
		DETFACT_PROD_ID = dETFACT_PROD_ID;
		DETFACT_CANTIDAD = dETFACT_CANTIDAD;
		DETFACT_PRECIO = dETFACT_PRECIO;
	}

	public Integer getDETFACT_ID() {
		return DETFACT_ID;
	}

	public void setDETFACT_ID(Integer dETFACT_ID) {
		DETFACT_ID = dETFACT_ID;
	}

	public Integer getDETFACT_CLIE_ID() {
		return DETFACT_CLIE_ID;
	}

	public void setDETFACT_CLIE_ID(Integer dETFACT_CLIE_ID) {
		DETFACT_CLIE_ID = dETFACT_CLIE_ID;
	}

	public Integer getFACT_ID() {
		return FACT_ID;
	}

	public void setFACT_ID(Integer fACT_ID) {
		FACT_ID = fACT_ID;
	}

	public Integer getDETFACT_PROD_ID() {
		return DETFACT_PROD_ID;
	}

	public void setDETFACT_PROD_ID(Integer dETFACT_PROD_ID) {
		DETFACT_PROD_ID = dETFACT_PROD_ID;
	}

	public double getDETFACT_CANTIDAD() {
		return DETFACT_CANTIDAD;
	}

	public void setDETFACT_CANTIDAD(double dETFACT_CANTIDAD) {
		DETFACT_CANTIDAD = dETFACT_CANTIDAD;
	}

	public double getDETFACT_PRECIO() {
		return DETFACT_PRECIO;
	}

	public void setDETFACT_PRECIO(double dETFACT_PRECIO) {
		DETFACT_PRECIO = dETFACT_PRECIO;
	}

	@Override
	public String toString() {
		return "DetalleFactura [DETFACT_ID=" + DETFACT_ID + ", DETFACT_CLIE_ID=" + DETFACT_CLIE_ID + ", FACT_ID="
				+ FACT_ID + ", DETFACT_PROD_ID=" + DETFACT_PROD_ID + ", DETFACT_CANTIDAD=" + DETFACT_CANTIDAD
				+ ", DETFACT_PRECIO=" + DETFACT_PRECIO + "]";
	}
	
	
	 
	
}
