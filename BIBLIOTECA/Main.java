package BIBLIOTECA;

public class Main {
    public static void main(String[] args) {
        Libro libro = new Libro(1, "Como sera el barranco si el sapo lo cruza al trote", "Eduardo Sacheri", "lalo", 1998);
        Libro libro2= new Libro(2, "El ajedrecista que defiende con la cola", "Eduardo Sacheri", "lalo", 2003);
        libro.mostrarDatos();
        libro2.mostrarDatos();
        int buscarCodigo = 2;
        String editorialNueva = "laura";
        libro2.setEditorial(buscarCodigo, editorialNueva);
        libro.mostrarDatos();
        libro2.mostrarDatos();

    }
    
}
