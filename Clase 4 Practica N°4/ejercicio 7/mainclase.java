import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<Personaje> personajes = new ArrayList<>();

        personajes.add(new Personaje("Guerrero", 100));
        personajes.add(new Personaje("Mago", 50));
        personajes.add(new Personaje("Arquero", 0));
        personajes.add(new Personaje("Dragón", -10));
        personajes.add(new Personaje("Caballero", 80));

        for (int i = 0; i < personajes.size(); i++) {

            if (personajes.get(i).getVida() > 0) {

                System.out.println(
                    "Personaje: " + personajes.get(i).getNombre() +
                    " - Vida: " + personajes.get(i).getVida()
                );
            }
        }
    }
}