public class Main {
    public static void main(String[] args) {
        Factura factura1 = new Factura("FC-0001-00000128", "Despensa López", 15000.0);
        double iva = factura1.getMontoNeto() * 0.21;
        double total = factura1.calcularTotalConIVA();

        System.out.println("Factura: " + factura1.getNumeroFactura());
        System.out.println("Cliente: " + factura1.getCliente());
        System.out.println("Monto neto: $" + factura1.getMontoNeto());
        System.out.println("IVA (21%): $" + iva);
        System.out.println("Total con IVA: $" + total);
    }
}