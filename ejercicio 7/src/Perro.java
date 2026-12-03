public class Perro {
    private String nombre;
    private String raza;
    private int edadAnios;
    private double pesoKg;

    public Perro(String nombre, String raza, int edadAnios, double pesoKg) {
        this.nombre = nombre;
        this.raza = raza;
        this.edadAnios = edadAnios;
        this.pesoKg = pesoKg;
    }

    public String requiereRevisionAnual() {
        if (edadAnios > 7) {
            return nombre + " (" + edadAnios + " años) requiere revisión anual.";
        }
        return nombre + " (" + edadAnios + " años) no requiere revisión anual por edad.";
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public int getEdadAnios() {
        return edadAnios;
    }

    public void setEdadAnios(int edadAnios) {
        this.edadAnios = edadAnios;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(double pesoKg) {
        this.pesoKg = pesoKg;
    }
}