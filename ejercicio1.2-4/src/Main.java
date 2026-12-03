public class Main {
    public static void main(String[] args) {
        Temporizador temporizador = new Temporizador(2, 45);

        System.out.println("Tiempo inicial: " + temporizador.obtenerTiempoFormateado());
        temporizador.avanzarSegundos(95);
        System.out.println("Después de avanzar 95 segundos: " + temporizador.obtenerTiempoFormateado());
    }
}