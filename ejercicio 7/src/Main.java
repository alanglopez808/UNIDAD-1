public class Main {
    public static void main(String[] args) {
        Perro perro1 = new Perro("Coki", "Mestizo", 9, 22.5);
        Perro perro2 = new Perro("Flor", "Ovejero Alemán", 4, 28.0);

        System.out.println(perro1.requiereRevisionAnual());
        System.out.println(perro2.requiereRevisionAnual());
    }
}