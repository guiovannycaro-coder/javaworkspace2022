package com.ceiba.biblioteca.model;

import java.time.LocalDate;

public class Prestamo {
	private String isbn;
    private String identificacionUsuario;
    private int tipoUsuario;
    private LocalDate fechaPrestamo;
    private LocalDate fechaMaximaDevolucion;
    
	public Prestamo() {

	}
	
	public Prestamo(String isbn, String identificacionUsuario, int tipoUsuario, LocalDate fechaPrestamo,
			LocalDate fechaMaximaDevolucion) {
		
		this.isbn = isbn;
		this.identificacionUsuario = identificacionUsuario;
		this.tipoUsuario = tipoUsuario;
		this.fechaPrestamo = fechaPrestamo;
		this.fechaMaximaDevolucion = fechaMaximaDevolucion;
	}

	public String getIsbn() {
		return isbn;
	}

	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}

	public String getIdentificacionUsuario() {
		return identificacionUsuario;
	}

	public void setIdentificacionUsuario(String identificacionUsuario) {
		this.identificacionUsuario = identificacionUsuario;
	}

	public int getTipoUsuario() {
		return tipoUsuario;
	}

	public void setTipoUsuario(int tipoUsuario) {
		this.tipoUsuario = tipoUsuario;
	}

	public LocalDate getFechaPrestamo() {
		return fechaPrestamo;
	}

	public void setFechaPrestamo(LocalDate fechaPrestamo) {
		this.fechaPrestamo = fechaPrestamo;
	}

	public LocalDate getFechaMaximaDevolucion() {
		return fechaMaximaDevolucion;
	}

	public void setFechaMaximaDevolucion(LocalDate fechaMaximaDevolucion) {
		this.fechaMaximaDevolucion = fechaMaximaDevolucion;
	}

	@Override
	public String toString() {
		return "Prestamo [isbn=" + isbn + ", identificacionUsuario=" + identificacionUsuario + ", tipoUsuario="
				+ tipoUsuario + ", fechaPrestamo=" + fechaPrestamo + ", fechaMaximaDevolucion=" + fechaMaximaDevolucion
				+ "]";
	}
	
	
    
    
}
