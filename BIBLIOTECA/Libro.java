package BIBLIOTECA;

public class Libro {
    private int codigo;
    private String titulo;
    private String autor;
    private String editorial;
    private int anio;
    
    public Libro(int codigoLibro, String tituloLibro, String autorLibro, String editorialLibro, int anioLibro){
       codigo = codigoLibro;
       titulo = tituloLibro;
       autor = autorLibro;
       editorial = editorialLibro;
       anio = anioLibro; 
    }

    public void getTitulo(){
        System.out.println("El titulo del libro es: "+ titulo);
    }

    public void setEditorial(int buscarCodigo, String editorialNueva){
        

        if (buscarCodigo == codigo) {
        
            editorial = editorialNueva;
        }
    }

    public boolean esPosteriorA(int unAnio, boolean bandera){
        if (anio > unAnio) {
            bandera = true;
        } else {
            bandera = false;
        }
        System.out.println("Se publico despues de ese anio?: "+bandera);
        return bandera;
    }

    public void mostrarDatos(){
        System.out.println("Codigo: "+codigo+" Titulo: "+titulo+" Autor: "+autor+" Editorial: "+editorial+" Anio: "+anio);
    }
}
