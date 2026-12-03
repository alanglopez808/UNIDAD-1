public class Vino {
    private String etiqueta;
    private String varietal;
    private double precio;
    private int stockBotellas;

    public Vino(String etiqueta, String varietal, double precio, int stockBotellas) {
        if (stockBotellas < 0) {
            throw new IllegalArgumentException("El stock inicial no puede ser negativo.");
        }
        this.etiqueta = etiqueta;
        this.varietal = varietal;
        this.precio = precio;
        this.stockBotellas = stockBotellas;
    }

    public boolean venderBotellas(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("La cantidad a vender debe ser mayor a cero.");
            return false;
        }
        if (cantidad > stockBotellas) {
            System.out.println("Stock insuficiente para vender " + cantidad + " botellas. Stock actual: " + stockBotellas);
            return false;
        }
        stockBotellas -= cantidad;
        System.out.println("Venta realizada: se vendieron " + cantidad + " botellas de " + etiqueta + ".");
        return true;
    }

    public void reponerStock(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("La cantidad a reponer debe ser mayor a cero.");
            return;
        }
        stockBotellas += cantidad;
        System.out.println("Reposición realizada: se agregaron " + cantidad + " botellas de " + etiqueta + ".");
    }

    public void mostrarEstado() {
        System.out.println("=== Estado de Inventario de Bodega ===");
        System.out.println("Etiqueta: " + etiqueta);
        System.out.println("Varietal: " + varietal);
        System.out.printf("Precio: $%.2f%n", precio);
        System.out.println("Stock disponible: " + stockBotellas + " botellas");
    }
}