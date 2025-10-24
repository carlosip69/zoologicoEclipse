package zoologico.trabajadores;
import zoologico.animales.*;

public class Cuidador extends Empleados {

	public Cuidador(String nombre) {
		
		super(nombre);
		System.out.println(nombre+" ha pasado a ser Cuidador");
		
	}
	
	public void alimentar(Animal unAnimal) {
		
		System.out.println(nombre+" alimento un animal del tipo"+unAnimal.getClass());
	}
}
