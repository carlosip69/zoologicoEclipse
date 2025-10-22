package zoologico.animales;

public class Perro extends Mamifero {

	 String nombre;
	 String raza;
	
	public Perro(String raza, String nombre) {
				
		this.nombre=nombre;
		this.raza=raza;
		
		this.numeroAletas=0;
		this.numeroPatas=4;
		
		System.out.println("Se creo un perro");
		System.out.println("¿Tiene pulmones? "+tienePulmones);
		System.out.println("¿Tiene branquias? "+tieneBranquias);
		System.out.println("Hay un perro de raza "+raza+" y de nombre "+nombre);
	}
	 
	public void respira() {
		System.out.println("Un perro respira por la boca");
	}
}
