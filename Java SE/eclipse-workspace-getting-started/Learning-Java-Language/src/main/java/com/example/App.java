import com.example2.Coche;
import com.example2.Modelo;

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
	
	Persona persona2 = new Persona("Josefa", 1.23);
	Persona persona3 = new Persona("Marcos", 1.70);
	
	IO.println(persona2);
	IO.println(persona3.toString());
	
	Coche coche = new Coche();
	coche.setPropietario(persona);
	coche.setMarca("Renault");
	coche.setModelo(Modelo.MEGANE);
	IO.println(coche);

}
