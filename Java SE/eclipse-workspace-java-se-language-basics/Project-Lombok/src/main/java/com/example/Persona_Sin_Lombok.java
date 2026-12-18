package com.example;

import java.time.LocalDate;
import java.util.Objects;

public class Persona_Sin_Lombok {

	private String nombre;
	private String primerApellido;
	private String segindoApellido;
	private Genero genero;
	private LocalDate fechaNacimiento;
	private double estatura;
	
	
	public Persona_Sin_Lombok() {
		super();
		// TODO Auto-generated constructor stub
	}


	public Persona_Sin_Lombok(String nombre, String primerApellido, String segindoApellido, Genero genero,
			LocalDate fechaNacimiento, double estatura) {
		super();
		this.nombre = nombre;
		this.primerApellido = primerApellido;
		this.segindoApellido = segindoApellido;
		this.genero = genero;
		this.fechaNacimiento = fechaNacimiento;
		this.estatura = estatura;
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public String getPrimerApellido() {
		return primerApellido;
	}


	public void setPrimerApellido(String primerApellido) {
		this.primerApellido = primerApellido;
	}


	public String getSegindoApellido() {
		return segindoApellido;
	}


	public void setSegindoApellido(String segindoApellido) {
		this.segindoApellido = segindoApellido;
	}


	public Genero getGenero() {
		return genero;
	}


	public void setGenero(Genero genero) {
		this.genero = genero;
	}


	public LocalDate getFechaNacimiento() {
		return fechaNacimiento;
	}


	public void setFechaNacimiento(LocalDate fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}


	public double getEstatura() {
		return estatura;
	}


	public void setEstatura(double estatura) {
		this.estatura = estatura;
	}


	@Override
	public String toString() {
		return "Persona_Sin_Lombok [nombre=" + nombre + ", primerApellido=" + primerApellido + ", segindoApellido="
				+ segindoApellido + ", genero=" + genero + ", fechaNacimiento=" + fechaNacimiento + ", estatura="
				+ estatura + "]";
	}


	@Override
	public int hashCode() {
		return Objects.hash(Double.valueOf(estatura), fechaNacimiento, genero, nombre, primerApellido, segindoApellido);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Persona_Sin_Lombok other = (Persona_Sin_Lombok) obj;
		return Double.doubleToLongBits(estatura) == Double.doubleToLongBits(other.estatura)
				&& Objects.equals(fechaNacimiento, other.fechaNacimiento) && genero == other.genero
				&& Objects.equals(nombre, other.nombre) && Objects.equals(primerApellido, other.primerApellido)
				&& Objects.equals(segindoApellido, other.segindoApellido);
	}	
	
	
	
}
