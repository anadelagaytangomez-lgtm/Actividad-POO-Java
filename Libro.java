/**
 * Clase que representa un Libro.
 * Cumple con: Atributos, Constructor y Métodos.
 */
public class Libro {
    // Atributos (Definición de propiedades)
    private String titulo;
    private String autor;
    private boolean disponible;

    // Constructor (Inicialización del objeto)
    public Libro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
        this.disponible = true;
    }

    // Métodos (Acciones del objeto)
    public void prestar() {
        disponible = false;
        System.out.println("Has prestado el libro: " + titulo);
    }

    public void mostrarInfo() {
        String estado = disponible ? "Disponible" : "Prestado";
        System.out.println("Libro: " + titulo + " | Autor: " + autor + " | Estado: " + estado);
    }
}