package zoologico.animales;

public class Congrio extends Peces {

	String especie;
	String nombre;
	
	public Congrio(String especie,String nombre) {
		
		this.especie=especie;
		this.nombre=nombre;
		
		this.numeroAletas=4;
		this.numeroPatas=0;
		
		System.out.println("Se creo un congrio");
		System.out.println("¿Tiene pulmones? "+tienePulmones);
		System.out.println("¿Tiene branquias? "+tieneBranquias);
		System.out.println("Hay un bocarte de especie "+especie+" y de nombre "+nombre);
	}
	 
	public void respira() {
		System.out.println("Un congrio respira por las branquias");
	
	}
}
