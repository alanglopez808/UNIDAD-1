public class Main {
    public static void main(String[] args) {
        PiezaIndustrial pieza1 = new PiezaIndustrial("P-101", 50.3, 50.0);
        PiezaIndustrial pieza2 = new PiezaIndustrial("P-102", 50.8, 50.0);

        imprimirDictamen(pieza1);
        imprimirDictamen(pieza2);
    }

    private static void imprimirDictamen(PiezaIndustrial pieza) {
        double diferencia = Math.abs(pieza.getLongitudMilimetros() - pieza.getLongitudEstandar());
        String estado = pieza.esAceptable() ? "APROBADA (dentro de tolerancia)" : "RECHAZADA (fuera de tolerancia)";

        System.out.println("Pieza " + pieza.getCodigoPieza()
                + " | Medida: " + pieza.getLongitudMilimetros() + " mm"
                + " | Estándar: " + pieza.getLongitudEstandar() + " mm"
                + " | Desvío: " + diferencia + " mm"
                + " -> " + estado);
    }
}