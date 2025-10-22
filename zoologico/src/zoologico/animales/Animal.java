package zoologico.animales;

public abstract class Animal {

	protected int numeroAletas;
	protected int numeroPatas;
	protected boolean tienePulmones;
	protected boolean tieneBranquias;
	
	
	protected void respira() {
		System.out.println("Un Animal respira");
		
	}
	
	public Animal() {
		System.out.println("Se creo un animal ");
	}
	
	
	
	
	
	
}
