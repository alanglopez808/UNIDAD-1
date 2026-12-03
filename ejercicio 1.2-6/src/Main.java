public class Main {
    public static void main(String[] args) {
        Videojuego juego1 = new Videojuego("Monster Hunter Rise", "Acción / RPG", 42.5);
        Videojuego juego2 = new Videojuego("Pixelmon", "Aventura / Sandbox", -10.0);

        juego1.registrarSesion(12.0);
        juego2.registrarSesion(18.5);
        juego2.registrarSesion(5.0);

        System.out.println(juego1.getNombre() + " (" + juego1.getHorasJugadas() + " hs) -> ¿Juego prolongado?: " + juego1.esJuegoProlongado());
        System.out.println(juego2.getNombre() + " (" + juego2.getHorasJugadas() + " hs) -> ¿Juego prolongado?: " + juego2.esJuegoProlongado());
    }
}