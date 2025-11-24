package clases;

public class Persona {
    private String nombre;
    private int edad;

//constructor
    public Persona(String nombre, int edad){
        this.nombre = nombre;
        this.edad = edad;
    }


    //estos son los getters y setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

//para mostrar información, usarémos este método
    public void despliegaInformacion(){
        System.out.println(" Nombre: " + nombre + " Edad: "  + edad); 
    }

}