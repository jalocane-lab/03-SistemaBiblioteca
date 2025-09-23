package biblioteca;

public class Prestamo {
	private Libro libro;
	private Socio socio;
	private String fechaInicio;
	private String fechaFin;
	

	public Prestamo(Libro libro, Socio socio, String fechaInicio, String fechaFin) {
		super();
		this.libro = libro;
		this.socio = socio;
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
	}

	public String getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(String fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public String getFechaFin() {
		return fechaFin;
	}

	public void setFechaFin(String fechaFin) {
		this.fechaFin = fechaFin;
	}
	
	public void mostrarInfo() {
		System.out.println("Nombre del Socio: " + socio.getNombre() + " --> DNI: " + socio.getDni() + "Libro: " + libro.getTitulo());
	}
	

}
