public class Main {
    public static void main(String[] args) {
        MedidorElectrico medidor = new MedidorElectrico("MED-001", 1250.0, 1420.5);
        System.out.println("Consumo inicial: " + medidor.calcularConsumo() + " kWh");

        // Simulación del paso de un mes
        medidor.registrarNuevaLectura(1615.0);
        System.out.println("Medidor " + medidor.getNumeroMedidor() + " - Consumo del mes: " + medidor.calcularConsumo() + " kWh");
    }
}