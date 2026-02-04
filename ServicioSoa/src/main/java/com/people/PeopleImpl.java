package com.people;

public class PeopleImpl implements People{

	private String name = null;
	private int edad = 0;
	@Override
	public void setName(String name) {
		this.name = name;
		
	}

	@Override
	public String getName() {

		return name;
	}

	@Override
	public int getAge() {
		
		return 0;
	}

	@Override
	public void setAge(int edad) {

		this.edad= edad;
	}

	@Override
	public double operacion(int opcion, int valor1, int valor2) {
		// TODO Auto-generated method stub
		return 0;
	}
	


}
