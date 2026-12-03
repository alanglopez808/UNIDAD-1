public class MembresiaGimnasio {
    private String dniSocio;
    private String nombreCompleto;
    private boolean cuotaAlDia;

    public MembresiaGimnasio(String dniSocio, String nombreCompleto) {
        this.dniSocio = dniSocio;
        this.nombreCompleto = nombreCompleto;
        this.cuotaAlDia = false;
    }

    public void pagarCuota() {
        this.cuotaAlDia = true;
    }

    public void registrarVencimiento() {
        this.cuotaAlDia = false;
    }

    public void mostrarInformacion() {
        String estadoCuota = this.cuotaAlDia ? "Al día" : "Vencida";
        System.out.println("Socio: " + this.nombreCompleto + " | DNI: " + this.dniSocio + " | Estado: " + estadoCuota);
    }
}