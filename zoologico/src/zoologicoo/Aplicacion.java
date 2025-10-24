package zoologicoo;

import zoologico.animales.*;
import zoologico.trabajadores.*;

public class Aplicacion {

	public Aplicacion() {
		
	
		Perro unPerro=new Perro("chiguagua", "Toby");
		unPerro.respira();
		System.out.println();
		Bocarte unBocarte=new Bocarte("Azul verdoso","Darwin");
		unBocarte.respira();
		System.out.println();
		Delfin unDelfin=new Delfin("Tursiops","Flipper");
		unDelfin.respira();
		System.out.println();
		Congrio unCongrio=new Congrio("negra","Marcos");
		unCongrio.respira();
		
		Empleados unEmpleado=new Empleados("Pepito");
		unEmpleado=new Limpiador("Luis");
		Cuidador unCuidador=new Cuidador("Angel");
		unCuidador.alimentar(unDelfin);
	}
	
	public static void main(String[] args) {
		Aplicacion unaAplicacion= new Aplicacion();
	}

	


}
