package com.example;

public class Persona {
	
	String nombre;
	String primerApellido;
	String segundoApellido;
	double estatura;
	
	public Persona(String nombre, double estatura) {
		
			super();
			this.nombre = nombre;
			this.estatura = estatura;
		
	}
	
	public Persona() {
		
		super();
	}

	@Override
	public String toString() {
		return "Persona [nombre=" + nombre + ", primerApellido=" + primerApellido + ", segundoApellido="
				+ segundoApellido + "]";
	}
	
	
	
}
