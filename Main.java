/**
 * Clase principal para probar la aplicación.
 * Realiza la Instanciación de objetos.
 */
public class Main {
    public static void main(String[] args) {
        // Instanciación de Objetos
        Libro miLibro = new Libro("Cien años de soledad", "Gabriel García Márquez");

        // Uso de métodos
        System.out.println("--- Información Inicial ---");
        miLibro.mostrarInfo();
        
        System.out.println("\n--- Realizando acción ---");
        miLibro.prestar();
        
        System.out.println("\n--- Estado Actualizado ---");
        miLibro.mostrarInfo();
    }
}