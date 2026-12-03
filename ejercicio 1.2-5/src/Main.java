public class Main {
    public static void main(String[] args) {
        TanqueAgua tanque = new TanqueAgua(1000.0, 600.0);

        System.out.printf("Inicio: %.1f / %.1f L (%.1f%%)%n",
                tanque.getNivelActualLitros(), tanque.getCapacidadMaximaLitros(), tanque.obtenerPorcentajeLlenado());

        tanque.llenar(500.0); // Excede los 1000 L y se topa en el máximo
        System.out.printf("Tras carga: %.1f L (%.1f%%)%n",
                tanque.getNivelActualLitros(), tanque.obtenerPorcentajeLlenado());

        tanque.consumir(350.0);
        System.out.printf("Tras consumo: %.1f L (%.1f%%)%n",
                tanque.getNivelActualLitros(), tanque.obtenerPorcentajeLlenado());
    }
}