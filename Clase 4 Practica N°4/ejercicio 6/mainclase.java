import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<Producto> productos = new ArrayList<>();

        productos.add(new Producto("Teclado", 15000));
        productos.add(new Producto("Mouse", 8000));
        productos.add(new Producto("Monitor", 120000));
        productos.add(new Producto("Auriculares", 25000));

        for (int i = 0; i < productos.size(); i++) {

            System.out.println(
                "Producto: " + productos.get(i).getNombre() +
                " - Precio: " + productos.get(i).getPrecio()
            );
        }
    }
}