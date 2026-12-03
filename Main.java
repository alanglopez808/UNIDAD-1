public class Main {
    public static void main(String[] args) {
        Vino malbec = new Vino("Reserva Andina", "Malbec", 18500.0, 24);
        malbec.venderBotellas(6);
        malbec.reponerStock(12);
        malbec.mostrarEstado();
    }
}