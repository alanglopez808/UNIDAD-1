public class PartidoFutbol {
    private String equipoLocal;
    private String equipoVisitante;
    private int golesLocal;
    private int golesVisitante;

    public PartidoFutbol(String equipoLocal, String equipoVisitante) {
        this.equipoLocal = equipoLocal;
        this.equipoVisitante = equipoVisitante;
        this.golesLocal = 0;
        this.golesVisitante = 0;
    }

    public void golLocal() {
        this.golesLocal++;
    }

    public void golVisitante() {
        this.golesVisitante++;
    }

    public void mostrarResultado() {
        System.out.println(this.equipoLocal + " " + this.golesLocal + " - " + this.golesVisitante + " " + this.equipoVisitante);
    }
}