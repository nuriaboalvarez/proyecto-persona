
/**
 * Write a description of class Persona here.
 * 
 * @author Nuria 
 * @version 27-11-2026
 */
public class Persona {
    // Declaración de atributos
    private String nombre;
    private int edad;

    /**
     * Constructor for objects of class Persona
     */
    public Persona(String elNombre, int laEdad) {
        // Inicialización de variables
        nombre = elNombre;
        edad = laEdad;
    }
    
    public String getNombrePersona() {
        return nombre;
    }
    
    public int getEdadPersona() {
        return edad;
    }
    
    public void imprimirDetalles() {
        System.out.println("Nombre:" + nombre);
        System.out.println("Edad:" + edad);
    }
    
    public boolean esMayorDeEdad() {
        if(edad >= 18) {
            return true;
        }
        else {
            return false;
        }
    }
    
    public void cumplirAnos() {
        edad = edad + 1;
    }
    public String obtenerEtapaDeVida() {
        if(edad < 18) {
            return "Menor de edad";
        }
        if (edad >= 18 && edad < 65) {
            return "Adulto";
        }
        else {
            return "Jubilado";
        }
    }
    
     public void imprimirSiEsMayorQue(int edadAComparar) {
        if (edadAComparar == edad ) {
            System.out.println(nombre + " tiene" + edadAComparar + " años");
        }
        else if (edadAComparar > edad ) {
            System.out.println(nombre + " tiene más de" + edadAComparar + " años");
        }
        else {
            System.out.println(nombre + " tiene menos de" + edadAComparar + " años");
        }
    }
    
    public void diagnosticoDeVoto() {
        boolean puedeVotar = edad >= 18;
        if (edad >= 18) {
            System.out.println (nombre + " puede votar.");
            if (edad >= 60) {
            System.out.println (nombre + " votará a un partido conservador.");
            }
            else {
            System.out.println (nombre + " votará a un partido progresista.");
            }
        }            
        else {
            System.out.println ("No tiene edad para votar.");
        }
    }
}