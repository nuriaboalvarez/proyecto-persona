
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
}