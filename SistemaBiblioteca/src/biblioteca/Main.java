package biblioteca;

public class Main {

	public static void main(String[] args) {
		
		Socio socio1 = new Socio ("Lucas Fuentes", "25.035.321" );
		Libro libro1 = new Libro ("Cronicas Marcianas", "Ray Bradbury", 1234);
		Prestamo prestamos = new Prestamo (libro1, socio1, "12/08/25", "30/08/25");
		
		socio1.mostrarInfo();
		libro1.mostrarInfo();
		prestamos.mostrarInfo();

	}

}
