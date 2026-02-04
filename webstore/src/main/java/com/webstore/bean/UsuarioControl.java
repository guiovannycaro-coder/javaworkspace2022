/**
 * @name Usuario Control
 *
 * @ description crud de Usuario
 *
 * @author Guiovanny Anatoli Caro Daza [guiovanny.caro@tncolombia.com.co]
 * @copyright TN Colombia SAS
 * @module Back Recargas Inpec,
 * @version 1.14.0
 * @date 11 de agosto de 2020
 */
package com.webstore.bean;




import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;
import javax.faces.model.SelectItem;

import com.webstore.facade.entity.UsuarioFacade;
import com.webstore.models.Usuarios;

@ManagedBean(name = "usuarioControl")
@RequestScoped
public class UsuarioControl {

    
	UsuarioFacade facade = new UsuarioFacade();
    Usuarios obj = null;
  
    String nomusuario;

    public String getNomusuario() {
        return nomusuario;
    }

    public void setNomusuario(String nomusuario) {
        this.nomusuario = nomusuario;
    }



    String usuario;

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }


    String redirigir;

    public String getRedirigir() {
        return redirigir;
    }

    public void setRedirigir(String redirigir) {
        this.redirigir = redirigir;
    }







    
    public void validarPrimerIngreso(Long idusuario) {
        obj = facade.findBylogId(idusuario);

        if (obj != null) {
            redirigir = "true";
            System.out.println(" rta:    " + redirigir);
        } else {
            redirigir = "false";
        }

    }


}
