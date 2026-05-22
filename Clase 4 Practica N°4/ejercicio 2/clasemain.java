public class Main {

    public static void main(String[] args) {

        Cuenta cuenta1 = new Cuenta("Carlos", 1500);

        cuenta1.mostrarSaldo();

        cuenta1.depositar(500);

        cuenta1.mostrarSaldo();

        cuenta1.setSaldo(-1000);

        cuenta1.mostrarSaldo();
    }
}