package PERSONA;
/*Ejercicio 1 - Tu primera clase
#Objetivo

#Crear una clase.

Creá una clase llamada Persona.

Debe tener los atributos:

nombre
edad

Y un método:

mostrarDatos()

Que imprima:

Nombre: Francisco
Edad: 20

En main() creá un objeto y asignale valores.*/

public class Persona {
   private String nombre;
   private int edad;
   
   public Persona(String nombre, int edad){
      this.nombre = nombre;
      this.edad = edad; 
   }
    

   public  void mostrarDatos(){
      System.out.println("Nombe:"+nombre );
      System.out.println("Edad:"+edad);
   }

public class Main {
   public static void main(String[] args){
      Persona persona = new Persona("Francisco", 20);
      persona.mostrarDatos();



      }
   }
}
