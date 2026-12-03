public class Main {
    public static void main(String[] args) {
        MembresiaGimnasio socio1 = new MembresiaGimnasio("45123987", "Alan López");
        socio1.mostrarInformacion();

        socio1.pagarCuota();
        socio1.mostrarInformacion();
    }
}