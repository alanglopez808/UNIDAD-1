public class PiezaIndustrial {
    private String codigoPieza;
    private double longitudMilimetros;
    private double longitudEstandar;

    public PiezaIndustrial(String codigoPieza, double longitudMilimetros, double longitudEstandar) {
        if (longitudMilimetros <= 0) {
            throw new IllegalArgumentException("La longitud medida en milímetros debe ser mayor a 0.");
        }
        if (longitudEstandar <= 0) {
            throw new IllegalArgumentException("La longitud estándar en milímetros debe ser mayor a 0.");
        }
        this.codigoPieza = codigoPieza;
        this.longitudMilimetros = longitudMilimetros;
        this.longitudEstandar = longitudEstandar;
    }

    public boolean esAceptable() {
        return Math.abs(longitudMilimetros - longitudEstandar) <= 0.5;
    }

    public String getCodigoPieza() {
        return codigoPieza;
    }

    public double getLongitudMilimetros() {
        return longitudMilimetros;
    }

    public double getLongitudEstandar() {
        return longitudEstandar;
    }
}