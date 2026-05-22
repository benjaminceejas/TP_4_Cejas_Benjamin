public class Producto {

     String nombre;
     int stock;

    public Producto(String nombre, int stock) {
        this.nombre = nombre;

        if (stock >= 0) {
            this.stock = stock;
        } else {
            System.out.println("Error: el stock no puede ser negativo.");
            this.stock = 0;
        }
    }

    public int getStock() {
        return stock;
    }
    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        } else {
            System.out.println("Error: el stock no puede ser negativo.");
        }
    }

    public void mostrarProducto() {
        System.out.println("Producto: " + nombre);
        System.out.println("Stock: " + stock);
    }
}