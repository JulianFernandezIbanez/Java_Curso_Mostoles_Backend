package com.example;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
@Builder
public class Persona_Con_Lombok {

	private String nombre;
	private String primerApellido;
	private String segindoApellido;
	private Genero genero;
	private LocalDate fechaNacimiento;
	private double estatura;
	
}
