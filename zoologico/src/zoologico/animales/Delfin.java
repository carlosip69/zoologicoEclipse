package zoologico.animales;

public class Delfin extends Mamifero{

	String nombre;
	String tipo;
	
	public Delfin(String nombre,String tipo) {
		
		this.nombre=nombre;
		this.tipo=tipo;
		this.numeroAletas=2;
		this.numeroPatas=0;
		
		System.out.println("Se creo un delfin");
		System.out.println("¿Tiene pulmones? "+tienePulmones);
		System.out.println("¿Tiene branquias? "+tieneBranquias);
		System.out.println("Hay un perro de tipo "+tipo+" y de nombre "+nombre);
		
	}
	
	public void respira() {
		System.out.println("Un delfin respira por el espiraculo");
	}
	
	
	
	
}
