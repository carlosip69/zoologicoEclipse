package zoologico.animales;

public abstract class Mamifero extends Animal{

	public Mamifero() {
		
		this.tienePulmones=true;
		this.tieneBranquias=false;
		System.out.println("Se creo un mamifero");
		
	}
	
	public void respira() {
		System.out.println("Un mamifero respira");
	}
	
}
