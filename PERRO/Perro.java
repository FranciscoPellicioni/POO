package PERRO;
 public class Perro {
    private String nombre;
    private int edad;

    public Perro(String nombreInicial, int edadInicial) {
        nombre = nombreInicial;
        edad = edadInicial;
    }

    public void ladrar() {
        System.out.println(nombre + " dice: ¡GUAU!");
    }

    public void cumplirAnios() {
        edad = edad + 1;
        System.out.println(nombre + " tiene " + edad + " años");
    }
 }

