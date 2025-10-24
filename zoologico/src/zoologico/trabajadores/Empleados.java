package zoologico.trabajadores;

public class Empleados {
	
	protected String nombre;
	
	public Empleados(String nombre) {
		
		this.nombre=nombre;
		System.out.println("Se contrato un empleado de nombre "+nombre);
	}
}
