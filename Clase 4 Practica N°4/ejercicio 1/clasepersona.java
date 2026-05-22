public class Persona {

    String nombre;
     int edad;

    public Persona(String nombre, int edad) {
        this.nombre = nombre;

        if (edad >= 0) {
            this.edad = edad;
        } else {
            this.edad = 0;
            System.out.println("La edad no puede ser negativa");
        }
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if (edad >= 0) {
            this.edad = edad;
        } else {
            System.out.println("Error: la edad no puede ser negativa");
        }
    }

    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
    }
}