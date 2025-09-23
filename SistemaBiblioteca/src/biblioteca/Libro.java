package biblioteca;

public class Libro {
	
	private String titulo;
	private String autor;
	private int isbn;	

	public Libro(String titulo, String autor, int isbn) {
		this.titulo = titulo;
		this.autor = autor;
		this.isbn = isbn;
}
	public String getTitulo() {
        return titulo;
	}
	public String getAutor() {
        return autor;
	}
	public int getisbn() {
        return isbn;
	}
	public void mostrarInfo() {
		System.out.println(" Título: " + titulo + " --> Autor: " + autor + " --> ISBN: " + isbn );
	} 
}
