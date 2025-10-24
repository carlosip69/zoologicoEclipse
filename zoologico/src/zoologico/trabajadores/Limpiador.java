package zoologico.trabajadores;

import zoologico.animales.*;

public class Limpiador extends Empleados {

	public Limpiador(String nombre) {
		
		super(nombre);
		System.out.println(nombre+" ha pasado a ser LImpiador");
	}
	
	public void limpiar(Animal unAnimal) {
		
		System.out.println(nombre+" ha limpiado un animal");
	}
	
	
	
}
