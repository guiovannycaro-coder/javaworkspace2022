
package com.soa.implementacion;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para anonymous complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType>
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="operacionReturn" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "operacionReturn"
})
@XmlRootElement(name = "operacionResponse")
public class OperacionResponse {

    protected double operacionReturn;

    /**
     * Obtiene el valor de la propiedad operacionReturn.
     * 
     */
    public double getOperacionReturn() {
        return operacionReturn;
    }

    /**
     * Define el valor de la propiedad operacionReturn.
     * 
     */
    public void setOperacionReturn(double value) {
        this.operacionReturn = value;
    }

}
