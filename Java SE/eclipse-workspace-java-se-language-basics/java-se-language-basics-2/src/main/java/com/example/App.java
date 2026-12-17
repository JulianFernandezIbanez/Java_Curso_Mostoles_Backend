package com.example;

public class App {
	
	void main() {
		
		
		Persona persona1 = new Persona();
		
		persona1.setNombre("Pepito");
		
		IO.println(persona1.toString());
		
		var persona2 = new Persona();
		
		persona2.setNombre("Jose");
		
		IO.println(persona2.toString());
		
		boolean cmprPersona = persona1.equals(persona2);
		
		if (cmprPersona) {
			
			IO.println("Nombre identicos");
			
		}else {
			
			IO.println("Nombre diferentes");
			
		}
		
	}
	
}
