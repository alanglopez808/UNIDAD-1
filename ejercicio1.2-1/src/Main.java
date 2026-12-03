public class Main {
    public static void main(String[] args) {
        CuentaAhorros cuenta = new CuentaAhorros("CA-001482", 150000.0, 36.0);

        System.out.println("Cuenta: " + cuenta.getNumeroCuenta() + " | Saldo inicial: $" + cuenta.getSaldo());
        cuenta.depositar(50000.0);
        cuenta.aplicarInteresMensual();
        System.out.println("Saldo final actualizado: $" + cuenta.getSaldo());
    }
}