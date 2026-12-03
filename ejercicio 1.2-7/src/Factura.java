public class Factura {
    private String numeroFactura;
    private String cliente;
    private double montoNeto;

    public Factura(String numeroFactura, String cliente, double montoNeto) {
        this.numeroFactura = numeroFactura;
        this.cliente = cliente;
        this.montoNeto = Math.max(0.0, montoNeto);
    }

    public double calcularTotalConIVA() {
        return this.montoNeto * 1.21;
    }

    public String getNumeroFactura() {
        return numeroFactura;
    }

    public String getCliente() {
        return cliente;
    }

    public double getMontoNeto() {
        return montoNeto;
    }
}