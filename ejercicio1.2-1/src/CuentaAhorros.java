public class CuentaAhorros {
    private String numeroCuenta;
    private double saldo;
    private double tasaInteresAnual;

    public CuentaAhorros(String numeroCuenta, double saldo, double tasaInteresAnual) {
        this.numeroCuenta = numeroCuenta;
        if (saldo < 0) {
            throw new IllegalArgumentException("El saldo inicial no puede ser negativo.");
        }
        if (tasaInteresAnual < 0) {
            throw new IllegalArgumentException("La tasa de interés anual no puede ser negativa.");
        }
        this.saldo = saldo;
        this.tasaInteresAnual = tasaInteresAnual;
    }

    public void depositar(double monto) {
        if (monto <= 0) {
            System.out.println("El monto a depositar debe ser mayor a 0.");
            return;
        }
        saldo += monto;
        System.out.println("Depósito realizado (+$" + monto + "). Saldo actual: $" + saldo);
    }

    public void retirar(double monto) {
        if (monto <= 0) {
            System.out.println("El monto a retirar debe ser mayor a 0.");
            return;
        }
        if (monto > saldo) {
            System.out.println("Fondos insuficientes para retirar $" + monto + ". Saldo disponible: $" + saldo);
            return;
        }
        saldo -= monto;
        System.out.println("Retiro realizado (-$" + monto + "). Saldo actual: $" + saldo);
    }

    public void aplicarInteresMensual() {
        double interesMensual = saldo * (tasaInteresAnual / 12.0) / 100.0;
        saldo += interesMensual;
        System.out.println("Interés mensual aplicado (+$" + interesMensual + "). Nuevo saldo: $" + saldo);
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public double getTasaInteresAnual() {
        return tasaInteresAnual;
    }
}