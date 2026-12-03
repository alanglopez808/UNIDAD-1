public class Main {
    public static void main(String[] args) {
        ArticuloLibreria articulo = new ArticuloLibreria("Cuaderno rayado A4 x 80 hojas", 3500.0, 25);

        articulo.aplicarAumento(15.0);
        boolean ventaExitosa = articulo.vender(6);

        System.out.println("Artículo: " + articulo.getDescripcion());
        System.out.println("Venta realizada: " + (ventaExitosa ? "Sí (6 unidades)" : "No (sin stock suficiente)"));
        System.out.println("Precio unitario actualizado: $" + articulo.getPrecioUnitario());
        System.out.println("Stock restante: " + articulo.getStock() + " unidades");
    }
}