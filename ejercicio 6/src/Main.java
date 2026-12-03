public class Main {
    public static void main(String[] args) {
        TomoManga tomo3 = new TomoManga("Jujutsu Kaisen", 3, 12500.0);
        tomo3.estadoLectura();

        tomo3.marcarComoLeido();
        tomo3.estadoLectura();
    }
}