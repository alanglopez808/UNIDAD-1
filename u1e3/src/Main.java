public class Main {
    public static void main(String[] args) {
        EstudianteUniversitario est1 = new EstudianteUniversitario("A-1042", "Lucía Gómez", 8.0);
        EstudianteUniversitario est2 = new EstudianteUniversitario("A-1089", "Mateo Fernández", 4.5);

        imprimirResultado(est1);
        imprimirResultado(est2);
    }

    private static void imprimirResultado(EstudianteUniversitario estudiante) {
        String estado = estudiante.estaAprobado() ? "APROBÓ la materia" : "NO APROBÓ la materia";
        System.out.println("Legajo: " + estudiante.getLegajo()
                + " | Alumno: " + estudiante.getNombreCompleto()
                + " | Nota: " + estudiante.getCalificacionFinal()
                + " -> " + estado);
    }
}