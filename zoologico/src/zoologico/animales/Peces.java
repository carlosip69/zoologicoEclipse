package zoologico.animales;

public abstract class Peces extends Animal {

	public Peces(){
		
		this.tienePulmones=false;
		this.tieneBranquias=true;
		System.out.println("Se creo un pez");		
	}
	
	public void respira() {
		
		System.out.println("Un pez respira");
	}
	
}
