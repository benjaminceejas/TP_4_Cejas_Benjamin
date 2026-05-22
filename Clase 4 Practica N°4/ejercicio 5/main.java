import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<Alumno> alumnos = new ArrayList<>();

        alumnos.add(new Alumno("Juan", 8.5));
        alumnos.add(new Alumno("María", 9));
        alumnos.add(new Alumno("Pedro", 7));

        for (int i = 0; i < alumnos.size(); i++) {

            System.out.println("Nombre: " + alumnos.get(i).getNombre());
            System.out.println("Nota: " + alumnos.get(i).getNota());
            System.out.println("-");
        }
    }
}