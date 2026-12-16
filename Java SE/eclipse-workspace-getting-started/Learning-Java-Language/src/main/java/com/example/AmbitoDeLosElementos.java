package com.example;

public class AmbitoDeLosElementos {
	
	static int cont = 3;
	int cont2 = 24;

	public static void main(String[] args) {
		
		var obj = new AmbitoDeLosElementos();
		
		IO.println(cont);
		System.out.println(obj.cont2);
		System.out.println(new AmbitoDeLosElementos().cont2);
		
		var empleado1 = new Empleado();
		
		System.out.println(empleado1.NACIONALIDAD);
	}
	
}
