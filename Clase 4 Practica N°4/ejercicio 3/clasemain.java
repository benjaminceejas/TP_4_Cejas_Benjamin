public class Main {

    public static void main(String[] args) {

        Producto p1 = new Producto("Teclado", 10);

        p1.mostrarProducto();

        System.out.println("-");

        p1.setStock(25);

        p1.mostrarProducto();

        System.out.println("-");

        p1.setStock(-5);

        p1.mostrarProducto();
    }
}