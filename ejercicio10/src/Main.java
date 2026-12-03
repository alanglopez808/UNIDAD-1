public class Main {
    public static void main(String[] args) {
        ProyectoSoftware proyecto = new ProyectoSoftware("Sistema de Turnos Web", "Clínica Central");

        System.out.println("Proyecto: " + proyecto.getNombreProyecto() + " (" + proyecto.getClienteEmpresa() + ")");
        System.out.println("Fase inicial: " + proyecto.obtenerEstado());

        proyecto.avanzarFase();
        System.out.println("Siguiente fase: " + proyecto.obtenerEstado());

        proyecto.avanzarFase();
        System.out.println("Siguiente fase: " + proyecto.obtenerEstado());

        // Intento adicional para verificar que no pase de la fase 3
        proyecto.avanzarFase();
        System.out.println("Estado final: " + proyecto.obtenerEstado());
    }
}