package zoologico.animales;

public class Bocarte extends Peces  {

	String color;
	String nombre;
	
	public Bocarte(String color,String nombre) {
		
		this.nombre=nombre;
		this.color=color;
		
		this.numeroAletas=2;
		this.numeroPatas=0;
		
		System.out.println("Se creo un bocarte");
		System.out.println("¿Tiene pulmones? "+tienePulmones);
		System.out.println("¿Tiene branquias? "+tieneBranquias);
		System.out.println("Hay un bocarte de color "+color+" y de nombre "+nombre);
	}
	 
	public void respira() {
		System.out.println("Un bocarte respira por las branquias");
	}
	
}
