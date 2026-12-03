public class Main {
    public static void main(String[] args) {
        LibroDigital ebook = new LibroDigital("978-950-00-1234-5", "Fundamentos de Programación", 18.5, 0);

        ebook.registrarDescarga();
        ebook.registrarDescarga();
        ebook.registrarDescarga();
        ebook.registrarDescarga();

        System.out.println("E-book: " + ebook.getTitulo() + " (ISBN: " + ebook.getIsbn() + ")");
        System.out.println("Tamaño por archivo: " + ebook.getTamanioMB() + " MB");
        System.out.println("Descargas totales: " + ebook.getDescargasTotales());
        System.out.println("Espacio total consumido en servidor: " + ebook.calcularEspacioConsumido() + " MB");
    }
}