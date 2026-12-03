public class Videojuego {
    private String nombre;
    private String genero;
    private double horasJugadas;

    public Videojuego(String nombre, String genero, double horasJugadas) {
        this.nombre = nombre;
        this.genero = genero;
        this.horasJugadas = Math.max(0.0, horasJugadas);
    }

    public void registrarSesion(double horas) {
        if (horas > 0) {
            this.horasJugadas += horas;
        }
    }

    public boolean esJuegoProlongado() {
        return this.horasJugadas > 50.0;
    }

    public String getNombre() {
        return nombre;
    }

    public String getGenero() {
        return genero;
    }

    public double getHorasJugadas() {
        return horasJugadas;
    }
}