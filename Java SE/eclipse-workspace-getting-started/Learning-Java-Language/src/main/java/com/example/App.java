void main() {
	
	Persona persona = new Persona();
	
	persona.nombre = "Pepa";
	persona.primerApellido = "Perez";
	persona.segundoApellido = "Martinez";
	persona.estatura = 1.70;
	
	IO.println(persona.nombre + " " 
			+ persona.primerApellido + " " 
			+ persona.segundoApellido+" "
			+ persona.estatura);

}
