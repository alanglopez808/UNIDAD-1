public class EstudianteUniversitario {
    private String legajo;
    private String nombreCompleto;
    private double calificacionFinal;

    public EstudianteUniversitario(String legajo, String nombreCompleto, double calificacionFinal) {
        this.legajo = legajo;
        this.nombreCompleto = nombreCompleto;
        setCalificacionFinal(calificacionFinal);
    }

    public String getLegajo() {
        return legajo;
    }

    public void setLegajo(String legajo) {
        if (legajo == null || legajo.trim().isEmpty()) {
            throw new IllegalArgumentException("El legajo no puede estar vacío.");
        }
        this.legajo = legajo.trim();
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        if (nombreCompleto == null || nombreCompleto.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre completo no puede estar vacío.");
        }
        this.nombreCompleto = nombreCompleto.trim();
    }

    public double getCalificacionFinal() {
        return calificacionFinal;
    }

    public void setCalificacionFinal(double calificacionFinal) {
        if (calificacionFinal < 0.0 || calificacionFinal > 10.0) {
            throw new IllegalArgumentException("La calificación final debe estar entre 0 y 10.");
        }
        this.calificacionFinal = calificacionFinal;
    }

    public boolean estaAprobado() {
        return calificacionFinal >= 6.0;
    }
}