package com.example;

import java.math.BigDecimal;
import java.time.LocalDate;


public class App {

	void main() {
		
		var persona1 = new Persona_Sin_Lombok("Pepe","Perez","Rodriguez",Genero.OTRO,LocalDate.of(2020, 01, 01),1.75);
		
		var persona2 = new Persona_Con_Lombok();
		
		var estudiante1 = new Estudiante("Stefan", "Soka", "", 10, Genero.HOMBRE, LocalDate.of(2020, 01, 01), LocalDate.of(2000, 01, 01), Facultad.INFORMATICA,BigDecimal.valueOf(0));
		
		
		persona2 = Persona_Con_Lombok.builder()
			.nombre("Jose Ramon")
			.primerApellido("Oliva")
			.segindoApellido("Haba")
			.genero(Genero.HOMBRE)
			.fechaNacimiento(LocalDate.now())
			.estatura(1.50)
		.build();
		
		
		System.out.println(persona1.toString());
		System.out.println(persona2.toString());
		System.out.println(estudiante1.toString());

	}
	
}
