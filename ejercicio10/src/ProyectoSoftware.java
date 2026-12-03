public class ProyectoSoftware {
    private String nombreProyecto;
    private String clienteEmpresa;
    private int faseActual;

    public ProyectoSoftware(String nombreProyecto, String clienteEmpresa) {
        this.nombreProyecto = nombreProyecto;
        this.clienteEmpresa = clienteEmpresa;
        this.faseActual = 1;
    }

    public void avanzarFase() {
        if (faseActual < 3) {
            faseActual++;
        } else {
            System.out.println("El proyecto \"" + nombreProyecto + "\" ya se encuentra en la fase final (Despliegue).");
        }
    }

    public String obtenerEstado() {
        switch (faseActual) {
            case 1:
                return "Análisis";
            case 2:
                return "Desarrollo";
            case 3:
                return "Despliegue";
            default:
                return "Estado desconocido";
        }
    }

    public String getNombreProyecto() {
        return nombreProyecto;
    }

    public String getClienteEmpresa() {
        return clienteEmpresa;
    }

    public int getFaseActual() {
        return faseActual;
    }
}