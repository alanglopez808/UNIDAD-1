public class ArticuloLibreria {
    private String descripcion;
    private double precioUnitario;
    private int stock;

    public ArticuloLibreria(String descripcion, double precioUnitario, int stock) {
        this.descripcion = descripcion;
        this.precioUnitario = validarPrecio(precioUnitario);
        this.stock = validarStock(stock);
    }

    private double validarPrecio(double precio) {
        return Math.max(0.0, precio);
    }

    private int validarStock(int cantidad) {
        return Math.max(0, cantidad);
    }

    public void aplicarAumento(double porcentaje) {
        if (porcentaje > 0) {
            this.precioUnitario += this.precioUnitario * (porcentaje / 100.0);
        }
    }

    public boolean vender(int cantidad) {
        if (cantidad > 0 && cantidad <= this.stock) {
            this.stock -= cantidad;
            return true;
        }
        return false;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public int getStock() {
        return stock;
    }
}