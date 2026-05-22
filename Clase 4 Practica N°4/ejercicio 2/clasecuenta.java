public class Cuenta {

     String titular;
     double saldo;

    public Cuenta(String titular, double saldo) {
        this.titular = titular;

        if (saldo >= 0) {
            this.saldo = saldo;
        } else {
            this.saldo = 0;
            System.out.println("El saldo no puede ser negativo");
        }
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        if (saldo >= 0) {
            this.saldo = saldo;
        } else {
            System.out.println("Error: el saldo no puede ser negativo");
        }
    }

    public void mostrarSaldo() {
        System.out.println("Saldo actual: $" + saldo);
    }

    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            System.out.println("Depósito realizado");
        } else {
            System.out.println("El monto debe ser positivo");
        }
    }
}