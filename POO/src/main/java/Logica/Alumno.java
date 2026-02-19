
package Logica;

public class Alumno {
    int id;
    String nombre;
    String apellido;
    
    public void mostrarNombre(){
    System.out.println("Hola, soy un alumno");
    }
    
    public void saberAprobado(double calificacion){
        
    if(calificacion >=6){
    System.out.println("Aprobe la materia!");
    }
    else{
    System.out.println("Uy no aprobe..");
    }
    
    }
}
