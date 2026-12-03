public class ReservaAirbnb {
    private String nombreHuesped;
    private int noches;
    private double precioPorNoche;

    public ReservaAirbnb(String nombreHuesped, int noches, double precioPorNoche) {
        if (noches <= 0) {
            throw new IllegalArgumentException("El número de noches debe ser mayor a cero.");
        }
        if (precioPorNoche <= 0) {
            throw new IllegalArgumentException("El precio por noche debe ser mayor a cero.");
        }

        this.nombreHuesped = nombreHuesped;
        this.noches = noches;
        this.precioPorNoche = precioPorNoche;
    }

    public double calcularTotal() {
        return noches * precioPorNoche;
    }

    public void mostrarDetalle() {
        System.out.println("=== Detalle de Reserva (Buenos Aires) ===");
        System.out.println("Huésped: " + nombreHuesped);
        System.out.println("Noches: " + noches);
        System.out.printf("Precio por noche: $%.2f%n", precioPorNoche);
        System.out.printf("Total de la estadía: $%.2f%n", calcularTotal());
    }
}