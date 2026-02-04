package com.ceiba.biblioteca.interfase;

import java.time.LocalDate;

import com.ceiba.biblioteca.model.Prestamo;

public interface InterFacePrestamo {
	public Prestamo crearPrestamo(Prestamo prestamo);
	public void validarTipoUsuario(int tipoUsuario);
	public LocalDate calcularFechaDevolucion(LocalDate fechaInicio, int tipoUsuario);
	
}
