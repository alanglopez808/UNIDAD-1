public class MedidorElectrico {
    private String numeroMedidor;
    private double lecturaAnterior;
    private double lecturaActual;

    public MedidorElectrico(String numeroMedidor, double lecturaAnterior, double lecturaActual) {
        this.numeroMedidor = numeroMedidor;
        if (lecturaAnterior < 0 || lecturaActual < lecturaAnterior) {
            throw new IllegalArgumentException("La lectura actual no puede ser menor que la lectura anterior.");
        }
        this.lecturaAnterior = lecturaAnterior;
        this.lecturaActual = lecturaActual;
    }

    public double calcularConsumo() {
        return lecturaActual - lecturaAnterior;
    }

    public void registrarNuevaLectura(double nuevaLectura) {
        if (nuevaLectura < lecturaActual) {
            System.out.println("La nueva lectura no puede ser menor a la lectura actual (" + lecturaActual + " kWh).");
            return;
        }
        this.lecturaAnterior = this.lecturaActual;
        this.lecturaActual = nuevaLectura;
    }

    public String getNumeroMedidor() {
        return numeroMedidor;
    }

    public double getLecturaAnterior() {
        return lecturaAnterior;
    }

    public double getLecturaActual() {
        return lecturaActual;
    }
}