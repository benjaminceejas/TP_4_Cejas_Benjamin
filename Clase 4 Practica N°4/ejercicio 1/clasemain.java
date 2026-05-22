public class Main {

    public static void main(String[] args) {

        Persona persona1 = new Persona("Paul", 20);
        Persona persona2 = new Persona("Mia", 18);

        persona1.mostrarInfo();
        System.out.println();

        persona2.mostrarInfo();
        System.out.println();

        persona1.setEdad(-5);

        System.out.println();
        persona1.mostrarInfo();
    }
}