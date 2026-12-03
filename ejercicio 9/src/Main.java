public class Main {
    public static void main(String[] args) {
        PlanHosting plan = new PlanHosting("misitio.com.ar", 10, 4.5);

        plan.subirArchivos(3.0);
        plan.subirArchivos(4.0); // Supera los 10 GB
        plan.subirArchivos(2.5); // Entra justo (7.5 + 2.5 = 10.0)
        plan.subirArchivos(0.5); // Ya está lleno, emite alerta

        System.out.println("Estado final de " + plan.getNombreDominio() + ": "
                + plan.getEspacioOcupadoGB() + " / " + plan.getCapacidadMaximaGB() + " GB");
    }
}