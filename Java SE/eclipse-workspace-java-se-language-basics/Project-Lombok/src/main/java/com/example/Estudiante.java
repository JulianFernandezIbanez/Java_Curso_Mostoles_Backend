package com.example;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Estudiante(String nombre,
		String primerApellido, 
		String segundoApellido, 
		int asignaturas, 
		Genero genero, 
		LocalDate fechaAlta, 
		LocalDate fechaNacimiento,
		Facultad facultad,
		BigDecimal beca) {	
}
