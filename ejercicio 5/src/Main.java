public class Main {
    public static void main(String[] args) {
        BoletoVuelo boletoSinEquipaje = new BoletoVuelo("Lucas Gómez", "Córdoba", 85000.0, false);
        BoletoVuelo boletoConEquipaje = new BoletoVuelo("Sofía Pérez", "Córdoba", 85000.0, true);

        double precioSinExtra = boletoSinEquipaje.calcularPrecioFinal();
        double precioConExtra = boletoConEquipaje.calcularPrecioFinal();

        System.out.println("Boleto sin equipaje extra (" + boletoSinEquipaje.getPasajero() + "): $" + precioSinExtra);
        System.out.println("Boleto con equipaje extra (" + boletoConEquipaje.getPasajero() + "): $" + precioConExtra);
        System.out.println("Diferencia por equipaje extra: $" + (precioConExtra - precioSinExtra));
    }
}