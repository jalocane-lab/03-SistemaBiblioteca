package biblioteca;

public class Socio {
	
	private String nombre;
	private String dni;
	
	public Socio(String nombre, String dni) {
		this.nombre = nombre;
		this.dni = dni;
	}
	
	public String getNombre() {
		return nombre;
	}
	public String getDni() {
		return dni;
	}
	
	public void mostrarInfo() {
		System.out.println("Nombre del Socio: " + nombre + " --> DNI: " + dni);
	} 
	
	

}
